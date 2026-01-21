package ru.prike.otuscomposebasic

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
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
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFEF0505))
            .padding(50.dp)
            .clip(CircleShape)
            .border(5.dp, Color(0xFF000000), CircleShape)
            .background(
                color = Color(0xFF0D05EF),
                shape = CircleShape
            )
            .padding(top = 50.dp, start = 20.dp)
            .background(Color(0xFFE7EF05))
            .padding(50.dp)
            .background(Color(0xFF05EF40)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hello world")
        Button(
            onClick = {
                Toast.makeText(context, "Click by button", Toast.LENGTH_SHORT).show()
            }
        ) {
            Row {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = Color.Red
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
        ScreenView()
    }
}