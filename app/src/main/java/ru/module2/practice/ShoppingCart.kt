package ru.module2.practice

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlin.random.Random

internal data class Product(val id: Int, val name: String, val price: Int)

internal val initialProducts = listOf(100, 150, 56).mapIndexed(::productAt)

private fun productAt(index: Int, price: Int) = Product(index, "Товар #${index + 1}", price)

private val productsSaver = Saver<List<Product>, IntArray>(
    save = { products -> products.map(Product::price).toIntArray() },
    restore = { prices -> prices.mapIndexed(::productAt) }
)

@Composable
fun ShoppingCartScreen() {
    var products by rememberSaveable(stateSaver = productsSaver) { mutableStateOf(initialProducts) }
    var deliveryNotice by remember { mutableIntStateOf(0) }
    val total = products.sumOf(Product::price)
    val context = LocalContext.current

    LaunchedEffect(deliveryNotice) {
        if (deliveryNotice > 0) {
            Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
    }

    CartContents(products, total, products.isNotEmpty(), onAdd = {
        val price = Random.nextInt(0, 100)
        products = products + productAt(products.size, price)
        if (total + price > 500) deliveryNotice++
    }, onRemove = { products = products.dropLast(1) })
}

@Composable
internal fun CartContents(
    products: List<Product>,
    total: Int,
    showRemove: Boolean,
    onAdd: () -> Unit,
    onRemove: () -> Unit
) {
    Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Корзина", style = MaterialTheme.typography.headlineMedium)
        if (products.isEmpty()) Text("Корзина пуста")
        products.forEach { product ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(product.name)
                Text("${product.price} ₽")
            }
        }
        HorizontalDivider()
        Text("Товаров на сумму: $total ₽", style = MaterialTheme.typography.titleMedium)
        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) { Text("Добавить товар") }
        if (showRemove) {
            OutlinedButton(onClick = onRemove, modifier = Modifier.fillMaxWidth()) { Text("Удалить товар") }
        }
    }
}
