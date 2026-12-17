package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable

class FinalPricesWithASpecialDiscountInAShop {

    companion object {
        private val exercise = FinalPricesWithASpecialDiscountInAShop()

        fun main() {
            println("FINAL PRICES WITH A SPECIAL DISCOUNT IN A SHOP")

            val inputs = listOf(
                Input(intArrayOf(8,4,6,2,3)),
                Input(intArrayOf(1,2,3,4,5)),
                Input(intArrayOf(10,1,1,6)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index+1}:")
            println("Input: " + "s='${input}'")
            val output = exercise.execute(input.nums)
            println("Output: ${output.printable()}")
            println()
        }
    }

    fun execute(prices: IntArray): IntArray {
        val result = prices.copyOf()

        val stack = ArrayDeque<Int>()
        for (i in 0..prices.size-1) {
            while(stack.isNotEmpty() && prices[stack.last()] >= prices[i]) {
                val idx = stack.removeLast()
                result[idx] -= prices[i]
            }

            stack.add(i)
        }

        return result
    }

    private data class Input(val nums: IntArray)
}