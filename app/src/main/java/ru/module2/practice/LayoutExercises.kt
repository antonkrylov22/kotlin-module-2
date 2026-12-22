package ru.module2.practice

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CircleTopEnd() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Black), contentAlignment = Alignment.TopEnd) {
        Image(painterResource(R.drawable.circle), contentDescription = "Оранжевый круг")
    }
}

@Composable
fun CircleStretched() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Blue), contentAlignment = Alignment.Center) {
        Image(
            painterResource(R.drawable.circle), contentDescription = "Фиолетовый круг",
            modifier = Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF783293))
        )
    }
}

@Preview(name = "6 · Круг в контейнере", widthDp = 360, showBackground = true)
@Composable
fun VectorExamples() {
    Column(Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Круг в правом верхнем углу")
        CircleTopEnd()
        Text("Растяжение и перекрашивание")
        CircleStretched()
    }
}

private data class Contact(
    val name: String,
    val middleName: String,
    val surname: String,
    val phone: String,
    val address: String
)

private val exampleContacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95",
        "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", "—", "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78",
        "г. Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
private fun ContactDetails(contact: Contact, modifier: Modifier = Modifier, centered: Boolean = false) {
    val alignment = if (centered) TextAlign.Center else TextAlign.Start
    val content = listOf("Имя: ${contact.name}", "Отчество: ${contact.middleName}",
        "Фамилия: ${contact.surname}", "Мобильный телефон: ${contact.phone}", "Адрес: ${contact.address}")
    Column(modifier) {
        content.forEach { line ->
            Text(line, modifier = Modifier.fillMaxWidth(), textAlign = alignment,
                style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(name = "7 · Контакт в Column", widthDp = 360, showBackground = true)
@Composable
fun ContactColumn() {
    ContactDetails(exampleContacts.first(), Modifier.fillMaxWidth())
}

@Preview(name = "7 · Список в Column", widthDp = 360, showBackground = true)
@Composable
fun ContactList() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        exampleContacts.forEach { contact ->
            ContactDetails(contact, Modifier.fillMaxWidth().background(Color.LightGray).padding(6.dp), centered = true)
        }
    }
}

@Preview(name = "7 · Контакт в Row", widthDp = 360, showBackground = true)
@Composable
fun ContactRow() {
    Row(
        modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactDetails(exampleContacts.first(), Modifier.weight(1f), centered = true)
        Image(painterResource(R.drawable.contact_star), contentDescription = "Избранный контакт")
    }
}

@Composable
fun ContactExamples() {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Карточка контакта · Column")
        ContactColumn()
        Text("Список контактов · Column")
        ContactList()
        Text("Контакт с изображением · Row")
        ContactRow()
    }
}
