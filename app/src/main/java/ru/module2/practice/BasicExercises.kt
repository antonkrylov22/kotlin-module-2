package ru.module2.practice

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Hello(name: String?) {
    val greeting = if (name == null) {
        stringResource(R.string.hello_missing)
    } else {
        stringResource(R.string.hello_name, name)
    }
    Text(greeting, style = MaterialTheme.typography.headlineMedium)
}

@Preview(name = "portrait", device = "spec:width=360dp,height=640dp,orientation=portrait", showSystemUi = true)
@Preview(name = "landscape", device = "spec:width=640dp,height=360dp,orientation=landscape", showSystemUi = true)
@Preview(name = "round", device = "spec:width=200dp,height=200dp,isRound=true", showSystemUi = true,
    showBackground = true, backgroundColor = 0xFFFFFF00)
@Composable
fun HelloPreview() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Hello("Антон") }
}

@Composable
fun TextStyles() {
    val text = stringResource(R.string.compose_definition)
    val topInset = with(LocalDensity.current) { 48.sp.toDp() }
    Column {
        Text(text, color = Color(0xFF167638), fontSize = 16.sp, fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Text(text, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.fillMaxWidth())
        Text(text, color = Color.Black, fontSize = 24.sp, lineHeight = 30.sp,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier.padding(top = topInset).fillMaxWidth().background(Color(0xFF8FDE92)))
    }
}

@Composable
fun PracticeButton() {
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.Black)
    ) {
        Text("Нажми на меня")
    }
}

@Composable
fun Profile() {
    Box(Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray).padding(vertical = 16.dp),
        contentAlignment = Alignment.Center) {
        Box(Modifier.fillMaxHeight().aspectRatio(1f).clip(CircleShape).background(Color(0xFFFF5722)),
            contentAlignment = Alignment.Center) {
            Text("АК", color = Color.Black)
        }
    }
}

@Preview(name = "3 · Стили текста", widthDp = 360, showBackground = true)
@Composable
fun TextStylesPreview() { TextStyles() }

@Preview(name = "4 · Кнопка", widthDp = 360, showBackground = true)
@Composable
fun PracticeButtonPreview() { PracticeButton() }

@Preview(name = "5 · Инициалы", widthDp = 360, showBackground = true)
@Composable
fun ProfilePreview() { Profile() }
