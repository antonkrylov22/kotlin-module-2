package ru.module2.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private const val DAILY_GOAL = 1500
private const val GLASS_VOLUME = 250

@Composable
fun WaterTracker() {
    var waterCount by rememberSaveable { mutableIntStateOf(750) }
    var daysCount by rememberSaveable { mutableIntStateOf(0) }
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Трекер воды", style = MaterialTheme.typography.headlineMedium)
        Text("$waterCount мл", style = MaterialTheme.typography.displaySmall)
        Text("Цель на день — $DAILY_GOAL мл")
        LinearProgressIndicator(
            progress = { (waterCount.toFloat() / DAILY_GOAL).coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = { waterCount += GLASS_VOLUME }, modifier = Modifier.fillMaxWidth()) {
            Text("+$GLASS_VOLUME мл")
        }
        OutlinedButton(onClick = {
            daysCount = if (waterCount >= DAILY_GOAL) daysCount + 1 else 0
            waterCount = 0
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Завершить день")
        }
        Text("Дней подряд: $daysCount", textAlign = TextAlign.Center)
    }
}

@Preview(name = "8 · Трекер воды", widthDp = 360, showBackground = true)
@Composable
fun WaterTrackerPreview() { WaterTracker() }
