package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable

class SumOfSubarrayRange {

    companion object {
        private val sumOfSubarrayRange = SumOfSubarrayRange()

        fun main() {
            println("SUM OF SUBARRAY RANGE")

            val inputs = listOf(
                Input(intArrayOf(1,2,3)),
                Input(intArrayOf(1,3,3)),
                Input(intArrayOf(4,-2,-3,4,1)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index+1}:")
            println("Input: " + "s='${input.array.printable()}'")
            val output = sumOfSubarrayRange.execute(input.array)
            println("Output: $output")
            println()
        }
    }

    fun execute(nums: IntArray): Long {
        val mins = calculateMins(nums)
        val maxs = calculateMaxs(nums)

        var sumOfSubarrayRanges = 0L
        for (i in 0..<nums.size) {
            sumOfSubarrayRanges = sumOfSubarrayRanges + maxs[i] - mins[i]
        }
        return sumOfSubarrayRanges
    }

    private fun calculateMins(arr: IntArray): Array<Long> {
        val dp = Array(arr.size) { 0L }

        val stack = ArrayDeque<Int>()
        for (i in 0..<arr.size) {
            while(stack.isNotEmpty() && arr[stack.last()] >= arr[i]) {
                stack.removeLast()
            }

            if (stack.isEmpty()) {
                dp[i] = arr[i].toLong() * (i + 1).toLong()
            } else {
                val j = stack.last()
                dp[i] = dp[j] + arr[i].toLong() * (i - j).toLong()
            }

            stack.add(i)
        }

        return dp
    }

    private fun calculateMaxs(arr: IntArray): Array<Long> {
        val dp = Array(arr.size) { 0L }

        val stack = ArrayDeque<Int>()
        for (i in 0..<arr.size) {
            while(stack.isNotEmpty() && arr[stack.last()] <= arr[i]) {
                stack.removeLast()
            }

            if (stack.isEmpty()) {
                dp[i] = arr[i].toLong() * (i + 1).toLong()
            } else {
                val j = stack.last()
                dp[i] = dp[j] + arr[i].toLong() * (i - j).toLong()
            }

            stack.add(i)
        }

        return dp
    }

    private data class Input(val array: IntArray)
}