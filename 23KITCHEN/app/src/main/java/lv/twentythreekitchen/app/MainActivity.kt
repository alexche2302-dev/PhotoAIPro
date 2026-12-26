package lv.twentythreekitchen.app

import android.os.Bundle
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import kotlinx.coroutines.delay
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF101010)
private val Panel = Color(0xFF1C1C1C)
private val Gold = Color(0xFFD6B56D)
private val Cream = Color(0xFFF4EFE5)

data class Dish(val name: String, val description: String, val price: Double, val category: String)

private val menu = listOf(
    Dish("Philadelphia", "Lasis, krēmsiers, gurķis", 10.00, "Aukstie rolli"),
    Dish("Philadelphia Gold", "Lasis, gurķis, avokado, masago", 8.50, "Aukstie rolli"),
    Dish("California", "Surimi, gurķis, avokado, masago", 8.50, "Aukstie rolli"),
    Dish("Emerald", "Tīģergarneles, krēmsiers, gurķis, avokado", 8.00, "Aukstie rolli"),
    Dish("Iron", "Cepts lasis, avokado, masago, siera mērce", 9.50, "Karstie rolli"),
    Dish("Brass", "Surimi, avokado, masago, siera mērce", 8.50, "Karstie rolli"),
    Dish("Rich", "Tīģergarneles, krēmsiers, masago, teriyaki", 9.00, "Tempura"),
    Dish("Passion 32 gab.", "Suši komplekts", 32.00, "Suši komplekti"),
    Dish("Love 32 gab.", "Suši komplekts", 30.00, "Suši komplekti"),
    Dish("Poke ar lasi", "Lasis, gurķis, avokado, edamame, chukka", 10.50, "Poke"),
    Dish("Laša tartars", "Laša tartars ar avokado krēmu", 9.50, "Tartar"),
    Dish("Salāti ar vistu", "Vistas fileja, gurķi, korejiešu burkāni", 7.50, "Salāti"),
    Dish("Coca-Cola 0.33l", "Dzēriens", 1.80, "Dzērieni")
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
                !authorized -> DemoLoginScreen(onContinue = { authorized = true })
                else -> MenuScreen()
            }
        }
    }
}

@Composable
private fun BrandMark() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("23", color = Gold, fontSize = 76.sp, fontWeight = FontWeight.Black, letterSpacing = (-4).sp)
        Text("KITCHEN", color = Cream, fontSize = 27.sp, fontWeight = FontWeight.Light, letterSpacing = 8.sp)
        Spacer(Modifier.height(9.dp))
        Box(Modifier.width(116.dp).height(1.dp).background(Gold))
        Text("SUSHI  •  RĪGA", color = Gold.copy(alpha = .8f), fontSize = 10.sp, letterSpacing = 4.sp, modifier = Modifier.padding(top = 10.dp))
    }
}

@Composable
private fun SplashScreen() {
    Box(Modifier.fillMaxSize().background(Black), contentAlignment = Alignment.Center) {
        BrandMark()
    }
}

@Composable
private fun DemoLoginScreen(onContinue: () -> Unit) {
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
        Spacer(Modifier.height(54.dp))
        Text("Добро пожаловать", color = Cream, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Войдите, чтобы продолжить", color = Cream.copy(alpha = .6f), fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp, bottom = 28.dp))
        OutlinedTextField(
            value = name, onValueChange = { name = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Ваше имя") }, singleLine = true, shape = RoundedCornerShape(14.dp), colors = fieldColors
        )
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(
            value = phone, onValueChange = { phone = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("Номер телефона") }, placeholder = { Text("+371 ...") },
            singleLine = true, shape = RoundedCornerShape(14.dp), colors = fieldColors
        )
        Spacer(Modifier.height(22.dp))
        Button(
            onClick = onContinue, modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black)
        ) { Text("ПРОДОЛЖИТЬ", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
        TextButton(onClick = onContinue, modifier = Modifier.padding(top = 8.dp)) {
            Text("Продолжить как гость", color = Gold)
        }
        Text("Демо-режим · SMS-проверка отключена", color = Cream.copy(alpha = .38f), fontSize = 11.sp, modifier = Modifier.padding(top = 24.dp))
    }
}

@Composable
private fun MenuScreen() {
    var language by remember { mutableStateOf("LV") }
    var selectedCategory by remember { mutableStateOf("Visi") }
    var cart by remember { mutableStateOf(mapOf<String, Int>()) }
    var cartOpen by remember { mutableStateOf(false) }

    val categories = listOf("Visi", "Aukstie rolli", "Karstie rolli", "Tempura", "Suši komplekti", "Poke", "Tartar", "Salāti", "Dzērieni")
    val total = menu.sumOf { it.price * (cart[it.name] ?: 0) }
    val count = cart.values.sum()
    val title = if (language == "LV") "Izvēlies savu favorītu" else "Выбери своё любимое"
    val cartTitle = if (language == "LV") "Grozs" else "Корзина"
    val disabledText = if (language == "LV") "Priekšskatījuma režīms — pasūtījumi ir atspējoti" else "Режим просмотра — заказы отключены"

    MaterialTheme(colorScheme = darkColorScheme(
        background = Black, surface = Panel, primary = Gold, onPrimary = Black,
        onBackground = Cream, onSurface = Cream
    )) {
        Surface(Modifier.fillMaxSize(), color = Black) {
            Column {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("23KITCHEN", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                        Text("SUSHI  •  RĪGA", color = Cream.copy(alpha = .65f), fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { language = if (language == "LV") "RU" else "LV" }) {
                            Text(language, color = Gold)
                        }
                        IconButton(onClick = { cartOpen = !cartOpen }) {
                            BadgedBox(badge = { if (count > 0) Badge { Text(count.toString()) } }) {
                                Icon(Icons.Default.ShoppingBag, contentDescription = cartTitle, tint = Gold)
                            }
                        }
                    }
                }
                Text(
                    if (cartOpen) cartTitle else title,
                    color = Cream, fontSize = 23.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                )
                if (!cartOpen) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(categories) { item ->
                            FilterChip(
                                selected = selectedCategory == item,
                                onClick = { selectedCategory = item },
                                label = { Text(item) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Gold,
                                    selectedLabelColor = Black,
                                    labelColor = Cream
                                )
                            )
                        }
                    }
                }

                if (cartOpen) {
                    val chosen = menu.filter { (cart[it.name] ?: 0) > 0 }
                    LazyColumn(
                        Modifier.weight(1f),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(chosen) { dish ->
                            Row(
                                Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(14.dp),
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
                        item {
                            Text(
                                "Kopā / Итого: %.2f €".format(total),
                                color = Gold, fontSize = 22.sp, fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 18.dp)
                            )
                            Text(disabledText, color = Cream.copy(alpha = .6f), fontSize = 12.sp)
                        }
                    }
                } else {
                    LazyColumn(
                        Modifier.weight(1f),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(menu.filter { selectedCategory == "Visi" || it.category == selectedCategory }) { dish ->
                            Row(
                                Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    Modifier.size(86.dp).background(Color(0xFF29251D), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("23", color = Gold.copy(alpha = .75f), fontSize = 27.sp, fontWeight = FontWeight.Black)
                                }
                                Spacer(Modifier.width(13.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(dish.name, color = Cream, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Text(dish.description, color = Cream.copy(alpha = .65f), fontSize = 11.sp, lineHeight = 15.sp)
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

                Row(
                    Modifier.fillMaxWidth().background(Color(0xFF171717)).padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("$count шт.", color = Cream.copy(alpha = .65f), fontSize = 11.sp)
                        Text("%.2f €".format(total), color = Gold, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { cartOpen = !cartOpen },
                        colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black)
                    ) {
                        Icon(Icons.Default.ShoppingBag, null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (cartOpen) "MENU" else cartTitle)
                    }
                }
            }
        }
    }
}
