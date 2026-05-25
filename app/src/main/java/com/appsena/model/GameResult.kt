package com.appsena.model

sealed class GameResult {
    data object Win : GameResult()
    data object Lose : GameResult()
    data object Draw : GameResult()
}
