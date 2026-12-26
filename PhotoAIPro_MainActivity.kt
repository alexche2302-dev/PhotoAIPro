package com.photoaipro

import android.content.ContentValues
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke as DrawStroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.pointerInteropFilter
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class BrushStroke(val points: List<Offset>, val erase: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PhotoAIApp() }
    }
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun PhotoAIApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var source by remember { mutableStateOf<Bitmap?>(null) }
    var brightness by remember { mutableFloatStateOf(0f) }
    var contrast by remember { mutableFloatStateOf(1f) }
    var saturation by remember { mutableFloatStateOf(1f) }
    var clarity by remember { mutableFloatStateOf(0f) }
    var localBrightness by remember { mutableFloatStateOf(0f) }
    var localContrast by remember { mutableFloatStateOf(1f) }
    var localSaturation by remember { mutableFloatStateOf(1f) }
    var localClarity by remember { mutableFloatStateOf(0f) }
    var brushSize by remember { mutableFloatStateOf(0.055f) }
    var eraseMode by remember { mutableStateOf(false) }
    var brushMode by remember { mutableStateOf(false) }
    var strokes by remember { mutableStateOf<List<BrushStroke>>(emptyList()) }
    var activeBrushPoints by remember { mutableStateOf<MutableList<Offset>?>(null) }
    var touchDebug by remember { mutableStateOf("Ожидание касания") }
    var photoAreaSize by remember { mutableStateOf(IntSize.Zero) }
    var zoomScale by remember { mutableFloatStateOf(1f) }
    var zoomOffset by remember { mutableStateOf(Offset.Zero) }
    var showSelectionOverlay by remember { mutableStateOf(true) }
    val currentStrokes by rememberUpdatedState(strokes)
    var showOriginal by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("Выберите фотографию, чтобы начать") }
    var busy by remember { mutableStateOf(false) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                busy = true
                source = withContext(Dispatchers.IO) {
                    context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) }
                }
                brightness = 0f; contrast = 1f; saturation = 1f; clarity = 0f
                localBrightness = 0f; localContrast = 1f; localSaturation = 1f; localClarity = 0f
                strokes = emptyList()
                showOriginal = false
                zoomScale = 1f; zoomOffset = Offset.Zero
                showSelectionOverlay = true
                message = if (source != null) "Фото загружено" else "Не удалось открыть фото"
                busy = false
            }
        }
    }

    val preview = remember(source, brightness, contrast, saturation, clarity, localBrightness,
        localContrast, localSaturation, localClarity, strokes, brushSize, showOriginal) {
        source?.let { original ->
            if (showOriginal) original else {
                val base = editBitmap(original, brightness, contrast, saturation, clarity, 1600)
                if (strokes.isEmpty()) base
                else applyLocalEdit(base, localBrightness, localContrast, localSaturation,
                    localClarity, strokes, brushSize)
            }
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFFC9A66B), background = Color(0xFF101010), surface = Color(0xFF1B1B1B)
    )) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF101010)) {
            Column(Modifier.fillMaxSize().padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("PHOTO AI", color = Color(0xFFC9A66B), style = MaterialTheme.typography.labelLarge)
                        Text("PRO", color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineMedium)
                    }
                    Text("РУССКАЯ ВЕРСИЯ · 1.0", color = Color.LightGray, style = MaterialTheme.typography.labelSmall)
                }
                Spacer(Modifier.height(16.dp))
                Box(
                    Modifier.fillMaxWidth().height(350.dp)
                        .background(Color(0xFF242424), RoundedCornerShape(18.dp))
                        .onSizeChanged { photoAreaSize = it }
                        .then(
                            if (brushMode && source != null && !showOriginal) {
                                Modifier.pointerInteropFilter { event ->
                                    fun mapPoint(x: Float, y: Float): Offset? {
                                        val bmp = source ?: return null
                                        val w = photoAreaSize.width.toFloat()
                                        val h = photoAreaSize.height.toFloat()
                                        if (w <= 0f || h <= 0f) return null
                                        val cx = w / 2f; val cy = h / 2f
                                        val ux = (x - cx - zoomOffset.x) / zoomScale + cx
                                        val uy = (y - cy - zoomOffset.y) / zoomScale + cy
                                        val scale = minOf(w / bmp.width, h / bmp.height)
                                        val dw = bmp.width * scale
                                        val dh = bmp.height * scale
                                        val left = (w - dw) / 2f
                                        val top = (h - dh) / 2f
                                        if (ux < left || ux > left + dw || uy < top || uy > top + dh) return null
                                        return Offset((ux - left) / dw, (uy - top) / dh)
                                    }
                                    when (event.actionMasked) {
                                        android.view.MotionEvent.ACTION_DOWN -> {
                                            val point = mapPoint(event.x, event.y)
                                            activeBrushPoints = if (point != null) mutableListOf(point) else null
                                            if (point != null) {
                                                strokes = strokes + BrushStroke(listOf(point), eraseMode)
                                                touchDebug = "Касание получено"
                                            } else touchDebug = "Коснись самой фотографии"
                                            true
                                        }
                                        android.view.MotionEvent.ACTION_MOVE -> {
                                            val points = activeBrushPoints
                                            val point = mapPoint(event.x, event.y)
                                            if (points != null && point != null) {
                                                points.add(point)
                                                strokes = strokes.dropLast(1) + BrushStroke(points.toList(), eraseMode)
                                            }
                                            true
                                        }
                                        android.view.MotionEvent.ACTION_UP, android.view.MotionEvent.ACTION_CANCEL -> {
                                            activeBrushPoints = null
                                            true
                                        }
                                        else -> true
                                    }
                                }
                            } else Modifier.pointerInput(source) {
                                detectTransformGestures { centroid, pan, zoom, _ ->
                                    val nextScale = (zoomScale * zoom).coerceIn(1f, 5f)
                                    val center = Offset(size.width / 2f, size.height / 2f)
                                    if (nextScale <= 1.001f) {
                                        zoomScale = 1f
                                        zoomOffset = Offset.Zero
                                    } else {
                                        val factor = nextScale / zoomScale
                                        zoomOffset = (zoomOffset + centroid - center) * factor - (centroid - center) + pan
                                        zoomScale = nextScale
                                    }
                                }
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (preview != null) {
                        Box(
                            Modifier.fillMaxSize().graphicsLayer {
                                scaleX = zoomScale
                                scaleY = zoomScale
                                translationX = zoomOffset.x
                                translationY = zoomOffset.y
                            }
                        ) {
                            Image(bitmap = preview.asImageBitmap(), contentDescription = "Предпросмотр фотографии",
                                modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
                            if (brushMode && showSelectionOverlay && !showOriginal) {
                                Canvas(Modifier.fillMaxSize().graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }) {
                                    val bmp = source
                                    if (bmp != null) {
                                        val scale = minOf(size.width / bmp.width, size.height / bmp.height)
                                        val dw = bmp.width * scale
                                        val dh = bmp.height * scale
                                        val left = (size.width - dw) / 2f
                                        val top = (size.height - dh) / 2f
                                        strokes.forEach { stroke ->
                                            val pts = stroke.points.map { Offset(left + it.x * dw, top + it.y * dh) }
                                            val radius = brushSize * minOf(dw, dh) / 2f
                                            if (pts.size == 1) {
                                                if (stroke.erase) {
                                                    drawCircle(color = Color.Transparent, radius = radius, center = pts[0], blendMode = BlendMode.Clear)
                                                } else {
                                                    drawCircle(color = Color(0xFFC9A66B).copy(alpha = 0.35f), radius = radius, center = pts[0])
                                                }
                                            } else {
                                                val path = Path().apply {
                                                    moveTo(pts.first().x, pts.first().y)
                                                    pts.drop(1).forEach { lineTo(it.x, it.y) }
                                                }
                                                if (stroke.erase) {
                                                    drawPath(path, Color.Transparent, style = DrawStroke(width = radius * 2f), blendMode = BlendMode.Clear)
                                                } else {
                                                    drawPath(path, Color(0xFFC9A66B).copy(alpha = 0.55f), style = DrawStroke(width = radius * 2f))
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else Text("ВАША ФОТОГРАФИЯ", color = Color.Gray)
                    if (busy) CircularProgressIndicator(color = Color(0xFFC9A66B))
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { picker.launch("image/*") }, modifier = Modifier.weight(1f)) { Text("Открыть фото") }
                    OutlinedButton(onClick = { showOriginal = !showOriginal }, enabled = source != null,
                        modifier = Modifier.weight(1f)) { Text(if (showOriginal) "Показать результат" else "До / После") }
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = !brushMode, onClick = { brushMode = false }, label = { Text("Вся фотография") }, modifier = Modifier.weight(1f))
                    FilterChip(selected = brushMode, onClick = { brushMode = true }, label = { Row(verticalAlignment = Alignment.CenterVertically) { BrushGlyph(); Spacer(Modifier.width(5.dp)); Text("Кисть / область") } }, modifier = Modifier.weight(1f))
                }
                Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState())) {
                if (!brushMode) {
                    Text("ЦВЕТ И СВЕТ", color = Color(0xFFC9A66B), modifier = Modifier.fillMaxWidth(), fontWeight = FontWeight.Bold)
                    EditorSlider("Яркость", brightness, -0.5f..0.5f, { brightness = it }, "%.2f")
                    EditorSlider("Контраст", contrast, 0.5f..1.8f, { contrast = it }, "%.2f")
                    EditorSlider("Насыщенность цвета", saturation, 0f..2f, { saturation = it }, "%.2f")
                    Text("ДЕТАЛИ", color = Color(0xFFC9A66B), modifier = Modifier.fillMaxWidth(), fontWeight = FontWeight.Bold)
                    EditorSlider("Чёткость", clarity, 0f..1.5f, { clarity = it }, "%.2f")
                } else {
                    Text("ЛОКАЛЬНАЯ КОРРЕКЦИЯ", color = Color(0xFFC9A66B), modifier = Modifier.fillMaxWidth(), fontWeight = FontWeight.Bold)
                    Text("Проведи пальцем по фото, чтобы отметить область. Золотым цветом показано выделение.",
                        color = Color.LightGray, style = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth())
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = !eraseMode, onClick = { eraseMode = false }, label = { Text("Кисть") }, modifier = Modifier.weight(1f))
                        FilterChip(selected = eraseMode, onClick = { eraseMode = true }, label = { Text("Ластик") }, modifier = Modifier.weight(1f))
                        OutlinedButton(onClick = { strokes = emptyList() }, modifier = Modifier.weight(1f)) { Text("Очистить") }
                    }
                    OutlinedButton(onClick = { showSelectionOverlay = !showSelectionOverlay },
                        modifier = Modifier.fillMaxWidth()) {
                        Text(if (showSelectionOverlay) "Скрыть золотое выделение" else "Показать выделение")
                    }
                    EditorSlider("Размер кисти", brushSize, 0.015f..0.14f, { brushSize = it }, "%.2f")
                    EditorSlider("Яркость области", localBrightness, -0.5f..0.5f, { localBrightness = it }, "%.2f")
                    EditorSlider("Контраст области", localContrast, 0.5f..1.8f, { localContrast = it }, "%.2f")
                    EditorSlider("Цвет области", localSaturation, 0f..2f, { localSaturation = it }, "%.2f")
                    EditorSlider("Чёткость области", localClarity, 0f..1.5f, { localClarity = it }, "%.2f")
                    Text("Сначала выдели область кистью, затем меняй её параметры. За пределами выделения фото не изменяется.",
                        color = Color.Gray, style = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth())
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = {
                        brightness = 0f; contrast = 1f; saturation = 1f; clarity = 0f
                        localBrightness = 0f; localContrast = 1f; localSaturation = 1f; localClarity = 0f
                        strokes = emptyList(); showOriginal = false
                        zoomScale = 1f; zoomOffset = Offset.Zero; showSelectionOverlay = true
                    }, enabled = source != null, modifier = Modifier.weight(1f)) { Text("Сбросить") }
                    Button(onClick = {
                        val bmp = source
                        val allB = brightness; val allC = contrast; val allS = saturation; val allSharp = clarity
                        val locB = localBrightness; val locC = localContrast; val locS = localSaturation; val locSharp = localClarity
                        val savedStrokes = strokes.toList(); val savedBrush = brushSize
                        if (bmp != null) scope.launch {
                            busy = true
                            val saved = withContext(Dispatchers.IO) {
                                var result = editBitmap(bmp, allB, allC, allS, allSharp, Int.MAX_VALUE)
                                if (savedStrokes.isNotEmpty()) result = applyLocalEdit(result, locB, locC, locS, locSharp, savedStrokes, savedBrush)
                                saveBitmap(context, result)
                            }
                            message = if (saved) "Готово! Фото сохранено в галерею" else "Не удалось сохранить фото"
                            busy = false
                        }
                    }, enabled = source != null && !busy, modifier = Modifier.weight(1f)) { Text("Сохранить фото") }
                }
                Spacer(Modifier.height(10.dp))
                Text(message, color = Color.LightGray, style = MaterialTheme.typography.bodySmall)
                Text("Увеличение: разведи два пальца по фотографии. Перемещение: перетаскивай увеличенное фото.",
                    color = Color.Gray, style = MaterialTheme.typography.bodySmall)

                }
            }
        }
    }
}

@Composable
fun BrushGlyph() {
    Canvas(Modifier.size(20.dp)) {
        val gold = Color(0xFFC9A66B)
        val handle = Path().apply {
            moveTo(size.width * 0.30f, size.height * 0.72f)
            lineTo(size.width * 0.68f, size.height * 0.34f)
        }
        drawPath(handle, gold, style = DrawStroke(width = size.width * 0.13f))
        drawLine(gold, Offset(size.width * 0.57f, size.height * 0.25f),
            Offset(size.width * 0.77f, size.height * 0.45f), strokeWidth = size.width * 0.16f)
        drawLine(gold, Offset(size.width * 0.22f, size.height * 0.78f),
            Offset(size.width * 0.42f, size.height * 0.78f), strokeWidth = size.width * 0.12f)
    }
}

@Composable
fun EditorSlider(label: String, value: Float, range: ClosedFloatingPointRange<Float>, onChange: (Float) -> Unit, format: String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = Color.White)
            Text(String.format(java.util.Locale("ru", "RU"), format, value), color = Color(0xFFC9A66B))
        }
        Slider(value = value, onValueChange = onChange, valueRange = range)
    }
}

fun editBitmap(input: Bitmap, brightness: Float, contrast: Float, saturation: Float, clarity: Float, maxSide: Int): Bitmap {
    val scale = if (maxSide == Int.MAX_VALUE) 1f else minOf(1f, maxSide.toFloat() / maxOf(input.width, input.height))
    val w = (input.width * scale).toInt().coerceAtLeast(1)
    val h = (input.height * scale).toInt().coerceAtLeast(1)
    val output = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val canvas = android.graphics.Canvas(output)
    val sat = ColorMatrix().apply { setSaturation(saturation) }
    val c = contrast
    val b = brightness * 255f
    val adjust = ColorMatrix(floatArrayOf(c,0f,0f,0f,b + 128f*(1-c), 0f,c,0f,0f,b + 128f*(1-c), 0f,0f,c,0f,b + 128f*(1-c), 0f,0f,0f,1f,0f))
    sat.postConcat(adjust)
    val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).apply { colorFilter = ColorMatrixColorFilter(sat) }
    canvas.drawBitmap(input, null, RectF(0f, 0f, w.toFloat(), h.toFloat()), paint)
    return if (clarity > 0.001f) sharpenBitmap(output, clarity) else output
}

fun applyLocalEdit(base: Bitmap, brightness: Float, contrast: Float, saturation: Float, clarity: Float,
                   strokes: List<BrushStroke>, brushSize: Float): Bitmap {
    if (strokes.isEmpty()) return base
    val edited = editBitmap(base, brightness, contrast, saturation, clarity, Int.MAX_VALUE)
    val mask = Bitmap.createBitmap(base.width, base.height, Bitmap.Config.ARGB_8888)
    val canvas = android.graphics.Canvas(mask)
    strokes.forEach { stroke ->
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.WHITE
            style = Paint.Style.STROKE
            strokeWidth = brushSize.coerceIn(0.005f, 0.2f) * minOf(base.width, base.height)
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            if (stroke.erase) xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
        }
        if (stroke.points.size == 1) {
            val p = stroke.points[0]
            canvas.drawCircle(p.x * base.width, p.y * base.height, paint.strokeWidth / 2f, paint.apply { style = Paint.Style.FILL })
        } else {
            val path = android.graphics.Path()
            stroke.points.forEachIndexed { index, p ->
                val x = p.x * base.width; val y = p.y * base.height
                if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            canvas.drawPath(path, paint)
        }
    }
    val output = Bitmap.createBitmap(base.width, base.height, Bitmap.Config.ARGB_8888)
    val baseRow = IntArray(base.width); val editRow = IntArray(base.width)
    val maskRow = IntArray(base.width); val outRow = IntArray(base.width)
    for (y in 0 until base.height) {
        base.getPixels(baseRow, 0, base.width, 0, y, base.width, 1)
        edited.getPixels(editRow, 0, base.width, 0, y, base.width, 1)
        mask.getPixels(maskRow, 0, base.width, 0, y, base.width, 1)
        for (x in 0 until base.width) {
            val a = (maskRow[x] ushr 24) and 255
            if (a == 0) { outRow[x] = baseRow[x]; continue }
            val old = baseRow[x]; val fresh = editRow[x]
            fun mix(shift: Int): Int {
                val v1 = (old ushr shift) and 255
                val v2 = (fresh ushr shift) and 255
                return (v1 + (v2 - v1) * a / 255).coerceIn(0, 255)
            }
            outRow[x] = (255 shl 24) or (mix(16) shl 16) or (mix(8) shl 8) or mix(0)
        }
        output.setPixels(outRow, 0, base.width, 0, y, base.width, 1)
    }
    return output
}

fun sharpenBitmap(input: Bitmap, amount: Float): Bitmap {
    val strength = amount.coerceIn(0f, 1.5f)
    if (strength <= 0.001f || input.width < 3 || input.height < 3) return input
    val w = input.width; val h = input.height
    val output = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val top = IntArray(w); val middle = IntArray(w); val bottom = IntArray(w); val result = IntArray(w)
    for (y in 0 until h) {
        input.getPixels(top, 0, w, 0, (y - 1).coerceAtLeast(0), w, 1)
        input.getPixels(middle, 0, w, 0, y, w, 1)
        input.getPixels(bottom, 0, w, 0, (y + 1).coerceAtMost(h - 1), w, 1)
        for (x in 0 until w) {
            val xl = (x - 1).coerceAtLeast(0); val xr = (x + 1).coerceAtMost(w - 1)
            val center = middle[x]; val alpha = (center ushr 24) and 255
            fun channel(shift: Int): Int {
                val current = (center ushr shift) and 255
                val neighbors = ((middle[xl] ushr shift) and 255) + ((middle[xr] ushr shift) and 255) +
                    ((top[x] ushr shift) and 255) + ((bottom[x] ushr shift) and 255)
                return (current + strength * (4f * current - neighbors) / 4f).toInt().coerceIn(0, 255)
            }
            result[x] = (alpha shl 24) or (channel(16) shl 16) or (channel(8) shl 8) or channel(0)
        }
        output.setPixels(result, 0, w, 0, y, w, 1)
    }
    return output
}

fun saveBitmap(context: android.content.Context, bitmap: Bitmap): Boolean {
    return try {
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "PhotoAI_${System.currentTimeMillis()}.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/PhotoAIPro")
        }
        val uri = context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return false
        context.contentResolver.openOutputStream(uri)?.use { bitmap.compress(Bitmap.CompressFormat.JPEG, 95, it) } ?: return false
        true
    } catch (_: Exception) { false }
}
