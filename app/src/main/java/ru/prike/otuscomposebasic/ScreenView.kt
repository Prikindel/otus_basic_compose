package ru.prike.otuscomposebasic

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.prike.otuscomposebasic.ui.theme.OtusComposeBasicTheme

@Composable
fun ScreenView(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val shape = RoundedCornerShape(50.dp)
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0x9CEF0505))
            .padding(50.dp)
            .clip(shape)
            .border(
                width = 5.dp,
                color = Color(0xFFEFE305),
                shape = shape
            )
            .background(
                color = Color(0xFF056EEF),
                shape = shape
            )
            .clickable(onClick = {})
            .padding(top = 50.dp, start = 20.dp)
            .background(
                color = Color(0xFF57EF05),
                shape = CircleShape
            )
            .padding(50.dp)
            .background(color = Color(0xFF05EFCC)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hello World")
        Button(
            onClick = {
                Toast.makeText(context, "Hello World", Toast.LENGTH_SHORT).show()
            }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text("Click me")
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun ScreenViewPreview() {
    OtusComposeBasicTheme {
        Box(modifier = Modifier.background(Color.White).padding(16.dp)) {
            ScreenView()
        }
    }
}