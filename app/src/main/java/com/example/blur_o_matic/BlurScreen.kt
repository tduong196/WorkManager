package com.example.blur_o_matic


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@Composable
fun BlurScreen(viewModel: BlurViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Blur-O-Matic", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        Image(
            painterResource(R.drawable.cupcake),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(300.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.height(24.dp))

        Text("Select Blur Amount")

        listOf(
            1 to "A little blurred",
            2 to "More blurred",
            3 to "The most blurred"
        ).forEach { (level, label) ->
            Row(
                Modifier.fillMaxWidth().selectable(
                    selected = uiState.blurLevel == level,
                    onClick = { viewModel.setBlurLevel(level) }
                ).padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = uiState.blurLevel == level,
                    onClick = { viewModel.setBlurLevel(level) }
                )
                Text(label, Modifier.padding(start = 8.dp))
            }
        }

        Spacer(Modifier.height(16.dp))

        if (uiState.isWorking) {
            CircularProgressIndicator()
            Button(onClick = { viewModel.cancelWork() }) {
                Text("Cancel")
            }
        } else {
            Button(
                onClick = { viewModel.startBlur() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Start")
            }
        }
    }
}