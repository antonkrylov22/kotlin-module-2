package ru.module2.practice

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random

// Воспроизведение исходной ошибки из задания 10 для сравнения с исправленным экраном.
class OriginalCartActivity : ComponentActivity() {
    private var totalSum = 0
    private var productSize = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PracticeTheme { OriginalCart() } }
    }

    @Composable
    private fun OriginalCart() {
        var products by remember { mutableStateOf(initialProducts) }
        products.forEach { product ->
            totalSum += product.price
            productSize++
        }
        if (totalSum > 500) {
            Toast.makeText(LocalContext.current, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
        CartContents(products, totalSum, productSize > 0,
            onAdd = {
                val index = products.size
                products = products + Product(index, "Товар #${index + 1}", Random.nextInt(0, 100))
            },
            onRemove = { products = products.dropLast(1) })
    }
}
