package ru.rsue.droidquest

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import ru.rsue.droidquest.ui.theme.DroidQuestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DroidQuestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DroidQuestApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DroidQuestApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "OC Android основана на ядре Linux",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(24.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = {
                Toast.makeText(context, "Верно!", Toast.LENGTH_SHORT).show()
            }) {
                Text("Да")
            }

            Button(onClick = {
                Toast.makeText(context, "Не верно!", Toast.LENGTH_SHORT).show()
            }) {
                Text("Нет")
            }
        }
    }
}