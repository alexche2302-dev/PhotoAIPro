package lv.twentythreekitchen.app

import android.os.Bundle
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
        setContent { PreviewApp() }
    }
}

@Composable
private fun PreviewApp() {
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
