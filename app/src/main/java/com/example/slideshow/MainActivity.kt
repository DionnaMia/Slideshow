package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import com.example.slideshow.ui.theme.SlideshowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SlideshowTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SlideshowApp()
                }
            }
        }
    }
}

@Composable
fun SlideshowApp() {
    val images = listOf(
        R.drawable.image1,
        R.drawable.image2,
        R.drawable.image3,
        R.drawable.image4,
        R.drawable.image5
    )

    val captions = listOf(
        R.string.caption1,
        R.string.caption2,
        R.string.caption3,
        R.string.caption4,
        R.string.caption5
    )

    var index by remember { mutableStateOf(0) }
    var textInput by remember { mutableStateOf(TextFieldValue("")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(images[index]),
            contentDescription = stringResource(captions[index]),
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .aspectRatio(3f / 4f)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )

        Text(
            text = stringResource(captions[index]),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = {
                index = if (index == 0) images.lastIndex else index - 1
            }) {
                Text("Back")
            }

            Button(onClick = {
                index = if (index == images.lastIndex) 0 else index + 1
            }) {
                Text("Next")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = textInput,
                onValueChange = { textInput = it },
                label = { Text("Image Number") },
                modifier = Modifier.width(145.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Button(onClick = {
                val num = textInput.text.toIntOrNull()
                if (num != null && num in 1..images.size) {
                    index = num - 1
                }
            }) {
                Text("Go")
            }
        }
    }
}