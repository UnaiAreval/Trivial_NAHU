package com.example.trivialapp_base.model

import androidx.compose.ui.graphics.Color
import com.example.trivialapp_base.ui.theme.OrkGreen

data class Difficult (
    var difficulty: String,
    var color: Color,
    var timePerQuestion: Float,
    var questionsAmount: Int,
    var questions: MutableList<Question>
)

object DifficultyProvider {
    fun easy(): Difficult{
        return Difficult(
            "Facil",
            Color.Green,
            100f,
            5,
            QuestionProvider.easyQuestions()
        )
    }

    fun midl(): Difficult{
        return Difficult(
            "Mitja",
            Color.Yellow,
            75f,
            10,
            QuestionProvider.midlQuestions()
        )
    }

    fun hard(): Difficult{
        return Difficult(
            "Dificil \uD83D\uDC80",
            Color.Black,
            50f,
            15,
            QuestionProvider.hardQuestions()
        )
    }
    fun warHammer(): Difficult{
        return Difficult(
            difficulty = "Wagh!!!!!",
            OrkGreen,
            40f,
            20,
            questions = mutableListOf<Question>(
                Question("¿De que color es un orco invisible?", "Chicoz", listOf("Verde", "Transparente", "Morado", "Azul"), "Morado"),
                Question("¿Que es el Emperador de la humanidad?", "Imperio", listOf("Un hombre", "Dios", "El mesias", "Un pato"), "Un hombre"),
                Question("Sangre para el dios de la sangre, craneos para el ... de craneos", "Caos", listOf("Trono", "Taburete", "Taza", "Butaca"), "Trono"),
                Question("¿Que haze el Rey Silente?", "Necrones", listOf("Baila", "Buzea", "Vasijas", "Silencio"), "Silencio"),
                Question("¿Qual es un buen motivo para iniciar una guerra?", "Chicoz", listOf("Un sombrero", "Una ofensa", "Una enemistad", "Venganza"), "Un sombrero"),
                Question("¿Quien vencera a Slanesh?", "Caos", listOf("El honk honk", "El Star child", "Los necrones", "Roberto Gillermo"), "El honk honk"),
                Question("¿Quien esta destinado a ser el Rey Oscuro?", "Caos", listOf("Abadon el saqueador", "Konrad Curse", "El Emperador", "Horus"), "El Emperador"),
                Question("Las enfermedades del padre Nurgle son...", "Caos", listOf("Un obsequio", "Un castigo", "Dolorosas", "Crueles"), "Un obsequio"),
                Question("Los tiranidos vienen para...", "Alienigenas", listOf("Gobernar la galxia", "Ñam ñam ñam", "Torturar", "Vencer al caos"), "Ñam ñam ñam"),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), ""),
                Question("", "", listOf("", "", "", ""), "")
            )
        )
    }
}