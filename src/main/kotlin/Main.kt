package org.iamfiro

import kotlin.random.Random

enum class Result {
    DRAW, WIN, LOSE
}

enum class Choice {
    ROCK,
    PAPER,
    SCISSOR
}

fun compare(input: Choice): Result {
    val systemSelect: Choice = intToChoiceEnum(Random.nextInt(1, 4))

    if(input == systemSelect) return Result.DRAW

    return when (input) {
        Choice.PAPER if systemSelect == Choice.ROCK -> Result.WIN
        Choice.SCISSOR if systemSelect == Choice.PAPER -> Result.WIN
        Choice.ROCK if systemSelect == Choice.SCISSOR -> Result.WIN
        else -> Result.LOSE
    }
}

fun intToChoiceEnum(input: Number): Choice {
    return when(input) {
        1 -> Choice.ROCK
        2 -> Choice.SCISSOR
        3 -> Choice.PAPER
        else -> throw IllegalArgumentException("Invalid choice number: $input")
    }
}

fun main() {
    println("[Rock-Scissor-Paper]")

    while(true) {
        print("Enter the number (rock: 1, scissor: 2, paper: 3, exit: 0): ")

        val input = readln().toInt()

        if(input == 0) return

        println(compare(intToChoiceEnum(input)))
    }
}