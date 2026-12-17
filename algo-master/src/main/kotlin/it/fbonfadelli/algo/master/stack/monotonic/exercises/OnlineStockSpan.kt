package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable

class OnlineStockSpan {

    companion object {
        fun main() {
            println("ONLINE STOCK SPAN")

            val inputs = listOf(Input(intArrayOf(100, 80, 60, 70, 60, 75, 85)))

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${0}:")
            println("Input: " + "s='${input.stockPrices.printable()}'")
            val stockSpanner = StockSpanner()
            val output = input.stockPrices.map { stockSpanner.next(it) }
            println("Output: ${output.printable()}")
            println()
        }
    }

    class StockSpanner {
        private val prices = mutableListOf<Int>()
        var lastIndex = -1

        fun next(price: Int): Int {
            lastIndex++
            prices.add(price)

            return calculateSpan()
        }

        private fun calculateSpan(): Int {
            val price = prices[lastIndex]
            var span = 1

            var i = lastIndex - 1
            while(i >= 0) {
                if (prices[i] > price)
                    break

                i--
                span++
            }
            return span
        }
    }

    private data class Input(val stockPrices: IntArray)
}