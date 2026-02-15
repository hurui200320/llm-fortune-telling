package info.skyblond.llm.fortune.iching

import kotlin.random.Random

fun interface IChingRandom {
    /**
     * Simulate a throw of three coins.
     *
     * If a coin is yang side, then its value is 3.
     * If a coin is yin side, then its value is 2.
     *
     * Each time we throw three coins, we take the sum of the values.
     * The return value must in range of `[6,9]`.
     * */
    fun nextThrow(): Int
}

/**
 * Use the [Random] for I Ching.
 * + True means the yang side.
 * + False means the yin side.
 * */
fun Random.iching() = IChingRandom {
    listOf(nextBoolean(), nextBoolean(), nextBoolean()).sumOf { if (it) 3 else 2 }
}