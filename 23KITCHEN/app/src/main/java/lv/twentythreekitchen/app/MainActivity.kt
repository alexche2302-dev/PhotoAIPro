package lv.twentythreekitchen.app

import android.os.Bundle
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
    "Kappa maki" to "https://images.bolt.eu/store/2023/2023-08-21/962a6626-f49b-4446-9162-7cc2cde54902.png",
    "Sake maki" to "https://images.bolt.eu/store/2023/2023-08-21/d6c331a2-9937-4fbc-86b8-8e3a76a83064.png",
    "Philadelphia" to "https://images.bolt.eu/store/2023/2023-08-21/107f45ba-5e20-4935-84b7-fc2ed60f6805.jpeg",
    "Ebi tempura maki" to "https://images.bolt.eu/store/2026/2026-04-19/e35542a1-54a1-47e1-a99b-54a1f97d68a3.png",
    "Miso zupa" to "https://images.bolt.eu/store/2026/2026-12-19/42085962548be02e389cb1917668337f_1260.jpeg",
    "Poke ar tīģergarnelēm" to "https://images.bolt.eu/store/2023/2023-08-21/6e99c6f3-f438-4057-be68-f32b21b99724.png",
    "Love 32 gab." to "https://images.bolt.eu/store/2023/2023-08-21/02d55826-fcd2-4c02-899b-78d1f84ac81c.png"
)

data class Dish(val name: String, val description: String, val price: Double, val category: String)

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
    Dish("Poke ar lasi", "Lasis, gurķis, avokado, korejiešu burkāni, rukola un chukka", 10.00, "Poke"),
    Dish("Poke ar tīģergarnelēm", "Tīģergarneles, gurķis, avokado, rukola, chukka un furikake", 11.00, "Poke"),
    Dish("Poke ar tīģergarnelēm tempūrā", "Tempura garneles, gurķis, avokado, rukola un chukka", 11.00, "Poke"),
    Dish("Poke ar vistas fileju sous-vide", "Vista sous-vide, gurķis, avokado, rukola un chukka", 9.00, "Poke"),
    // Uzkodas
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
        Spacer(Modifier.height(36.dp))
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

    val categories = listOf("Visi", "Aukstie rolli", "Karstie rolli", "Tempura", "Suši komplekti", "Sushidogs", "Zupas", "Tartar", "Salāti", "Poke", "Uzkodas", "Dzērieni")
    val categoryLabels = if (language == "RU") mapOf(
        "Visi" to "Все", "Aukstie rolli" to "Холодные роллы",
        "Karstie rolli" to "Тёплые роллы", "Tempura" to "Темпура",
        "Suši komplekti" to "Сеты", "Sushidogs" to "Сушидоги",
        "Zupas" to "Супы", "Tartar" to "Тартары", "Salāti" to "Салаты",
        "Poke" to "Поке", "Uzkodas" to "Закуски", "Dzērieni" to "Напитки"
    ) else categories.associateWith { it }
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
                    BrandMark(Modifier.size(62.dp))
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
                                label = { Text(categoryLabels[item] ?: item) },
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
                                (if (language == "LV") "Kopā: %.2f €" else "Итого: %.2f €").format(total),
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
                                    Modifier.size(112.dp, 104.dp).background(Color(0xFF29251D), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    val photo = dishPhotos[dish.name]
                                    if (photo != null) {
                                        AsyncImage(
                                            model = photo,
                                            contentDescription = dish.name,
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        )
                                    } else {
                                        Text("23K", color = Gold.copy(alpha = .75f), fontSize = 23.sp, fontWeight = FontWeight.Black)
                                    }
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
                    Modifier.fillMaxWidth().background(Black).padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(if (language == "LV") "$count gab." else "$count шт.", color = Cream.copy(alpha = .65f), fontSize = 11.sp)
                        Text("%.2f €".format(total), color = Gold, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { cartOpen = !cartOpen },
                        colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Black)
                    ) {
                        Icon(Icons.Default.ShoppingBag, null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (cartOpen) { if (language == "LV") "ĒDIENKARTE" else "МЕНЮ" } else cartTitle)
                    }
                }
            }
        }
    }
}