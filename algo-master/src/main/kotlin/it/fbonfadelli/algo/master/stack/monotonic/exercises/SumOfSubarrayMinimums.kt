package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable

class SumOfSubarrayMinimums {

    companion object {
        private val sumOfSubarrayMinimums = SumOfSubarrayMinimums()

        fun main() {
            println("SUM OF SUBARRAY MINIMUMS")

            val inputs = listOf(
                Input(intArrayOf(3,1,2,4)),
                Input(intArrayOf(50)),
                Input(intArrayOf(11,81,94,43,3)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index+1}:")
            println("Input: " + "s='${input.array.printable()}'")
            val output = sumOfSubarrayMinimums.execute(input.array)
            println("Output: $output")
            println()
        }
    }

    private val mod = 1_000_000_007

    fun execute(arr: IntArray): Int {
        val res = Array(arr.size) { 0L }

        val stack = ArrayDeque<Int>()
        for (i in 0..<arr.size) {
            while (stack.isNotEmpty() && arr[stack.last()] >= arr[i]) {
                stack.removeLast()
            }

            if (stack.isEmpty()) {
                res[i] = arr[i].toLong() * (i + 1).toLong()
            } else {
                val j = stack.last()
                res[i] = res[j] + arr[i].toLong() * (i - j).toLong()
            }

            stack.add(i)
        }

        return (res.sum() % mod).toInt()
    }

    private data class Input(val array: IntArray)
}