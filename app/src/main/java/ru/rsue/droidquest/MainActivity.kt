package ru.rsue.droidquest

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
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

// Модель данных
data class Question(val text: String, val answer: Boolean)

@Composable
fun DroidQuestApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // Список вопросов
    val questions = listOf(
        Question("OC Android основана на ядре Linux", true),
        Question("Разметка LinearLayout позиционирует свои дочерние элементы в строки и столбцы", true),
        Question("Компонент Android-приложения Service предоставляет доступ к данным", false),
        Question("Ресурсы приложения содержатся в отдельном файле XML", true),
        Question("AndroidManifest.xml предоставляет системе основную информацию о программе", true)
    )

    // rememberSaveable сохраняет состояние при повороте экрана
    var currentIndex by rememberSaveable { mutableStateOf(0) }
    val currentQuestion = questions[currentIndex]

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Текст вопроса
        Text(
            text = currentQuestion.text,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(24.dp)
        )

        // Кнопки Да/Нет
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = {
                checkAnswer(currentQuestion.answer, true, context)
            }) {
                Text("Да")
            }

            Button(onClick = {
                checkAnswer(currentQuestion.answer, false, context)
            }) {
                Text("Нет")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Кнопка "Далее"
        Button(onClick = {
            currentIndex = (currentIndex + 1) % questions.size
        }) {
            Text("Далее")
        }
    }
}

// Функция проверки ответа
fun checkAnswer(correctAnswer: Boolean, userAnswer: Boolean, context: android.content.Context) {
    val message = if (userAnswer == correctAnswer) "Верно!" else "Не верно!"
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}