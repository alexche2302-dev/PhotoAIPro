package lv.twentythreekitchen.app

import android.os.Bundle
import android.content.Context
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch
import androidx.core.view.WindowCompat
import kotlinx.coroutines.delay
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.SetMeal
import androidx.compose.material.icons.filled.SoupKitchen
import androidx.compose.material.icons.filled.RamenDining
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

private val Black = Color(0xFF000000)
private val Panel = Color(0xFF1C1C1C)
private val Gold = Color(0xFFD6B56D)
private val Cream = Color(0xFFF4EFE5)
private const val BRAND_LOGO_URL = "https://static.tildacdn.net/tild3530-3664-4963-b933-623639623131/logo23.png"
private val dishPhotos = mapOf(
    // Cold rolls — actual 23KITCHEN menu photos
    "Kappa maki" to "https://images.bolt.eu/store/2023/2023-08-21/962a6626-f49b-4446-9162-7cc2cde54902.png",
    "Avokado maki" to "https://images.bolt.eu/store/2023/2023-08-21/0d6c583a-2cac-4803-811d-1a2efe5ff3ff.png",
    "Sake maki" to "https://images.bolt.eu/store/2023/2023-08-21/d6c331a2-9937-4fbc-86b8-8e3a76a83064.png",
    "Maguro maki" to "https://images.bolt.eu/store/2023/2023-08-21/55b8ddb7-bb34-432d-b101-ce713766b3df.png",
    "Unagi maki" to "https://images.bolt.eu/store/2023/2023-08-21/d19b94ce-0afa-441f-8e67-63102dc4576d.png",
    "Ebi maki" to "https://images.bolt.eu/store/2023/2023-08-21/770388e2-c5bb-41e3-94a5-8f34334e8463.png",
    "Sake yaki maki" to "https://images.bolt.eu/store/2023/2023-08-21/02b64096-73c0-4aff-9601-b05a05fe2841.png",
    "Surimi maki" to "https://images.bolt.eu/store/2023/2023-08-21/702a653f-43fa-4c1b-94ac-a8c168837f47.png",
    "Ebi tempura maki" to "https://images.bolt.eu/store/2026/2026-04-19/e35542a1-54a1-47e1-a99b-54a1f97d68a3.png",
    "Philadelphia" to "https://images.bolt.eu/store/2023/2023-08-21/107f45ba-5e20-4935-84b7-fc2ed60f6805.jpeg",
    "Philadelphia white" to "https://images.bolt.eu/store/2023/2023-08-21/e20a3101-a6f4-4cb3-b939-e7d4a1dc8e10.png",
    "Philadelphia gold" to "https://images.bolt.eu/store/2023/2023-08-21/a8ae2b7d-2982-4a65-9bd8-b09f70694045.png",
    "California" to "https://images.bolt.eu/store/2023/2023-08-21/f89eb616-45c6-415d-a0f1-91fe322728bc.png",
    "Crimson" to "https://images.bolt.eu/store/2023/2023-08-21/7f9030cc-8879-432a-b0cb-027c1d3ee6db.png",
    "Bronze" to "https://images.bolt.eu/store/2023/2023-08-21/6f0fc9bf-ef58-4f37-81fb-53d82b7e7fa2.png",
    "Cream" to "https://images.bolt.eu/store/2023/2023-08-21/cbd85447-ba78-4688-b95c-747d894663e6.png",
    "Coral" to "https://images.bolt.eu/store/2023/2023-08-21/ddf0c955-0431-42aa-9e7f-f5afea41d59b.png",
    "Platinum" to "https://images.bolt.eu/store/2023/2023-08-21/ecce4f7d-6441-448b-b34b-2cc5229de2f7.png",
    "Pastel" to "https://images.bolt.eu/store/2023/2023-08-21/872d0085-ad74-43ea-aae6-57d3812eea14.png",
    "Brown" to "https://images.bolt.eu/store/2023/2023-08-21/11f150b5-b7e3-4ca8-80c0-75b93624d64d.png",
    "Green" to "https://images.bolt.eu/store/2023/2023-08-21/3eedda1d-4afb-422f-96e1-d79980b58e44.png",
    "Rubby" to "https://images.bolt.eu/store/2023/2023-08-21/08aca4d2-cf11-4127-9f2d-aa3cdcf6730c.png",
    "Salmon tataki" to "https://images.bolt.eu/store/2023/2023-08-21/03e0b08c-306a-4847-9a9e-4df6e35eecf0.png",
    "Tuna tataki" to "https://images.bolt.eu/store/2023/2023-08-21/c92f91e8-2df0-4411-9268-63cf04cf3c70.png",
    "Silver" to "https://images.bolt.eu/store/2023/2023-08-21/c226a3c9-a565-4795-bcd3-ce461d6bc7aa.png",
    "Copper" to "https://images.bolt.eu/store/2023/2023-08-21/61972112-1bd2-4c24-8b81-1e774396a154.png",
    "Orange" to "https://images.bolt.eu/store/2023/2023-08-21/d7dafc49-4c9d-4ee3-aa19-120bd9a5a802.png",
    "Pink" to "https://images.bolt.eu/store/2023/2023-08-21/22a77e1d-292b-4ced-a303-50ee87bffaf4.png",
    "Red" to "https://images.bolt.eu/store/2023/2023-08-21/a621aa08-3fab-48c0-88d6-ea8ad48e65b7.png",
    "Purple" to "https://images.bolt.eu/store/2023/2023-08-21/e138fe47-8066-44b6-90a0-66479b49b219.png",
    "Glossy" to "https://images.bolt.eu/store/2023/2023-08-21/61972112-1bd2-4c24-8b81-1e774396a154.png",
    "Flame" to "https://images.bolt.eu/store/2023/2023-08-21/445fe942-31d7-43e9-a6af-902aaba0c15c.png",
    "Emerald" to "https://images.bolt.eu/store/2023/2023-10-30/08fb3f08-ff68-4dca-804f-62dcd27736ac.png",
    "Garnet" to "https://images.bolt.eu/store/2023/2023-10-30/b6b36242-661e-47d5-994c-cb5abc777602.png",
    "Sapphire" to "https://images.bolt.eu/store/2023/2023-10-30/68b934ae-8520-42f0-a95d-3cda53d7e2bc.png",
    "Agate" to "https://images.bolt.eu/store/2023/2023-10-30/d1fe3d34-ad82-4ba5-a30a-9ab91ea48cc0.png",
    "Crystal" to "https://images.bolt.eu/store/2023/2023-10-30/0cb31c79-e9be-40e9-b352-59f9ebf2d609.png",
    // Hot rolls and tempura
    "Iron" to "https://images.bolt.eu/store/2023/2023-10-30/4d4e8e70-8021-46d5-8f80-3913a3fbac8c.png",
    "Brass" to "https://images.bolt.eu/store/2023/2023-10-30/24aaf67e-c518-4b68-b000-36b604883c3c.png",
    "Stone" to "https://images.bolt.eu/store/2026/2026-04-19/27365234-cca4-4386-910a-cd83f1bc1aae.png",
    "Sand" to "https://images.bolt.eu/store/2026/2026-04-19/68709c3e-aa87-46b3-897d-121d0ecece0f.png",
    "Marble" to "https://images.bolt.eu/store/2026/2026-04-19/bd2456b8-1335-4268-8e1d-135da5c7a2db.png",
    "Amber" to "https://images.bolt.eu/store/2026/2026-04-19/6ed4a3d1-ccfa-412d-8a0b-e69fa8746cec.png",
    "Cotton" to "https://images.bolt.eu/store/2026/2026-04-19/a4459b97-e3e2-412d-9085-10e0bde41ce7.png",
    "Oxygen" to "https://images.bolt.eu/store/2026/2026-04-19/09757a34-421c-4b56-95af-8bfbdf31b33f.png",
    "Opal" to "https://images.bolt.eu/store/2023/2023-10-30/24aaf67e-c518-4b68-b000-36b604883c3c.png",
    "Jasper" to "https://images.bolt.eu/store/2023/2023-10-30/4d4e8e70-8021-46d5-8f80-3913a3fbac8c.png",
    "Crisp" to "https://images.bolt.eu/store/2026/2026-04-19/8c05109c-c9d5-48f6-bf7d-4c3d6c3547a8.png",
    "Heat" to "https://images.bolt.eu/store/2026/2026-04-19/a4459b97-e3e2-412d-9085-10e0bde41ce7.png",
    "Melt" to "https://images.bolt.eu/store/2026/2026-04-19/6ed4a3d1-ccfa-412d-8a0b-e69fa8746cec.png",
    "Rich" to "https://images.bolt.eu/store/2026/2026-04-19/bd2456b8-1335-4268-8e1d-135da5c7a2db.png",
    "Sunny" to "https://images.bolt.eu/store/2026/2026-04-19/68709c3e-aa87-46b3-897d-121d0ecece0f.png",
    "Cozy" to "https://images.bolt.eu/store/2026/2026-04-19/09757a34-421c-4b56-95af-8bfbdf31b33f.png",
    "Glow" to "https://images.bolt.eu/store/2026/2026-04-19/27365234-cca4-4386-910a-cd83f1bc1aae.png",
    "Gold" to "https://images.bolt.eu/store/2026/2026-04-19/42ca98cd-ba23-47dd-abae-270135e711a6.png",
    "Lava" to "https://images.bolt.eu/store/2026/2026-04-19/e35542a1-54a1-47e1-a99b-54a1f97d68a3.png",
    // Sets
    "Passion 32 gab." to "https://images.bolt.eu/store/2023/2023-08-21/02d55826-fcd2-4c02-899b-78d1f84ac81c.png",
    "Love 32 gab." to "https://images.bolt.eu/store/2023/2023-08-21/bcf41ff4-4719-4108-8138-3dceeef0d830.png",
    "Crush 32 gab." to "https://images.bolt.eu/store/2023/2023-08-21/2a89474f-cb1b-4feb-b51f-944018df987b.png",
    "Feelings 48 gab." to "https://images.bolt.eu/store/2023/2023-08-21/98e48359-30e4-4b06-ac8d-6923250f30bc.png",
    "Dream 48 gab." to "https://images.bolt.eu/store/2023/2023-08-21/b714adb5-270a-40fb-aacf-35407bf53162.png",
    // Sushi dogs, soups, tartar, poke and snacks
    "Sushidog ar vistu" to "https://images.bolt.eu/store/2023/2023-08-21/26a99eac-7600-47cb-9fe3-609a8ed24fcb.png",
    "Sushidog ar lasi" to "https://images.bolt.eu/store/2023/2023-08-21/b94efad7-5263-4f0d-83ab-692184da094d.png",
    "Miso zupa" to "https://images.bolt.eu/store/2026/2026-12-19/42085962548be02e389cb1917668337f_1260.jpeg",
    "Miso ar lasi" to "https://images.bolt.eu/store/2026/2026-12-19/684a5a8d92e8b73fb0f91a310740b4c5_1260.jpeg",
    "Miso ar tīģergarnelēm" to "https://images.bolt.eu/store/2026/2026-12-19/a81d7c833f5f954db4772436888c4dda_1260.jpeg",
    "Laša tartars" to "https://images.bolt.eu/store/2023/2023-11-03/3729cd2c-b984-4e73-80dd-452b3ab09bbb.png",
    "Tunča tartars" to "https://images.bolt.eu/store/2023/2023-11-03/3729cd2c-b984-4e73-80dd-452b3ab09bbb.png",
    "Poke ar lasi" to "https://images.bolt.eu/store/2023/2023-08-21/6e99c6f3-f438-4057-be68-f32b21b99724.png",
    "Poke ar tīģergarnelēm" to "https://images.bolt.eu/store/2023/2023-08-21/7e0514a1-9626-4de5-aef6-22f1095bfaa7.png",
    "Poke ar tīģergarnelēm tempūrā" to "https://images.bolt.eu/store/2023/2023-08-21/7e0514a1-9626-4de5-aef6-22f1095bfaa7.png",
    "Kartupeļi fri 200g." to "https://images.bolt.eu/store/2023/2023-08-21/52743320-501c-4a85-8f85-2e11c23cfe5d.png",
    "Spring rolls 6gab." to "https://images.bolt.eu/store/2023/2023-08-21/613640b1-f305-4c49-a320-17a1d82c8dd8.png",
    "Tīģergarneles tempurā 6.gab" to "https://images.bolt.eu/store/2023/2023-08-21/23257942-bace-4114-899a-61f4f3f845c2.png",
    "Vistas nageti 6 gab." to "https://images.bolt.eu/store/2023/2023-08-21/076bc5d7-fdfa-4e5a-895d-01d84cea491c.png",
    "Jalapeno siera bumbiņas 6gab." to "https://images.bolt.eu/store/2023/2023-08-21/f499d31a-6cff-4fc9-9bf2-ad2511e8988d.png",
    "Negāzēts ūdens Zaķumuiža 0.7l" to "https://images.bolt.eu/store/2023/2023-08-21/89e32429-ecab-40cd-9c7a-f24f42793ab0.png",
    "Gāzēts ūdens Sanpellegrino 0.5l" to "https://images.bolt.eu/store/2023/2023-08-21/89e32429-ecab-40cd-9c7a-f24f42793ab0.png",
    "Coca-Cola 0.33l" to "https://images.bolt.eu/store/2023/2023-08-21/89e32429-ecab-40cd-9c7a-f24f42793ab0.png",
    "Coca-Cola Zero 0.33l" to "https://images.bolt.eu/store/2023/2023-08-21/89e32429-ecab-40cd-9c7a-f24f42793ab0.png",
    "Sprite 0.33l" to "https://images.bolt.eu/store/2023/2023-08-21/abfdabd0-fbb7-4d91-8c10-b6573465c7f2.png",
    "Fanta 0.33l" to "https://images.bolt.eu/store/2023/2023-08-21/8049876e-326d-4ca6-a6df-b380f2471671.png"
)



private data class WheelPrize(val key: String, val ru: String, val lv: String, val en: String, val roll: String = "")
private val wheelPrizes = listOf(
    WheelPrize("discount15", "Скидка 15% на заказ", "15% atlaide pasūtījumam", "15% off your order"),
    WheelPrize("drink", "Бесплатный напиток", "Bezmaksas dzēriens", "Free drink"),
    WheelPrize("philadelphia", "Philadelphia −15%", "Philadelphia −15%", "Philadelphia −15%", "Philadelphia"),
    WheelPrize("california", "California −15%", "California −15%", "California −15%", "California"),
    WheelPrize("iron", "Iron −15%", "Iron −15%", "Iron −15%", "Iron"),
    WheelPrize("crisp", "Crisp −15%", "Crisp −15%", "Crisp −15%", "Crisp"),
    WheelPrize("flame", "Flame −15%", "Flame −15%", "Flame −15%", "Flame")
)
private fun wheelPrizeTitle(key: String, language: String): String {
    val p = wheelPrizes.firstOrNull { it.key == key } ?: return ""
    return when (language) { "RU" -> p.ru; "EN" -> p.en; else -> p.lv }
}
@Composable
private fun FortuneWheelScreen(language: String, lastSpinDate: String, lastPrize: String, onSpin: (WheelPrize) -> Unit) {
    val isRu = language == "RU"; val isEn = language == "EN"
    val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date())
    val alreadySpun = lastSpinDate == today
    var rotation by remember { mutableFloatStateOf(0f) }
    var spinning by remember { mutableStateOf(false) }
    var resultShown by remember { mutableStateOf(false) }
    val animatedRotation by animateFloatAsState(rotation, tween(4600), label = "wheelRotation")
    val scope = rememberCoroutineScope()
    val won = wheelPrizes.firstOrNull { it.key == lastPrize }
    val rewardPhoto = when (won?.key) {
        "philadelphia" -> dishPhotos["Philadelphia"]
        "california" -> dishPhotos["California"]
        "iron" -> dishPhotos["Iron"]
        "crisp" -> dishPhotos["Crisp"]
        "flame" -> dishPhotos["Flame"]
        "drink" -> dishPhotos["Coca-Cola 0.33l"]
        else -> dishPhotos["Philadelphia"]
    }
    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(if (isRu) "КОЛЕСО УДАЧИ" else if (isEn) "LUCKY WHEEL" else "LAIMES RATS",
            color = Gold, fontSize = 24.sp, fontWeight = FontWeight.Black)
        Text(if (isRu) "Праздничный шанс каждый день ✨" else if (isEn) "A little celebration every day ✨" else "Svētku iespēja katru dienu ✨",
            color = Cream.copy(alpha = .72f), fontSize = 13.sp)
        Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
            Canvas(Modifier.fillMaxWidth().aspectRatio(1f).padding(5.dp)) {
                val cx = size.width / 2f; val cy = size.height / 2f
                val radius = size.minDimension * .47f
                val bulbColors = listOf(Color(0xFFFFD86B), Color(0xFFFFF1C2), Color(0xFFE85D5D), Color(0xFF75D6A3))
                drawCircle(Color(0xFF8A642D), radius = radius + 12.dp.toPx(), style = androidx.compose.ui.graphics.drawscope.Stroke(width = 7.dp.toPx()))
                for (i in 0 until 42) {
                    val angle = Math.toRadians(i * (360.0 / 42.0))
                    val x = cx + kotlin.math.cos(angle).toFloat() * (radius + 12.dp.toPx())
                    val y = cy + kotlin.math.sin(angle).toFloat() * (radius + 12.dp.toPx())
                    drawCircle(bulbColors[i % bulbColors.size], 4.2.dp.toPx(), androidx.compose.ui.geometry.Offset(x, y))
                    drawCircle(Color.White.copy(alpha = .45f), 1.2.dp.toPx(), androidx.compose.ui.geometry.Offset(x - 1.dp.toPx(), y - 1.dp.toPx()))
                }
            }
            Canvas(Modifier.fillMaxWidth().aspectRatio(1f).padding(17.dp).rotate(animatedRotation)) {
                val sweep = 360f / 7f
                val colors = listOf(Color(0xFFB88A3B), Color(0xFF34251C), Color(0xFF9D2430), Color(0xFF243C32), Color(0xFFD4AF55), Color(0xFF442B26), Color(0xFF8B682E))
                wheelPrizes.indices.forEach { i ->
                    drawArc(colors[i], -90f + i * sweep, sweep, true)
                    drawArc(Color(0xFFFFE7A8), -90f + i * sweep, sweep, false, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx()))
                }
                drawCircle(Color(0xFFFFE8B0), size.minDimension * .105f)
                drawCircle(Color(0xFF17120D), size.minDimension * .083f)
            }
            Text("▼", color = Color(0xFFFFE7A8), fontSize = 30.sp, modifier = Modifier.align(Alignment.TopCenter).offset(y = (-2).dp))
            Box(Modifier.size(64.dp).background(Color(0xFF17120D), RoundedCornerShape(50)).padding(3.dp)
                .background(Gold, RoundedCornerShape(50)).padding(3.dp)
                .background(Color(0xFF17120D), RoundedCornerShape(50)), contentAlignment = Alignment.Center) {
                Text("23K", color = Gold, fontWeight = FontWeight.Black, fontSize = 18.sp)
            }
        }
        if (alreadySpun && won != null) {
            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(20.dp)).padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(if (isRu) "ТВОЙ ВЫИГРЫШ!" else if (isEn) "YOU WON!" else "TU UZVARĒJI!", color = Gold, fontSize = 19.sp, fontWeight = FontWeight.Black)
                AsyncImage(model = rewardPhoto, contentDescription = won.ru, modifier = Modifier.fillMaxWidth().height(126.dp), contentScale = ContentScale.Crop)
                Text(wheelPrizeTitle(lastPrize, language), color = Cream, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                if (won.key == "drink") Text("🎁 100% FREE", color = Gold, fontWeight = FontWeight.Black)
                else Text(if (won.key == "discount15") "−15%" else "−15%", color = Gold, fontSize = 28.sp, fontWeight = FontWeight.Black)
                Text(if (isRu) "Приз сохранён в твоём профиле" else if (isEn) "Your prize is saved in your account" else "Balva saglabāta tavā profilā",
                    color = Cream.copy(alpha = .58f), fontSize = 11.sp)
            }
        } else {
            Button(onClick = {
                if (!spinning) {
                    spinning = true; resultShown = false
                    val chosen = wheelPrizes.random()
                    val i = wheelPrizes.indexOf(chosen)
                    rotation += 360f * 7 + (360f - i * (360f / 7f) - 360f / 14f)
                    scope.launch { kotlinx.coroutines.delay(4700); onSpin(chosen); spinning = false; resultShown = true }
                }
            }, enabled = !spinning, modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black), shape = RoundedCornerShape(15.dp)) {
                Text(if (spinning) (if (isRu) "КОЛЕСО КРУТИТСЯ..." else if (isEn) "SPINNING..." else "GRIEŽAS...") else if (isRu) "ИСПЫТАТЬ УДАЧУ" else if (isEn) "TRY YOUR LUCK" else "IZMĒĢINĀT LAIMI",
                    fontWeight = FontWeight.Black, letterSpacing = 1.sp)
            }
        }
        if (!alreadySpun) Text(if (isRu) "Один запуск в день. Пусть повезёт! 🎉" else if (isEn) "One spin per day. Good luck! 🎉" else "Viens grieziens dienā. Lai veicas! 🎉",
            color = Cream.copy(alpha = .48f), fontSize = 11.sp)
    }
}

private fun dishDescription(dish: Dish, language: String): String {
    val ru = mapOf(
        "Kappa maki" to "Ролл с огурцом", "Avokado maki" to "Ролл с авокадо", "Sake maki" to "Ролл с лососем",
        "Maguro maki" to "Ролл с тунцом", "Unagi maki" to "Ролл с угрём, огурцом и соусом терияки",
        "Ebi maki" to "Ролл с тигровой креветкой", "Sake yaki maki" to "Ролл с запечённым лососем",
        "Surimi maki" to "Ролл с сурими", "Ebi tempura maki" to "Ролл с тигровой креветкой в темпуре",
        "Philadelphia" to "Лосось, сливочный сыр и огурец", "Philadelphia white" to "Лосось, огурец, авокадо, сливочный сыр и кунжут",
        "Philadelphia gold" to "Лосось, огурец, авокадо, сливочный сыр и икра масаго", "California" to "Сурими, огурец, авокадо и икра масаго",
        "Crimson" to "Запечённый лосось, огурец, сливочный сыр и масаго", "Bronze" to "Лосось, тигровые креветки, томат и масаго",
        "Cream" to "Лосось, тигровые креветки, авокадо, огурец и сливочный сыр", "Coral" to "Огурец, сладкий перец, салат, томаты, чука и картофель пай",
        "Platinum" to "Лосось, авокадо, огурец, масаго и соус из сладкого перца", "Pastel" to "Овощи темпура, сливочный сыр и фурикакэ",
        "Brown" to "Тигровые креветки темпура, угорь, авокадо, огурец и терияки", "Green" to "Запечённая курица, гуакамоле, томатная сальса и хрустящий чили",
        "Rubby" to "Овощи темпура, тигровые креветки и гуакамоле", "Salmon tataki" to "Опалённый лосось, угорь, огурец, авокадо и том-ям",
        "Tuna tataki" to "Опалённый тунец, креветки темпура, сладкий перец и сливочный сыр", "Silver" to "Омлет тамаго, сливочный сыр и острый лосось",
        "Copper" to "Овощи темпура, острый тунец и масаго", "Orange" to "Курица, сливочный сыр, огурец, острые креветки и фурикакэ",
        "Pink" to "Салатный микс, сурими и хрустящая посыпка", "Red" to "Курица, салат, сливочный сыр, томатная сальса и кунжут",
        "Purple" to "Сливочный сыр, огурец, тунец yellowfin и мандариновый соус", "Glossy" to "Лосось, авокадо, сливочный сыр, огурец, масаго и острый соус",
        "Flame" to "Лосось, тунец, тигровые креветки, нити чили и фурикакэ", "Emerald" to "Тигровые креветки, сливочный сыр, огурец и авокадо",
        "Garnet" to "Авокадо, тартар из тунца, опалённый лосось и хрустящая темпура", "Sapphire" to "Сладкий перец, авокадо, огурец, опалённый лосось и терияки",
        "Agate" to "Лосось, огурец и сливочный сыр", "Crystal" to "Тигровые креветки темпура, салатный микс и томатный крем",
        "Iron" to "Запечённый лосось, авокадо, масаго и сырный соус", "Brass" to "Сурими, авокадо, масаго и сырный соус",
        "Stone" to "Овощи темпура, сливочный сыр, креветки и сырный соус", "Sand" to "Сливочный сыр, омлет тамаго, острый лосось и кунжут",
        "Marble" to "Курица, огурец, сливочный сыр, сырный соус и кунжут", "Amber" to "Огурец, томат, курица, соус из сладкого перца и сырный соус",
        "Cotton" to "Авокадо, сливочный сыр, тигровые креветки, лосось и сырный соус", "Oxygen" to "Авокадо, сливочный сыр, лосось, сырный соус и терияки",
        "Opal" to "Сливочный сыр, огурец, лосось и сырный соус", "Jasper" to "Сливочный сыр, огурец, курица и сырный соус",
        "Crisp" to "Курица, сливочный сыр, огурец, сладкий перец и терияки", "Heat" to "Тигровые креветки, лосось, сливочный сыр, авокадо и терияки",
        "Melt" to "Сурими, масаго, авокадо и терияки", "Rich" to "Тигровые креветки, сливочный сыр, масаго, жареный лук и терияки",
        "Sunny" to "Лосось, сливочный сыр, жареный лук, масаго и терияки", "Cozy" to "Угорь, сливочный сыр, авокадо, масаго и терияки",
        "Glow" to "Огурец, сливочный сыр, сурими, терияки и масаго", "Gold" to "Огурец, сливочный сыр, острый лосось, терияки и кунжут",
        "Lava" to "Огурец, сливочный сыр, острый тунец и терияки",
        "Passion 32 gab." to "Сет из 32 кусочков суши и роллов", "Love 32 gab." to "Сет из 32 кусочков суши и роллов",
        "Crush 32 gab." to "Сет из 32 кусочков суши и роллов", "Feelings 48 gab." to "Сет из 48 кусочков суши и роллов",
        "Dream 48 gab." to "Сет из 48 кусочков суши и роллов", "Sushidog ar vistu" to "Хрустящий сушидог с курицей, томатной сальсой и салатом",
        "Sushidog ar lasi" to "Лосось, авокадо, сливочный сыр и картофель пай", "Miso zupa" to "Мисо-суп с тофу, грибами шиитаке и лапшой удон",
        "Miso ar lasi" to "Мисо-суп с лососем, тофу, шиитаке и удоном", "Miso ar tīģergarnelēm" to "Мисо-суп с тигровыми креветками, тофу, шиитаке и удоном",
        "Laša tartars" to "Острый тартар из лосося с кремом из авокадо на хрустящем рисовом тосте", "Tunča tartars" to "Тартар из тунца с томатным кремом на хрустящем рисовом тосте",
        "Salāti ar vistu" to "Курица, свежие огурцы, морковь по-корейски, салат и терияки", "Salāti ar garnelēm" to "Креветки, томаты, маринованные огурцы, салат и сладкий чили",
        "Salāti ar tīģergarnelēm" to "Тигровые креветки, овощи гриль, салат и сладкий чили",
        "Poke ar lasi" to "Поке с лососем, огурцом, авокадо, морковью по-корейски, эдамаме и чукой",
        "Poke ar tīģergarnelēm" to "Поке с тигровыми креветками, огурцом, авокадо, морковью по-корейски, эдамаме и чукой",
        "Poke ar vistas fileju" to "Поке с куриным филе, огурцом, авокадо, морковью по-корейски, эдамаме и чукой",
        "Veģetārais poke" to "Вегетарианское поке с томатом, огурцом, авокадо, морковью по-корейски, эдамаме и чукой",
        "Kartupeļi fri 200g." to "Картофель фри 200 г, соус на выбор", "Spring rolls 6gab." to "Овощные спринг-роллы, 6 шт., соус на выбор",
        "Tīģergarneles tempurā 6.gab" to "Тигровые креветки в темпуре, 6 шт., соус на выбор",
        "Jalapeno siera bumbiņas 6gab." to "Сырные шарики с халапеньо, 6 шт., соус на выбор", "Vistas nageti 6 gab." to "Куриные наггетсы, 6 шт., соус на выбор",
        "Negāzēts ūdens Zaķumuiža 0.7l" to "Негазированная вода Zaķumuiža 0,7 л", "Gāzēts ūdens Sanpellegrino 0.5l" to "Газированная вода Sanpellegrino 0,5 л",
        "Coca-Cola 0.33l" to "Coca-Cola 0,33 л", "Coca-Cola Zero 0.33l" to "Coca-Cola Zero 0,33 л", "Sprite 0.33l" to "Sprite 0,33 л", "Fanta 0.33l" to "Fanta 0,33 л"
    )
    val en = mapOf(
        "Kappa maki" to "Maki roll with cucumber", "Avokado maki" to "Maki roll with avocado", "Sake maki" to "Maki roll with salmon",
        "Maguro maki" to "Maki roll with tuna", "Unagi maki" to "Maki roll with eel, cucumber and teriyaki sauce",
        "Ebi maki" to "Maki roll with tiger prawn", "Sake yaki maki" to "Maki roll with baked salmon",
        "Surimi maki" to "Maki roll with surimi", "Ebi tempura maki" to "Maki roll with tempura tiger prawn",
        "Philadelphia" to "Salmon, cream cheese and cucumber", "Philadelphia white" to "Salmon, cucumber, avocado, cream cheese and sesame",
        "Philadelphia gold" to "Salmon, cucumber, avocado, cream cheese and masago roe", "California" to "Surimi, cucumber, avocado and masago roe",
        "Crimson" to "Baked salmon, cucumber, cream cheese and masago", "Bronze" to "Salmon, tiger prawns, tomato and masago",
        "Cream" to "Salmon, tiger prawns, avocado, cucumber and cream cheese", "Coral" to "Cucumber, bell pepper, lettuce, tomatoes, chukka and potato pai",
        "Platinum" to "Salmon, avocado, cucumber, masago and bell pepper sauce", "Pastel" to "Tempura vegetables, cream cheese and furikake",
        "Brown" to "Tempura tiger prawns, eel, avocado, cucumber and teriyaki", "Green" to "Baked chicken, guacamole, tomato salsa and chilli crunch",
        "Rubby" to "Tempura vegetables, tiger prawns and guacamole", "Salmon tataki" to "Seared salmon, eel, cucumber, avocado and tom yum",
        "Tuna tataki" to "Seared tuna, tempura prawns, bell pepper and cream cheese", "Silver" to "Tamago omelette, cream cheese and spicy salmon",
        "Copper" to "Tempura vegetables, spicy tuna and masago", "Orange" to "Chicken, cream cheese, cucumber, spicy prawns and furikake",
        "Pink" to "Mixed lettuce, surimi and crispy topping", "Red" to "Chicken, lettuce, cream cheese, tomato salsa and sesame",
        "Purple" to "Cream cheese, cucumber, yellowfin tuna and mandarin sauce", "Glossy" to "Salmon, avocado, cream cheese, cucumber, masago and spicy sauce",
        "Flame" to "Salmon, tuna, tiger prawns, chilli threads and furikake", "Emerald" to "Tiger prawns, cream cheese, cucumber and avocado",
        "Garnet" to "Avocado, tuna tartare, seared salmon and tempura crunch", "Sapphire" to "Bell pepper, avocado, cucumber, seared salmon and teriyaki",
        "Agate" to "Salmon, cucumber and cream cheese", "Crystal" to "Tempura tiger prawns, mixed lettuce and tomato cream",
        "Iron" to "Baked salmon, avocado, masago and cheese sauce", "Brass" to "Surimi, avocado, masago and cheese sauce",
        "Stone" to "Tempura vegetables, cream cheese, prawns and cheese sauce", "Sand" to "Cream cheese, tamago omelette, spicy salmon and sesame",
        "Marble" to "Chicken, cucumber, cream cheese, cheese sauce and sesame", "Amber" to "Cucumber, tomato, chicken, bell pepper sauce and cheese sauce",
        "Cotton" to "Avocado, cream cheese, tiger prawns, salmon and cheese sauce", "Oxygen" to "Avocado, cream cheese, salmon, cheese sauce and teriyaki",
        "Opal" to "Cream cheese, cucumber, salmon and cheese sauce", "Jasper" to "Cream cheese, cucumber, chicken and cheese sauce",
        "Crisp" to "Chicken, cream cheese, cucumber, bell pepper and teriyaki", "Heat" to "Tiger prawns, salmon, cream cheese, avocado and teriyaki",
        "Melt" to "Surimi, masago, avocado and teriyaki", "Rich" to "Tiger prawns, cream cheese, masago, fried onion and teriyaki",
        "Sunny" to "Salmon, cream cheese, fried onion, masago and teriyaki", "Cozy" to "Eel, cream cheese, avocado, masago and teriyaki",
        "Glow" to "Cucumber, cream cheese, surimi, teriyaki and masago", "Gold" to "Cucumber, cream cheese, spicy salmon, teriyaki and sesame",
        "Lava" to "Cucumber, cream cheese, spicy tuna and teriyaki",
        "Passion 32 gab." to "Sushi and roll set, 32 pieces", "Love 32 gab." to "Sushi and roll set, 32 pieces",
        "Crush 32 gab." to "Sushi and roll set, 32 pieces", "Feelings 48 gab." to "Sushi and roll set, 48 pieces",
        "Dream 48 gab." to "Sushi and roll set, 48 pieces", "Sushidog ar vistu" to "Crispy chicken sushidog with tomato salsa and lettuce",
        "Sushidog ar lasi" to "Salmon, avocado, cream cheese and crispy potato", "Miso zupa" to "Miso soup with tofu, shiitake mushrooms and udon noodles",
        "Miso ar lasi" to "Miso soup with salmon, tofu, shiitake mushrooms and udon noodles", "Miso ar tīģergarnelēm" to "Miso soup with tiger prawns, tofu, shiitake mushrooms and udon",
        "Laša tartars" to "Spicy salmon tartare with avocado cream on a crispy rice toast", "Tunča tartars" to "Tuna tartare with tomato cream on a crispy rice toast",
        "Salāti ar vistu" to "Chicken, fresh cucumber, Korean-style carrot, lettuce and teriyaki", "Salāti ar garnelēm" to "Prawns, tomatoes, pickled cucumber, lettuce and sweet chilli",
        "Salāti ar tīģergarnelēm" to "Tiger prawns, grilled vegetables, lettuce and sweet chilli",
        "Poke ar lasi" to "Salmon poke with cucumber, avocado, Korean-style carrot, edamame and chukka",
        "Poke ar tīģergarnelēm" to "Tiger prawn poke with cucumber, avocado, Korean-style carrot, edamame and chukka",
        "Poke ar vistas fileju" to "Chicken poke with cucumber, avocado, Korean-style carrot, edamame and chukka",
        "Veģetārais poke" to "Vegetarian poke with tomato, cucumber, avocado, Korean-style carrot, edamame and chukka",
        "Kartupeļi fri 200g." to "French fries 200 g, choose your sauce", "Spring rolls 6gab." to "Vegetable spring rolls, 6 pcs, choose your sauce",
        "Tīģergarneles tempurā 6.gab" to "Tempura tiger prawns, 6 pcs, choose your sauce",
        "Jalapeno siera bumbiņas 6gab." to "Jalapeño cheese bites, 6 pcs, choose your sauce", "Vistas nageti 6 gab." to "Chicken nuggets, 6 pcs, choose your sauce",
        "Negāzēts ūdens Zaķumuiža 0.7l" to "Still water Zaķumuiža 0.7 L", "Gāzēts ūdens Sanpellegrino 0.5l" to "Sparkling water Sanpellegrino 0.5 L",
        "Coca-Cola 0.33l" to "Coca-Cola 0.33 L", "Coca-Cola Zero 0.33l" to "Coca-Cola Zero 0.33 L", "Sprite 0.33l" to "Sprite 0.33 L", "Fanta 0.33l" to "Fanta 0.33 L"
    )
    return when (language) {
        "RU" -> ru[dish.name] ?: "Состав уточняется"
        "EN" -> en[dish.name] ?: "Ingredients to be confirmed"
        else -> dish.description
    }
}

private val allergenInfo = mapOf(
    "Sake maki" to "4", "Maguro maki" to "4", "Unagi maki" to "4,7,10,12,13", "Ebi maki" to "1,5",
    "Sake yaki maki" to "4,10,12", "Surimi maki" to "2,4,10,12,13", "Ebi tempura maki" to "2,4,10,12",
    "Philadelphia" to "1,4", "Philadelphia white" to "1,4,13", "Philadelphia gold" to "1,4",
    "California" to "1,2,4,5,8,10", "Crimson" to "2,4,8,10,13", "Bronze" to "1,4,5", "Cream" to "1,4,5",
    "Coral" to "12,13,14", "Platinum" to "1,2,4", "Pastel" to "1,2,10,12,13",
    "Brown" to "2,4,5,7,10,12,13", "Green" to "1,7,10", "Rubby" to "2,5,10,12",
    "Salmon tataki" to "1,2,4,7,12,14", "Tuna tataki" to "1,2,4,5,7,10,12,14",
    "Silver" to "1,2,4,10,12,13", "Copper" to "2,4,7,10,12,13", "Orange" to "1,4,5,10,13",
    "Pink" to "1,4,5,10,12", "Red" to "1,2,7,10,12,13", "Purple" to "1,4,7,12",
    "Glossy" to "1,2,4,7,10,12", "Flame" to "4,5,10,12,13", "Emerald" to "1,5",
    "Garnet" to "4,10,12", "Sapphire" to "4,7,10,12", "Agate" to "1,4", "Crystal" to "1,5,7,10",
    "Iron" to "1,2,4,7,10,12", "Brass" to "1,2,4,7,10,12", "Stone" to "1,2,4,5,7,10,12",
    "Marble" to "1,2,10,12", "Amber" to "1,2,7,12", "Cotton" to "1,2,4,5,7,10,12",
    "Oxygen" to "1,2,4,7,10,12", "Opal" to "1,2,4,7,10,12", "Jasper" to "1,2,7,10,12",
    "Crisp" to "1,2,4,7,10,12", "Heat" to "1,2,4,5,7,10,12", "Rich" to "1,2,5,7,10,12",
    "Sunny" to "1,2,10,12", "Cozy" to "1,2,4,7,10,12", "Glow" to "1,2,7,12",
    "Gold" to "1,2,4,5,7,10,12", "Lava" to "1,2,4,7,10,12",
    "Poke ar lasi" to "4,6,7,10,12,13", "Poke ar tīģergarnelēm" to "4,5,6,7,10,12,13",
    "Poke ar tīģergarnelēm tempūrā" to "4,6,7,10,12,13", "Poke ar vistas fileju sous-vide" to "4,6,7,10,12,13",
    "Kartupeļi fri 200g." to "1,3,7,9", "Spring rolls 6gab." to "10,11,12,13,14",
    "Tīģergarneles tempurā 6.gab" to "5,6,7,8,12", "Jalapeno siera bumbiņas 6gab." to "1,2,3,4,12",
    "Vistas nageti 6 gab." to "1,2,3,4,5"
)

data class Dish(val name: String, val description: String, val price: Double, val category: String)

private fun russianDescription(source: String): String {
    val words = listOf(
        "Rols ar" to "Ролл с ", "Lasis" to "лососем", "lasi" to "лососем", "tīģergarneles" to "тигровые креветки",
        "tīģergarneli" to "тигровой креветкой", "tunci" to "тунцом", "zutis" to "угрём", "gurķis" to "огурцом",
        "gurķi" to "огурцом", "avokado" to "авокадо", "krēmsiers" to "сливочным сыром", "vista" to "курицей",
        "vistas fileja" to "куриное филе", "tomāts" to "томат", "tomāti" to "томаты", "paprika" to "перец",
        "masago ikri" to "икрой масаго", "sezama sēklām" to "кунжутом", "sezams" to "кунжутом",
        "teriyaki mērci" to "соусом терияки", "teriyaki mērce" to "соус терияки", "siera mērce" to "сырный соус",
        "Tempura" to "Темпура", "tempurā" to "в темпуре", "surimi" to "сурими", "salāti" to "салат",
        "gurķi" to "огурец", "edamame" to "эдамаме", "chukka salāti" to "салат чука", "korejiešu burkāni" to "морковь по-корейски",
        "izvēlies mērci" to "выбери соус", "Kraukšķīgi frī kartupeļi" to "Хрустящий картофель фри",
        "Dārzeņu spring rolls" to "Овощные спринг-роллы", "Vistas nageti" to "Куриные наггетсы"
    )
    var result = source
    words.forEach { (from, to) -> result = result.replace(from, to, ignoreCase = true) }
    return result.replace("Rols", "Ролл").replace("Suši komplekts", "Набор суши")
}

private fun allergensFor(dish: Dish): String {
    val s = (dish.name + " " + dish.description).lowercase()
    val found = mutableListOf<String>()
    if (listOf("rīsi", "tempur", "nūd", "milti", "rols").any { it in s }) found.add("1 — злаки с глютеном")
    if (listOf("olas", "omlete", "majon", "nageti").any { it in s }) found.add("3 — яйца")
    if (listOf("las", "tunc", "garnel", "zuti", "ikri", "surimi").any { it in s }) found.add("4 — рыба")
    if (listOf("garnel", "krab", "surimi").any { it in s }) found.add("5 — ракообразные")
    if (listOf("krēmsier", "siera", "siers").any { it in s }) found.add("7 — молоко")
    if ("sezam" in s) found.add("11 — кунжут")
    return if (found.isEmpty()) "Уточняется по рецептуре" else found.joinToString("\n")
}

private val menu = listOf(
    // Aukstie rolli
    Dish("Kappa maki", "Rols ar gurķi", 3.00, "Aukstie rolli"),
    Dish("Avokado maki", "Rols ar avokado", 3.50, "Aukstie rolli"),
    Dish("Sake maki", "Rols ar lasi", 4.00, "Aukstie rolli"),
    Dish("Maguro maki", "Rols ar tunci", 4.50, "Aukstie rolli"),
    Dish("Unagi maki", "Rols ar zuti, gurķi un teriyaki mērci", 5.00, "Aukstie rolli"),
    Dish("Ebi maki", "Rols ar tīģergarneli", 4.00, "Aukstie rolli"),
    Dish("Sake yaki maki", "Rols ar cepto lasi", 4.00, "Aukstie rolli"),
    Dish("Surimi maki", "Rols ar surimi", 4.00, "Aukstie rolli"),
    Dish("Ebi tempura maki", "Rols ar tīģergarneli tempurā", 5.00, "Aukstie rolli"),
    Dish("Philadelphia", "Rols ar lasi, krēmsieru un gurķi", 10.00, "Aukstie rolli"),
    Dish("Philadelphia white", "Lasis, gurķis, avokado, krēmsiers un sezams", 8.00, "Aukstie rolli"),
    Dish("Philadelphia gold", "Lasis, gurķis, avokado, krēmsiers un masago", 8.50, "Aukstie rolli"),
    Dish("California", "Surimi, gurķis, avokado un masago ikri", 8.50, "Aukstie rolli"),
    Dish("Crimson", "Cepts lasis, gurķis, krēmsiers un masago", 8.50, "Aukstie rolli"),
    Dish("Bronze", "Lasis, tīģergarneles, tomāts un masago", 9.00, "Aukstie rolli"),
    Dish("Cream", "Lasis, tīģergarneles, avokado, gurķis un krēmsiers", 11.00, "Aukstie rolli"),
    Dish("Coral", "Gurķis, paprika, salāti, tomāti, chukka un burkānu pai", 7.00, "Aukstie rolli"),
    Dish("Platinum", "Lasis, avokado, gurķis, masago un paprikas mērce", 11.00, "Aukstie rolli"),
    Dish("Pastel", "Tempura dārzeņi, krēmsiers un furikake", 7.00, "Aukstie rolli"),
    Dish("Brown", "Tīģergarneles tempurā, zutis, avokado, gurķis un teriyaki", 12.00, "Aukstie rolli"),
    Dish("Green", "Cepta vista, gvakamole, tomātu salsa un čilli kraukšķi", 9.00, "Aukstie rolli"),
    Dish("Rubby", "Tempura dārzeņi, tīģergarneles un gvakamole", 8.50, "Aukstie rolli"),
    Dish("Salmon tataki", "Apdedzināts lasis, zutis, gurķis, avokado un tom yum", 13.00, "Aukstie rolli"),
    Dish("Tuna tataki", "Apdedzināts tuncis, tempura garneles, paprika un krēmsiers", 13.00, "Aukstie rolli"),
    Dish("Silver", "Tomago omlete, krēmsiers un pikants lasis", 9.00, "Aukstie rolli"),
    Dish("Copper", "Tempura dārzeņi, pikants tuncis un masago", 10.00, "Aukstie rolli"),
    Dish("Orange", "Vista, krēmsiers, gurķis, pikantas garneles un furikake", 8.50, "Aukstie rolli"),
    Dish("Pink", "Salātu mix, surimi un kraukšķi", 7.50, "Aukstie rolli"),
    Dish("Red", "Vista, salāti, krēmsiers, tomātu salsa un sezams", 8.00, "Aukstie rolli"),
    Dish("Purple", "Krēmsiers, gurķis, yellowfin tuncis un mandarīnu mērce", 11.00, "Aukstie rolli"),
    Dish("Glossy", "Lasis, avokado, krēmsiers, gurķis, masago un spicy mērce", 12.00, "Aukstie rolli"),
    Dish("Flame", "Lasis, tuncis, tīģergarneles, čilli diegi un furikake", 11.00, "Aukstie rolli"),
    Dish("Emerald", "Tīģergarneles, krēmsiers, gurķis un avokado", 8.00, "Aukstie rolli"),
    Dish("Garnet", "Avokado, tunča tartars, apdedzināts lasis un tempura kraukšķi", 11.50, "Aukstie rolli"),
    Dish("Sapphire", "Paprika, avokado, gurķis, apdedzināts lasis un teriyaki", 10.30, "Aukstie rolli"),
    Dish("Agate", "Lasis, gurķis un krēmsiers", 5.60, "Aukstie rolli"),
    Dish("Crystal", "Tīģergarneles tempurā, salātu mix un tomātu krēms", 7.00, "Aukstie rolli"),
    // Karstie rolli
    Dish("Iron", "Cepts lasis, avokado, masago un siera mērce", 9.50, "Karstie rolli"),
    Dish("Brass", "Surimi, avokado, masago un siera mērce", 8.50, "Karstie rolli"),
    Dish("Stone", "Tempura dārzeņi, krēmsiers, garneles un siera mērce", 8.50, "Karstie rolli"),
    Dish("Sand", "Krēmsiers, tomago omlete, pikants lasis un sezams", 8.00, "Karstie rolli"),
    Dish("Marble", "Vista, gurķis, krēmsiers, siera mērce un sezams", 7.00, "Karstie rolli"),
    Dish("Amber", "Gurķis, tomāts, vista, paprikas un siera mērce", 7.00, "Karstie rolli"),
    Dish("Cotton", "Avokado, krēmsiers, tīģergarneles, lasis un siera mērce", 9.50, "Karstie rolli"),
    Dish("Oxygen", "Avokado, krēmsiers, lasis, siera un teriyaki mērce", 11.00, "Karstie rolli"),
    Dish("Opal", "Krēmsiers, gurķis, lasis un siera mērce", 8.00, "Karstie rolli"),
    Dish("Jasper", "Krēmsiers, gurķis, vista un siera mērce", 8.00, "Karstie rolli"),
    // Tempura
    Dish("Crisp", "Vista, krēmsiers, gurķis, paprika un teriyaki", 8.00, "Tempura"),
    Dish("Heat", "Tīģergarneles, lasis, krēmsiers, avokado un teriyaki", 10.00, "Tempura"),
    Dish("Melt", "Surimi, masago, avokado un teriyaki", 8.00, "Tempura"),
    Dish("Rich", "Tīģergarneles, krēmsiers, masago, cepts sīpols un teriyaki", 9.00, "Tempura"),
    Dish("Sunny", "Lasis, krēmsiers, cepts sīpols, masago un teriyaki", 9.00, "Tempura"),
    Dish("Cozy", "Zutis, krēmsiers, avokado, masago un teriyaki", 11.00, "Tempura"),
    Dish("Glow", "Gurķis, krēmsiers, surimi, teriyaki un masago", 9.00, "Tempura"),
    Dish("Gold", "Gurķis, krēmsiers, pikants lasis, teriyaki un sezams", 11.00, "Tempura"),
    Dish("Lava", "Gurķis, krēmsiers, pikants tuncis un teriyaki", 12.00, "Tempura"),
    // Sets
    Dish("Passion 32 gab.", "Suši komplekts, 32 gabali", 32.00, "Suši komplekti"),
    Dish("Love 32 gab.", "Suši komplekts, 32 gabali", 30.00, "Suši komplekti"),
    Dish("Crush 32 gab.", "Suši komplekts, 32 gabali", 20.00, "Suši komplekti"),
    Dish("Feelings 48 gab.", "Suši komplekts, 48 gabali", 35.00, "Suši komplekti"),
    Dish("Dream 48 gab.", "Suši komplekts, 48 gabali", 49.00, "Suši komplekti"),
    // Sushidogs
    Dish("Sushidog ar vistu", "Kraukšķīgs rols ar vistu, tomātu salsu un salātiem", 9.00, "Sushidogs"),
    Dish("Sushidog ar lasi", "Lasis, avokado, krēmsiers un kartupeļu pai", 10.00, "Sushidogs"),
    // Zupas
    Dish("Miso zupa", "Miso zupa ar tofu, shiitake sēnēm un udon nūdelēm", 3.50, "Zupas"),
    Dish("Miso ar lasi", "Miso zupa ar lasi, tofu, shiitake sēnēm un udon nūdelēm", 4.50, "Zupas"),
    Dish("Miso ar tīģergarnelēm", "Miso zupa ar tīģergarnelēm, tofu, shiitake un udon", 4.50, "Zupas"),
    // Tartar
    Dish("Laša tartars", "Pikants laša tartars ar avokado krēmu uz kraukšķīga rīsu tosta", 9.50, "Tartar"),
    Dish("Tunča tartars", "Tunča tartars ar tomātu krēmu uz kraukšķīga rīsu tosta", 10.50, "Tartar"),
    // Salāti
    Dish("Salāti ar vistu", "Vista, svaigi gurķi, korejiešu burkāni, salāti un teriyaki", 7.50, "Salāti"),
    Dish("Salāti ar garnelēm", "Garneles, tomāti, marinēti gurķi, salāti un sweet chilli", 7.50, "Salāti"),
    Dish("Salāti ar tīģergarnelēm", "Tīģergarneles, grilēti dārzeņi, salāti un sweet chilli", 8.50, "Salāti"),
    // Poke
    Dish("Poke ar lasi", "Lasis, gurķis, avokado, korejiešu burkāni, edamame un chukka salāti", 10.50, "Poke"),
    Dish("Poke ar tīģergarnelēm", "Tīģergarneles, gurķis, avokado, korejiešu burkāni, edamame un chukka salāti", 10.00, "Poke"),
    Dish("Poke ar vistas fileju", "Vistas fileja, gurķis, avokado, korejiešu burkāni, edamame un chukka salāti", 9.00, "Poke"),
    Dish("Veģetārais poke", "Tomāts, gurķis, avokado, korejiešu burkāni, edamame un chukka salāti", 8.00, "Poke"),
    // Uzkodas
    Dish("Kartupeļi fri 200g.", "Kraukšķīgi frī kartupeļi, izvēlies mērci", 2.00, "Uzkodas"),
    Dish("Spring rolls 6gab.", "Dārzeņu spring rolls, izvēlies mērci", 3.50, "Uzkodas"),
    Dish("Tīģergarneles tempurā 6.gab", "Tīģergarneles kraukšķīgā tempurā, izvēlies mērci", 5.00, "Uzkodas"),
    Dish("Jalapeno siera bumbiņas 6gab.", "Siera bumbiņas ar halapenjo, izvēlies mērci", 4.00, "Uzkodas"),
    Dish("Vistas nageti 6 gab.", "Vistas nageti, izvēlies mērci", 4.50, "Uzkodas"),
    // Dzērieni
    Dish("Negāzēts ūdens Zaķumuiža 0.7l", "Negāzēts ūdens", 2.00, "Dzērieni"),
    Dish("Gāzēts ūdens Sanpellegrino 0.5l", "Gāzēts ūdens", 2.50, "Dzērieni"),
    Dish("Coca-Cola 0.33l", "Dzēriens", 1.80, "Dzērieni"),
    Dish("Coca-Cola Zero 0.33l", "Dzēriens", 1.80, "Dzērieni"),
    Dish("Sprite 0.33l", "Dzēriens", 1.80, "Dzērieni"),
    Dish("Fanta 0.33l", "Dzēriens", 1.80, "Dzērieni")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent { PreviewApp() }
    }
}

@Composable
private fun PreviewApp() {
    var splash by remember { mutableStateOf(true) }
    var authorized by remember { mutableStateOf(false) }
    var accountName by remember { mutableStateOf("Александр") }
    var accountPhone by remember { mutableStateOf("+371 2XXXXXXX") }
    var customerName by remember { mutableStateOf("Александр") }
    var customerPhone by remember { mutableStateOf("+371 26 232 316") }
    LaunchedEffect(Unit) {
        delay(1800)
        splash = false
    }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Black, surface = Panel, primary = Gold, onPrimary = Black,
        onBackground = Cream, onSurface = Cream
    )) {
        Surface(Modifier.fillMaxSize(), color = Black) {
            when {
                splash -> SplashScreen()
                !authorized -> DemoLoginScreen(onContinue = { n, p -> customerName = n; customerPhone = p; authorized = true })
                else -> MenuScreen(customerName, customerPhone)
            }
        }
    }
}

@Composable
private fun BrandMark(modifier: Modifier = Modifier) {
    AsyncImage(
        model = BRAND_LOGO_URL,
        contentDescription = "23KITCHEN Sushi Riga logo",
        modifier = modifier.size(190.dp),
        contentScale = ContentScale.Fit
    )
}

@Composable
private fun SplashScreen() {
    Box(Modifier.fillMaxSize().background(Black), contentAlignment = Alignment.Center) {
        BrandMark(Modifier.size(230.dp))
    }
}

@Composable
private fun DemoLoginScreen(onContinue: (String, String) -> Unit) {
    var countryCode by remember { mutableStateOf("+371") }
    var phone by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Gold, unfocusedBorderColor = Gold.copy(alpha = .35f),
        focusedTextColor = Cream, unfocusedTextColor = Cream,
        focusedLabelColor = Gold, unfocusedLabelColor = Cream.copy(alpha = .6f),
        cursorColor = Gold
    )
    Column(
        Modifier.fillMaxSize().background(Black).padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BrandMark()
        Spacer(Modifier.height(36.dp))
        Text("Добро пожаловать", color = Cream, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Войдите, чтобы продолжить", color = Cream.copy(alpha = .6f), fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp, bottom = 28.dp))
        OutlinedTextField(
            value = name, onValueChange = { name = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Ваше имя") }, singleLine = true, shape = RoundedCornerShape(14.dp), colors = fieldColors
        )
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = countryCode, onValueChange = { countryCode = it.filter { ch -> ch.isDigit() || ch == '+' }.take(5) },
                modifier = Modifier.width(112.dp), label = { Text("Код") }, singleLine = true,
                shape = RoundedCornerShape(14.dp), colors = fieldColors
            )
            OutlinedTextField(
                value = phone, onValueChange = { phone = it.filter { ch -> ch.isDigit() || ch == ' ' || ch == '-' } },
                modifier = Modifier.weight(1f), label = { Text("Номер телефона") }, placeholder = { Text("26 232 316") },
                singleLine = true, shape = RoundedCornerShape(14.dp), colors = fieldColors
            )
        }
        Spacer(Modifier.height(22.dp))
        Button(
            onClick = { onContinue(name.ifBlank { "Александр" }, "${countryCode.ifBlank { "+371" }} ${phone.ifBlank { "26 232 316" }}") }, modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black)
        ) { Text("ПРОДОЛЖИТЬ", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
        TextButton(onClick = { onContinue(name.ifBlank { "Александр" }, phone.ifBlank { "+371 26 232 316" }) }, modifier = Modifier.padding(top = 8.dp)) {
            Text("Продолжить как гость", color = Gold)
        }
        Text("Демо-режим · SMS-проверка отключена", color = Cream.copy(alpha = .38f), fontSize = 11.sp, modifier = Modifier.padding(top = 24.dp))
    }
}

@Composable
private fun AdminCatalogScreen(
    menuItems: List<Dish>,
    photoOverrides: Map<String, String>,
    onSave: (Int, Dish, String) -> Unit
) {
    var selectedIndex by remember { mutableIntStateOf(-1) }
    val selected = menuItems.getOrNull(selectedIndex)
    var name by remember(selectedIndex, selected?.name) { mutableStateOf(selected?.name ?: "") }
    var description by remember(selectedIndex, selected?.description) { mutableStateOf(selected?.description ?: "") }
    var price by remember(selectedIndex, selected?.price) { mutableStateOf(selected?.price?.toString() ?: "") }
    var category by remember(selectedIndex, selected?.category) { mutableStateOf(selected?.category ?: "") }
    var photo by remember(selectedIndex, selected?.name) { mutableStateOf(selected?.let { photoOverrides[it.name] ?: dishPhotos[it.name] ?: "" } ?: "") }
    val context = LocalContext.current
    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            photo = uri.toString()
        }
    }
    val fieldColors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, unfocusedBorderColor = Gold.copy(alpha = .35f),
        focusedTextColor = Cream, unfocusedTextColor = Cream, focusedLabelColor = Gold,
        unfocusedLabelColor = Cream.copy(alpha = .6f), cursorColor = Gold)
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(if (selected == null) "23KITCHEN · УПРАВЛЕНИЕ КОНТЕНТОМ" else "23KITCHEN · РЕДАКТОР ПРОДУКТА",
            color = Gold, fontSize = 19.sp, fontWeight = FontWeight.Black)
        Text("Изменения сохраняются на этом устройстве. Локальная админ-панель предпросмотра.",
            color = Cream.copy(alpha = .55f), fontSize = 11.sp, modifier = Modifier.padding(top = 5.dp, bottom = 12.dp))
        if (selected == null) {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                items(menuItems.size) { index ->
                    val dish = menuItems[index]
                    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).clickable { selectedIndex = index }.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(model = photoOverrides[dish.name] ?: dishPhotos[dish.name], contentDescription = null,
                            modifier = Modifier.size(58.dp), contentScale = ContentScale.Crop)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(dish.name, color = Cream, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(dish.category + " · " + "%.2f €".format(dish.price), color = Gold, fontSize = 11.sp)
                        }
                        Icon(Icons.Filled.Edit, contentDescription = "Edit", tint = Gold)
                    }
                }
            }
        } else {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                AsyncImage(model = photo, contentDescription = null, modifier = Modifier.fillMaxWidth().height(150.dp), contentScale = ContentScale.Crop)
                OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Название") }, singleLine = true, colors = fieldColors)
                OutlinedTextField(description, { description = it }, Modifier.fillMaxWidth(), label = { Text("Описание") }, minLines = 2, colors = fieldColors)
                OutlinedTextField(price, { price = it }, Modifier.fillMaxWidth(), label = { Text("Цена, €") }, singleLine = true, colors = fieldColors)
                OutlinedTextField(category, { category = it }, Modifier.fillMaxWidth(), label = { Text("Категория") }, singleLine = true, colors = fieldColors)
                OutlinedTextField(photo, { photo = it }, Modifier.fillMaxWidth(), label = { Text("Ссылка на фотографию (URL)") }, minLines = 2, colors = fieldColors)
                OutlinedButton(onClick = { imagePicker.launch(arrayOf("image/*")) }, modifier = Modifier.fillMaxWidth(),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Gold), colors = ButtonDefaults.outlinedButtonColors(contentColor = Gold)) {
                    Text("ВЫБРАТЬ ФОТО ИЗ ГАЛЕРЕИ")
                }
                Text("Можно вставить URL или выбрать изображение из галереи телефона. Выбранное фото сохранится локально.",
                    color = Cream.copy(alpha = .45f), fontSize = 10.sp)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = { selectedIndex = -1 }, modifier = Modifier.weight(1f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Gold), colors = ButtonDefaults.outlinedButtonColors(contentColor = Gold)) { Text("Назад") }
                Button(onClick = {
                    val parsedPrice = price.replace(",", ".").toDoubleOrNull() ?: selected.price
                    onSave(selectedIndex, selected.copy(name = name.ifBlank { selected.name }, description = description,
                        price = parsedPrice, category = category.ifBlank { selected.category }), photo)
                    selectedIndex = -1
                }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black)) {
                    Text("СОХРАНИТЬ", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun MenuScreen(customerName: String, customerPhone: String) {
    val context = LocalContext.current
    val catalogPrefs = remember { context.getSharedPreferences("23kitchen_catalog", Context.MODE_PRIVATE) }
    var menuItems by remember {
        mutableStateOf(menuItems.mapIndexed { index, base ->
            val raw = catalogPrefs.getString("product_$index", null)
            if (raw.isNullOrBlank()) base else runCatching {
                val j = org.json.JSONObject(raw)
                base.copy(name = j.optString("name", base.name),
                    description = j.optString("description", base.description),
                    price = j.optDouble("price", base.price),
                    category = j.optString("category", base.category))
            }.getOrDefault(base)
        })
    }
    var photoOverrides by remember {
        mutableStateOf(menuItems.mapIndexedNotNull { index, base ->
            val raw = catalogPrefs.getString("product_$index", null)
            val photo = if (raw.isNullOrBlank()) dishPhotos[base.name] else runCatching {
                org.json.JSONObject(raw).optString("photo", dishPhotos[base.name] ?: "")
            }.getOrDefault(dishPhotos[base.name] ?: "")
            if (photo.isNullOrBlank()) null else (menuItems.getOrNull(index)?.name ?: base.name) to photo
        }.toMap())
    }
    var language by remember { mutableStateOf("RU") }
    var selectedCategory by remember { mutableStateOf("Visi") }
    var cart by remember { mutableStateOf(mapOf<String, Int>()) }
    var page by remember { mutableStateOf("home") }
    var searchQuery by remember { mutableStateOf("") }
    var selectedDish by remember { mutableStateOf<Dish?>(null) }
    var favorites by remember { mutableStateOf(setOf<String>()) }
    val context = LocalContext.current
    val wheelPrefs = remember { context.getSharedPreferences("23kitchen_wheel", Context.MODE_PRIVATE) }
    var wheelDate by remember { mutableStateOf(wheelPrefs.getString("last_spin_date", "") ?: "") }
    var wheelPrize by remember { mutableStateOf(wheelPrefs.getString("last_prize", "") ?: "") }

    val categories = listOf("Visi", "Aukstie rolli", "Karstie rolli", "Tempura", "Suši komplekti", "Sushidogs", "Zupas", "Tartar", "Salāti", "Poke", "Uzkodas", "Dzērieni")
    val categoryLabels = when (language) {
        "RU" -> mapOf("Visi" to "Все", "Aukstie rolli" to "Холодные роллы", "Karstie rolli" to "Тёплые роллы", "Tempura" to "Темпура", "Suši komplekti" to "Сеты", "Sushidogs" to "Сушидоги", "Zupas" to "Супы", "Tartar" to "Тартары", "Salāti" to "Салаты", "Poke" to "Поке", "Uzkodas" to "Закуски", "Dzērieni" to "Напитки")
        "EN" -> mapOf("Visi" to "All", "Aukstie rolli" to "Cold rolls", "Karstie rolli" to "Hot rolls", "Tempura" to "Tempura", "Suši komplekti" to "Sushi sets", "Sushidogs" to "Sushi dogs", "Zupas" to "Soups", "Tartar" to "Tartare", "Salāti" to "Salads", "Poke" to "Poke bowls", "Uzkodas" to "Snacks", "Dzērieni" to "Drinks")
        else -> categories.associateWith { it }
    }
    val total = menuItems.sumOf { it.price * (cart[it.name] ?: 0) }
    val count = cart.values.sum()
    val isRu = language == "RU"
    val isEn = language == "EN"

    BackHandler(enabled = page != "home" || selectedDish != null) {
        if (selectedDish != null) selectedDish = null else page = "home"
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Black, surface = Panel, primary = Gold, onPrimary = Black,
        onBackground = Cream, onSurface = Cream
    )) {
        Surface(Modifier.fillMaxSize(), color = Black) {
            Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.systemBars)) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(66.dp).clickable { page = "home" }, contentAlignment = Alignment.CenterStart) { BrandMark(Modifier.size(66.dp)) }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (page != "home") TextButton(onClick = { page = "home" }) { Text("‹ " + if (isRu) "Назад" else if (isEn) "Back" else "Atpakaļ", color = Gold) }
                        TextButton(onClick = { language = when (language) { "RU" -> "LV"; "LV" -> "EN"; else -> "RU" } }) {
                            Text(language, color = Gold, fontWeight = FontWeight.Bold)
                        }
                        TextButton(onClick = { page = "cart" }) {
                            Text("▣  $count", color = Gold, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                when (page) {
                    "wheel" -> {
                        FortuneWheelScreen(language, wheelDate, wheelPrize) { prize ->
                            val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date())
                            wheelDate = today; wheelPrize = prize.key
                            wheelPrefs.edit().putString("last_spin_date", today).putString("last_prize", prize.key).apply()
                        }
                    }
                    "admin" -> {
                        AdminCatalogScreen(menuItems = menuItems, photoOverrides = photoOverrides,
                            onSave = { index, updated, photo ->
                                val next = menuItems.toMutableList()
                                val oldName = next[index].name
                                next[index] = updated
                                menuItems = next
                                photoOverrides = photoOverrides.toMutableMap().also { it.remove(oldName); it[updated.name] = photo }
                                val json = org.json.JSONObject().put("name", updated.name)
                                    .put("description", updated.description).put("price", updated.price)
                                    .put("category", updated.category).put("photo", photo)
                                catalogPrefs.edit().putString("product_$index", json.toString()).apply()
                            }
                        )
                    }
                    "home" -> {
                        LazyColumn(
                            Modifier.weight(1f),
                            contentPadding = PaddingValues(bottom = 20.dp),
                            verticalArrangement = Arrangement.spacedBy(18.dp)
                        ) {
                            item {
                                Box(
                                    Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                                        .height(250.dp)
                                        .background(Panel, RoundedCornerShape(22.dp))
                                ) {
                                    AsyncImage(
                                        model = dishPhotos["Passion 32 gab."],
                                        contentDescription = "23KITCHEN sushi set",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                    Box(Modifier.fillMaxSize().background(Color(0x99000000)))
                                    Column(
                                        Modifier.align(Alignment.BottomStart).padding(22.dp)
                                    ) {
                                        Text("23KITCHEN  ·  RIGA", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                                        Spacer(Modifier.height(8.dp))
                                        Text(if (isRu) "ВКУС, КОТОРЫЙ\nЗАПОМИНАЕТСЯ" else if (isEn) "A TASTE TO\nREMEMBER" else "GARŠA, KAS\nPALIEK ATMIŅĀ",
                                            color = Cream, fontSize = 27.sp, lineHeight = 31.sp, fontWeight = FontWeight.Black)
                                        Spacer(Modifier.height(14.dp))
                                        Button(
                                            onClick = { page = "menu"; selectedCategory = "Visi"; searchQuery = "" },
                                            colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black),
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            Text(if (isRu) "СМОТРЕТЬ МЕНЮ  →" else if (isEn) "EXPLORE MENU  →" else "SKATĪT ĒDIENKARTI  →", fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                            item {
                                Column(Modifier.padding(horizontal = 18.dp)) {
                                    Text(if (isRu) "Выбирай настроение" else if (isEn) "Choose your mood" else "Izvēlies savu noskaņu",
                                        color = Cream, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                    Text(if (isRu) "Свежие роллы, горячая темпура и любимые сеты"
                                        else "Svaigi rolli, karsta tempura un iecienītie komplekti",
                                        color = Cream.copy(alpha = .58f), fontSize = 12.sp,
                                        modifier = Modifier.padding(top = 5.dp))
                                }
                            }
                            item {
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    val quick = categories.drop(1)
                                    items(quick) { category ->
                                        val label = categoryLabels[category] ?: category
                                        val categoryIcon = when (category) {
                                            "Aukstie rolli" -> Icons.Filled.RestaurantMenu
                                            "Karstie rolli" -> Icons.Filled.RamenDining
                                            "Tempura" -> Icons.Filled.Fastfood
                                            "Suši komplekti" -> Icons.Filled.SetMeal
                                            "Sushidogs" -> Icons.Filled.LunchDining
                                            "Zupas" -> Icons.Filled.SoupKitchen
                                            "Tartar" -> Icons.Filled.Restaurant
                                            "Salāti" -> Icons.Filled.Restaurant
                                            "Poke" -> Icons.Filled.RamenDining
                                            "Uzkodas" -> Icons.Filled.Fastfood
                                            else -> Icons.Filled.LocalDrink
                                        }
                                        Box(
                                            Modifier.width(154.dp).height(104.dp)
                                                .background(Panel, RoundedCornerShape(16.dp))
                                                .clickable {
                                                    selectedCategory = category
                                                    page = "menu"
                                                }
                                        ) {
                                            Box(Modifier.fillMaxSize().background(Panel))
                                            Box(Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.Center) {
                                                Icon(categoryIcon, contentDescription = label, tint = Gold, modifier = Modifier.size(42.dp))
                                            }
                                            Box(
                                                Modifier.fillMaxSize()
                                                    .background(Color(0x55000000))
                                            )
                                            Column(
                                                Modifier.align(Alignment.BottomStart).padding(13.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text("✦", color = Gold, fontSize = 17.sp)
                                                Text(
                                                    label,
                                                    color = Cream,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 13.sp,
                                                    maxLines = 2
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            item {
                                Button(onClick = { page = "wheel" }, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(56.dp), colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black), shape = RoundedCornerShape(15.dp)) { Text(if (isRu) "🎡 КОЛЕСО УДАЧИ · 1 РАЗ В ДЕНЬ" else if (isEn) "🎡 LUCKY WHEEL · ONCE A DAY" else "🎡 LAIMES RATS · REIZI DIENĀ", fontWeight = FontWeight.Black) }
                            }
                            item {
                                Row(
                                    Modifier.fillMaxWidth().padding(horizontal = 18.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(if (isRu) "Популярное" else if (isEn) "Popular" else "Populārākie", color = Cream, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                    TextButton(onClick = { page = "menu"; selectedCategory = "Visi" }) {
                                        Text(if (isRu) "Всё меню →" else if (isEn) "Full menu →" else "Visa ēdienkarte →", color = Gold)
                                    }
                                }
                            }
                            items(menuItems.filter { it.name in listOf("Philadelphia", "Passion 32 gab.", "Cream") }) { dish ->
                                Row(
                                    Modifier.fillMaxWidth().clickable { selectedDish = dish }.padding(horizontal = 16.dp)
                                        .background(Panel, RoundedCornerShape(17.dp)).padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    AsyncImage(
                                        model = photoOverrides[dish.name] ?: dishPhotos[dish.name], contentDescription = dish.name,
                                        modifier = Modifier.size(100.dp).background(Color(0xFF29251D), RoundedCornerShape(12.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                    Spacer(Modifier.width(13.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(dish.name, color = Cream, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                        Text(dishDescription(dish, language), color = Cream.copy(alpha = .6f), fontSize = 11.sp, maxLines = 2)
                                        Spacer(Modifier.height(7.dp))
                                        Text("%.2f €".format(dish.price), color = Gold, fontWeight = FontWeight.Bold)
                                    }
                                    FilledIconButton(
                                        onClick = { cart = cart.toMutableMap().also { it[dish.name] = (it[dish.name] ?: 0) + 1 } },
                                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = Gold, contentColor = Black)
                                    ) { Icon(Icons.Default.Add, null) }
                                }
                            }
                        }
                    }
                    "menu" -> {
                        Column {
                            Text(if (isRu) "Меню" else if (isEn) "Menu" else "Ēdienkarte", color = Cream, fontSize = 23.sp,
                                fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp))
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp),
                                placeholder = { Text(if (isRu) "Найти блюдо..." else if (isEn) "Search dishes..." else "Meklēt ēdienu...") },
                                singleLine = true,
                                shape = RoundedCornerShape(13.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Gold,
                                    unfocusedBorderColor = Gold.copy(alpha = .3f),
                                    focusedTextColor = Cream,
                                    unfocusedTextColor = Cream,
                                    cursorColor = Gold
                                )
                            )
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 14.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(categories) { item ->
                                    FilterChip(
                                        selected = selectedCategory == item,
                                        onClick = { selectedCategory = item },
                                        label = { Text(categoryLabels[item] ?: item) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Gold, selectedLabelColor = Black, labelColor = Cream
                                        )
                                    )
                                }
                            }
                            LazyColumn(
                                Modifier.weight(1f),
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(menuItems.filter { (selectedCategory == "Visi" || it.category == selectedCategory) && (searchQuery.isBlank() || it.name.contains(searchQuery, true) || it.description.contains(searchQuery, true)) }) { dish ->
                                    Row(
                                        Modifier.fillMaxWidth().clickable { selectedDish = dish }.background(Panel, RoundedCornerShape(16.dp)).padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            Modifier.size(112.dp, 104.dp).background(Color(0xFF29251D), RoundedCornerShape(12.dp)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            val photo = photoOverrides[dish.name] ?: dishPhotos[dish.name]
                                            if (photo != null) AsyncImage(
                                                model = photo, contentDescription = dish.name,
                                                modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop
                                            ) else Text("23K", color = Gold, fontSize = 23.sp, fontWeight = FontWeight.Black)
                                        }
                                        Spacer(Modifier.width(13.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(dish.name, color = Cream, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                            Text(dishDescription(dish, language), color = Cream.copy(alpha = .65f), fontSize = 11.sp, lineHeight = 15.sp)
                                            Text(if (isRu) "Подробнее · ☆" else if (isEn) "Details · ☆" else "Vairāk · ☆", color = Gold.copy(alpha = .8f), fontSize = 10.sp)
                                            Spacer(Modifier.height(6.dp))
                                            Text("%.2f €".format(dish.price), color = Gold, fontWeight = FontWeight.Bold)
                                        }
                                        FilledIconButton(
                                            onClick = { cart = cart.toMutableMap().also { it[dish.name] = (it[dish.name] ?: 0) + 1 } },
                                            colors = IconButtonDefaults.filledIconButtonColors(containerColor = Gold, contentColor = Black)
                                        ) { Icon(Icons.Default.Add, null) }
                                    }
                                }
                            }
                        }
                    }
                    "cart" -> {
                        Column(Modifier.weight(1f).fillMaxWidth().padding(18.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(if (isRu) "Корзина" else if (isEn) "Basket" else "Grozs", color = Cream, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                                if (count > 0) TextButton(onClick = { cart = emptyMap() }) { Text(if (isRu) "Очистить" else if (isEn) "Clear" else "Notīrīt", color = Gold) }
                            }
                            val chosen = menuItems.filter { (cart[it.name] ?: 0) > 0 }
                            if (chosen.isEmpty()) {
                                Text(if (isRu) "Корзина пока пуста" else if (isEn) "Your basket is empty" else "Grozs pagaidām ir tukšs",
                                    color = Cream.copy(alpha = .6f), modifier = Modifier.padding(top = 30.dp))
                            } else {
                                LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    items(chosen) { dish ->
                                        Row(
                                            Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(Modifier.weight(1f)) {
                                                Text(dish.name, color = Cream, fontWeight = FontWeight.Bold)
                                                Text("%.2f €".format(dish.price), color = Gold)
                                            }
                                            IconButton(onClick = {
                                                cart = cart.toMutableMap().also {
                                                    val n = (it[dish.name] ?: 0) - 1
                                                    if (n <= 0) it.remove(dish.name) else it[dish.name] = n
                                                }
                                            }) { Icon(Icons.Default.Remove, null, tint = Gold) }
                                            Text((cart[dish.name] ?: 0).toString(), color = Cream)
                                            IconButton(onClick = {
                                                cart = cart.toMutableMap().also { it[dish.name] = (it[dish.name] ?: 0) + 1 }
                                            }) { Icon(Icons.Default.Add, null, tint = Gold) }
                                        }
                                    }
                                }
                            }
                            Text((if (isRu) "Итого: %.2f €" else if (isEn) "Total: %.2f €" else "Kopā: %.2f €").format(total),
                                color = Gold, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 18.dp))
                            Text(if (isRu) "Режим просмотра — заказы отключены" else if (isEn) "Preview mode — ordering is disabled" else "Priekšskatījuma režīms — pasūtījumi ir atspējoti",
                                color = Cream.copy(alpha = .55f), fontSize = 12.sp)
                        }
                    }
                    "profile" -> {
                        Column(Modifier.weight(1f).fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Text(if (isRu) "Личный кабинет" else if (isEn) "My account" else "Mans profils", color = Cream, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                                BrandMark(Modifier.size(76.dp))
                                Spacer(Modifier.width(14.dp))
                                Column {
                                    Text("23KITCHEN", color = Gold, fontWeight = FontWeight.Black, fontSize = 18.sp)
                                    Text(customerName, color = Cream, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                    Text(customerPhone, color = Cream.copy(alpha = .65f), fontSize = 12.sp)
                                    Text(if (isRu) "Демо-профиль · вход без регистрации" else if (isEn) "Demo account · no registration" else "Demo profils · bez reģistrācijas", color = Gold.copy(alpha = .8f), fontSize = 10.sp)
                                }
                            }
                            wheelPrizes.firstOrNull { it.key == wheelPrize }?.let { prize ->
                                Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(if (isRu) "ТВОЙ ПРИЗ В КОЛЕСЕ УДАЧИ" else if (isEn) "YOUR LUCKY WHEEL PRIZE" else "TAVA LAIMES RATA BALVA",
                                        color = Gold, fontWeight = FontWeight.Black, fontSize = 13.sp)
                                    val prizeImage = when (prize.key) {
                                        "philadelphia" -> photoOverrides["Philadelphia"] ?: dishPhotos["Philadelphia"]
                                        "california" -> photoOverrides["California"] ?: dishPhotos["California"]
                                        "iron" -> photoOverrides["Iron"] ?: dishPhotos["Iron"]
                                        "crisp" -> photoOverrides["Crisp"] ?: dishPhotos["Crisp"]
                                        "flame" -> photoOverrides["Flame"] ?: dishPhotos["Flame"]
                                        "drink" -> dishPhotos["Coca-Cola 0.33l"]
                                        else -> photoOverrides["Philadelphia"] ?: dishPhotos["Philadelphia"]
                                    }
                                    AsyncImage(model = prizeImage, contentDescription = prize.ru, modifier = Modifier.fillMaxWidth().height(116.dp), contentScale = ContentScale.Crop)
                                    Text(wheelPrizeTitle(wheelPrize, language), color = Cream, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                                    Text(if (prize.key == "drink") "🎁 FREE" else "−15%", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Black)
                                }
                            }
                            OutlinedButton(onClick = { page = "admin" }, modifier = Modifier.fillMaxWidth(),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Gold),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Gold)) {
                                Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(if (isRu) "УПРАВЛЕНИЕ МЕНЮ И КОНТЕНТОМ" else if (isEn) "MANAGE MENU & CONTENT" else "PĀRVALDĪT ĒDIENKARTI UN SATURU")
                            }
                            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text(if (isRu) "Программа лояльности" else if (isEn) "Loyalty programme" else "Lojalitātes programma", color = Gold, fontWeight = FontWeight.Bold)
                                    Text(if (isRu) "До подарочного ролла осталось 7 заказов" else if (isEn) "7 more orders until your free roll" else "Līdz dāvanu rollim atlikušas 7 pasūtījumi", color = Cream.copy(alpha = .7f), fontSize = 12.sp)
                                    Spacer(Modifier.height(9.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) { repeat(10) { i -> Box(Modifier.size(18.dp).background(if (i < 3) Gold else Color(0xFF38332A), RoundedCornerShape(50))) } }
                                    Text(if (isRu) "3 из 10 заказов · 10-й заказ — ролл в подарок" else if (isEn) "3 of 10 orders · a free roll on your 10th order" else "3 no 10 pasūtījumiem · 10. pasūtījumā rolls dāvanā", color = Gold, fontSize = 11.sp)
                                }
                                Text("🎁", fontSize = 30.sp)
                            }
                            Text(if (isRu) "История заказов" else if (isEn) "Order history" else "Pasūtījumu vēsture", color = Cream, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                            listOf("№ 0248  ·  21.12.2026  ·  34,50 €  ·  Выполнен", "№ 0239  ·  14.12.2026  ·  28,00 €  ·  Выполнен", "№ 0231  ·  06.12.2026  ·  41,20 €  ·  Выполнен").forEach { order ->
                                Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(13.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(order, color = Cream, fontSize = 11.sp)
                                    Text("✓", color = Gold, fontWeight = FontWeight.Bold)
                                }
                            }
                            Text(if (isRu) "Избранное · ${favorites.size}" else if (isEn) "Favourites · ${favorites.size}" else "Favorīti · ${favorites.size}", color = Cream, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            if (favorites.isEmpty()) Text(if (isRu) "Сохраняйте любимые блюда, нажав ☆ в карточке блюда." else if (isEn) "Save your favourite dishes by tapping ☆ on a dish card." else "Saglabājiet iecienītos ēdienus, nospiežot ☆ pie ēdiena.", color = Cream.copy(alpha = .6f))
                            else favorites.forEach { name -> TextButton(onClick = { selectedDish = menuItems.firstOrNull { it.name == name } }) { Text("★  $name", color = Gold) } }
                            HorizontalDivider(color = Gold.copy(alpha = .25f))
                            Text(if (isRu) "Мои заказы" else if (isEn) "My orders" else "Mani pasūtījumi", color = Cream, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(if (isRu) "История заказов появится после подключения сайта. Пока это демонстрационный экран." else if (isEn) "Your order history will appear after the website is connected. This is a preview." else "Pasūtījumu vēsture būs pieejama pēc vietnes pieslēgšanas. Pagaidām šis ir demonstrācijas ekrāns.", color = Cream.copy(alpha = .6f), fontSize = 12.sp)
                            listOf(if (isRu) "Заказ № 024 · Выполнен · 32,00 €" else if (isEn) "Order #024 · Completed · €32.00" else "Pasūtījums Nr. 024 · Izpildīts · 32,00 €", if (isRu) "Заказ № 023 · Выполнен · 18,50 €" else if (isEn) "Order #023 · Completed · €18.50" else "Pasūtījums Nr. 023 · Izpildīts · 18,50 €", if (isRu) "Заказ № 022 · Выполнен · 26,00 €" else if (isEn) "Order #022 · Completed · €26.00" else "Pasūtījums Nr. 022 · Izpildīts · 26,00 €").forEach { Text("•  $it", color = Cream.copy(alpha = .8f), fontSize = 13.sp) }
                            HorizontalDivider(color = Gold.copy(alpha = .25f))
                            Text(if (isRu) "Бонусная программа" else if (isEn) "Rewards programme" else "Bonusu programma", color = Cream, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(if (isRu) "7 из 10 заказов" else if (isEn) "7 of 10 orders" else "7 no 10 pasūtījumiem", color = Gold, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            Text(if (isRu) "На 10-й завершённый заказ — ролл в подарок! Счётчик демонстрационный." else if (isEn) "Get a free roll with your 10th completed order! Demo counter." else "Par 10. pabeigto pasūtījumu — rollis dāvanā! Skaitītājs ir demonstrācijas.", color = Cream.copy(alpha = .65f), fontSize = 12.sp)
                            LinearProgressIndicator(progress = { 0.7f }, modifier = Modifier.fillMaxWidth(), color = Gold, trackColor = Panel)
                            Text(if (isRu) "Информация" else if (isEn) "Information" else "Informācija", color = Cream, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(if (isRu) "23KITCHEN · Рига" else if (isEn) "23KITCHEN · Riga" else "23KITCHEN · Rīga", color = Cream.copy(alpha = .75f))
                            Text(if (isRu) "Полное меню и актуальная информация — на официальном сайте." else if (isEn) "Full menu and updates are available on our official website." else "Pilna ēdienkarte un aktuālā informācija — oficiālajā vietnē.", color = Cream.copy(alpha = .6f), fontSize = 13.sp)
                            OutlinedButton(onClick = { page = "menu" }, border = androidx.compose.foundation.BorderStroke(1.dp, Gold), colors = ButtonDefaults.outlinedButtonColors(contentColor = Gold)) { Text(if (isRu) "Открыть меню" else if (isEn) "Open menu" else "Atvērt ēdienkarti") }
                            Text(if (isRu) "Версия 0.4 · Предварительный просмотр" else if (isEn) "Version 0.4 · Preview build" else "Versija 0.4 · Priekšskatījums", color = Cream.copy(alpha = .35f), fontSize = 11.sp)
                        }
                    }
                }

                Row(
                    Modifier.fillMaxWidth().background(Black).padding(horizontal = 6.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { page = "home" }) {
                        Text(if (isRu) "ГЛАВНАЯ" else if (isEn) "HOME" else "SĀKUMS", color = if (page == "home") Gold else Cream.copy(alpha = .55f), fontWeight = FontWeight.Bold)
                    }
                    TextButton(onClick = { page = "menu" }) {
                        Text(if (isRu) "МЕНЮ" else if (isEn) "MENU" else "ĒDIENKARTE", color = if (page == "menu") Gold else Cream.copy(alpha = .55f), fontWeight = FontWeight.Bold)
                    }
                    TextButton(onClick = { page = "cart" }) {
                        Text(if (isRu) "КОРЗИНА ($count)" else if (isEn) "BASKET ($count)" else "GROZS ($count)", color = if (page == "cart") Gold else Cream.copy(alpha = .55f), fontWeight = FontWeight.Bold)
                    }
                    TextButton(onClick = { page = "profile" }) {
                        Text(if (isRu) "ПРОФИЛЬ" else if (isEn) "ACCOUNT" else "PROFILS", color = if (page == "profile") Gold else Cream.copy(alpha = .55f), fontWeight = FontWeight.Bold)
                    }
                }
            }
            if (selectedDish != null) {
                val dish = selectedDish!!
                AlertDialog(
                    onDismissRequest = { selectedDish = null },
                    containerColor = Panel,
                    titleContentColor = Cream,
                    textContentColor = Cream,
                    title = { Text(dish.name, fontWeight = FontWeight.Bold) },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            AsyncImage(model = photoOverrides[dish.name] ?: dishPhotos[dish.name], contentDescription = dish.name, modifier = Modifier.fillMaxWidth().height(190.dp), contentScale = ContentScale.Crop)
                            Text(dishDescription(dish, language), color = Cream.copy(alpha = .75f))
                            Text(if (isRu) "Аллергены (предварительно):" else if (isEn) "Allergens (preliminary):" else "Alergēni (provizoriski):", color = Gold, fontWeight = FontWeight.Bold)
                            Text(allergensFor(dish), color = Cream.copy(alpha = .7f), fontSize = 12.sp)
                            Text(if (isRu) "Точный состав и аллергены уточняйте у ресторана." else if (isEn) "Please confirm ingredients and allergens with the restaurant." else "Precīzu sastāvu un alergēnus precizējiet restorānā.", color = Cream.copy(alpha = .4f), fontSize = 10.sp)
                            Text("%.2f €".format(dish.price), color = Gold, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                            TextButton(onClick = { favorites = if (dish.name in favorites) favorites - dish.name else favorites + dish.name }) {
                                Text(if (dish.name in favorites) (if (isRu) "★ Убрать из избранного" else if (isEn) "★ Remove from favourites" else "★ Noņemt no favorītiem") else (if (isRu) "☆ В избранное" else if (isEn) "☆ Add to favourites" else "☆ Pievienot favorītiem"), color = Gold)
                            }
                        }
                    },
                    confirmButton = {
                        Button(onClick = { cart = cart.toMutableMap().also { it[dish.name] = (it[dish.name] ?: 0) + 1 }; selectedDish = null }, colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black)) {
                            Text(if (isRu) "Добавить в корзину" else if (isEn) "Add to basket" else "Pievienot grozam")
                        }
                    },
                    dismissButton = { TextButton(onClick = { selectedDish = null }) { Text(if (isRu) "Закрыть" else if (isEn) "Close" else "Aizvērt", color = Gold) } }
                )
            }
        }
    }
}
 // Home screen refresh: premium black-and-gold landing page and bottom navigation.

