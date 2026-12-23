package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable

class OnlineStockSpan {

    companion object {
        fun main() {
            println("ONLINE STOCK SPAN")

            val inputs = listOf(
                Input(intArrayOf(100, 80, 60, 70, 60, 75, 85)),
                Input(intArrayOf(51, 35, 75, 20, 71, 38, 17, 38, 21, 47)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index + 1}:")
            println("Input: " + "s='${input.stockPrices.printable()}'")
            val stockSpanner = StockSpanner()
            val output = input.stockPrices.map { stockSpanner.next(it) }
            println("Output: ${output.printable()}")
            println()
        }
    }

    class StockSpanner {
        private val stack = ArrayDeque<DailyPrice>()
        private var dayNumber = 0

        fun next(price: Int): Int {
            while (stack.isNotEmpty() && stack.last().price <= price) {
                stack.removeLast()
            }

            val span = if (stack.isEmpty()) dayNumber + 1 else dayNumber - stack.last().dayNumber
            stack.add(DailyPrice(dayNumber, price))

            dayNumber++
            return span
        }

        data class DailyPrice(val dayNumber: Int, val price: Int)
    }

    private data class Input(val stockPrices: IntArray)
}