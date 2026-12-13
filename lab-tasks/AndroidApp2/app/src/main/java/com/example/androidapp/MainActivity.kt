package com.example.androidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidapp.R // very important

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudentInfoScreen()
        }
    }
}

@Composable
fun StudentInfoScreen() {
    // Access strings from strings.xml
    val name = stringResource(id = R.string.std_name)
    val phone = stringResource(id = R.string.std_phone)
    val address = stringResource(id = R.string.std_add)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // First row: phone and name
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = phone,
                fontSize = 22.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(Color(0xFF8BC34A))
                    .padding(10.dp)
            )
            Text(
                text = name,
                fontSize = 22.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(Color(0xFF8BC34A))
                    .padding(10.dp)
            )
        }

        // Second section: A, B, C and D, E, F columns
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("A", fontSize = 28.sp)
                Text("B", fontSize = 28.sp)
                Text("C", fontSize = 28.sp)
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(Color(0xFFFFEB3B))
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("D", fontSize = 28.sp)
                Text("E", fontSize = 28.sp)
                Text("F", fontSize = 28.sp)
            }
        }

        // Address at the bottom
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = address,
            fontSize = 22.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .background(Color(0xFFFFC107))
                .padding(10.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentInfoScreenPreview() {
    StudentInfoScreen()
}
