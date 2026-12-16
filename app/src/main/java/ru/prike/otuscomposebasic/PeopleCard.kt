package ru.prike.otuscomposebasic

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.prike.otuscomposebasic.ui.theme.OtusComposeBasicTheme

@Composable
fun PeopleCard(
    message: Message,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    PeopleCard(
        name = message.name,
        message = message.message,
        isActive = message.isActive,
        modifier = modifier,
        onClick = onClick
    )
}

@Composable
fun PeopleCard(
    name: String,
    message: String,
    isActive: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(16.dp)
    val color = if (isActive) Color(0xFF50D1E3) else Color(0xFFD3D3D3)
    Card(
        shape = shape,
        colors = CardDefaults.cardColors(
            containerColor = color
        ),
        elevation = CardDefaults.elevatedCardElevation(8.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.peoples),
                contentDescription = null,
                colorFilter = ColorFilter.tint(Color.White),
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF315CDE))
                    .padding(3.dp)
            )

            Spacer(Modifier.width(16.dp))

            Column {
                Text(
                    text = "Hello, $name!",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = message,
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun PeopleCardPreview() {
    OtusComposeBasicTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            PeopleCard(
                name = "Otus",
                message = "Welcome to Compose!",
                isActive = false
            )

            Spacer(Modifier.height(16.dp))


            PeopleCard(
                name = "Otus",
                message = "Welcome to Compose!",
                isActive = true
            )
        }
    }
}