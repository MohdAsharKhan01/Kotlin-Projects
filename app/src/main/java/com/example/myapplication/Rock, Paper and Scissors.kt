package com.example.myapplication

fun main () {
    var computerChoice = ""
    var playerChoice = ""
    println("Rock, Paper or Scissors? Enter Your Choice:")
    playerChoice = readln()

    val randomNumber = (1..3).random()

    when(randomNumber) {
        1 -> {
            computerChoice = "Rock"
        } 2 -> {
            computerChoice = "Paper"
        } 3 -> {
            computerChoice = "Scissors"
        }
    }
    println("Player Choice is $playerChoice")
    println("Computer Choice is $computerChoice")
    println("$playerChoice vs $computerChoice")
    val winner = when {
        playerChoice == computerChoice -> "Tie"
        playerChoice == "Rock" && computerChoice == "Scissors" -> "Player"
        playerChoice == "Paper" && computerChoice == "Rock" -> "Player"
        playerChoice == "Scissors" && computerChoice == "Paper" -> "Player"
        else -> "Computer"
    }

    if (winner == "Tie") {
        println("Its a Tie")
    } else {
        println("$winner won")
    }
}