package com.appsena.data

import com.appsena.model.GameChoice
import com.appsena.model.GameResult
import kotlin.random.Random

object GameEngine {

    private val choices = GameChoice.entries

    fun randomChoice(): GameChoice = choices[Random.nextInt(choices.size)]

    fun evaluate(player: GameChoice, cpu: GameChoice): GameResult {
        return when {
            player == cpu -> GameResult.Draw
            player == GameChoice.PIEDRA && cpu == GameChoice.TIJERA -> GameResult.Win
            player == GameChoice.PAPEL && cpu == GameChoice.PIEDRA -> GameResult.Win
            player == GameChoice.TIJERA && cpu == GameChoice.PAPEL -> GameResult.Win
            else -> GameResult.Lose
        }
    }

    fun resultMessage(result: GameResult): String = when (result) {
        GameResult.Win -> "Ganaste!"
        GameResult.Lose -> "Perdiste!"
        GameResult.Draw -> "Empate!"
    }
}
