package ru.module2.practice

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(LIFECYCLE_TAG, "onCreate")
        val selectedPage = intent.getStringExtra("page") ?: BuildConfig.GREETING_SCREEN
        val initialPage = PracticePage.entries.firstOrNull { it.name == selectedPage }
        setContent { PracticeTheme { PracticeApp(initialPage) } }
    }

    override fun onStart() {
        super.onStart()
        Log.d(LIFECYCLE_TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(LIFECYCLE_TAG, "onResume")
    }

    override fun onPause() {
        Log.d(LIFECYCLE_TAG, "onPause")
        super.onPause()
    }

    override fun onStop() {
        Log.d(LIFECYCLE_TAG, "onStop")
        super.onStop()
    }

    override fun onDestroy() {
        Log.d(LIFECYCLE_TAG, "onDestroy")
        super.onDestroy()
    }

    private companion object {
        const val LIFECYCLE_TAG = "Module2Lifecycle"
    }
}

private enum class PracticePage(val label: String) {
    HELLO_NAME("1 · Приветствие с именем"),
    HELLO_NULL("1 · Приветствие без имени"),
    TEXT("3 · Стили текста"),
    BUTTON("4 · Стиль кнопки"),
    PROFILE("5 · Инициалы"),
    VECTORS("6 · Векторная графика"),
    CONTACTS("7 · Карточки контактов"),
    WATER("8 · Трекер воды"),
    CART("10 · Корзина")
}

@Composable
private fun PracticeApp(initialPage: PracticePage?) {
    var page by rememberSaveable { mutableStateOf(initialPage) }
    BackHandler(enabled = page != null) { page = null }
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        if (page == null) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text("Практикум Kotlin", style = MaterialTheme.typography.headlineMedium)
                Text("Модуль 2 · Jetpack Compose", modifier = Modifier.padding(bottom = 12.dp))
                PracticePage.entries.forEach { example ->
                    OutlinedButton(onClick = { page = example }, modifier = Modifier.fillMaxWidth()) {
                        Text(example.label)
                    }
                }
            }
        } else {
            TextButton(onClick = { page = null }) { Text("К заданиям") }
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(vertical = 8.dp)) {
                when (page) {
                    PracticePage.HELLO_NAME -> Hello("Антон")
                    PracticePage.HELLO_NULL -> Hello(null)
                    PracticePage.TEXT -> TextStyles()
                    PracticePage.BUTTON -> PracticeButton()
                    PracticePage.PROFILE -> Profile()
                    PracticePage.VECTORS -> VectorExamples()
                    PracticePage.CONTACTS -> ContactExamples()
                    PracticePage.WATER -> WaterTracker()
                    PracticePage.CART -> ShoppingCartScreen()
                    null -> Unit
                }
            }
        }
    }
}

@Composable
fun PracticeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF2457A6),
            onPrimary = Color.White,
            background = Color(0xFFF7F9FD),
            surface = Color(0xFFF7F9FD),
            onSurface = Color(0xFF18243A)
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), content = content)
    }
}
