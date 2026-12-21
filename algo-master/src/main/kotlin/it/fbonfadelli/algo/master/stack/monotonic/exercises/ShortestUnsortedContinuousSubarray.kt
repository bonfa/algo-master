package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable
import kotlin.math.max
import kotlin.math.min

class ShortestUnsortedContinuousSubarray {

    companion object {
        private val shortestUnsortedContinuousSubarray = ShortestUnsortedContinuousSubarray()

        fun main() {
            println("SHORTEST UNSORTED CONTINUOUS SUBARRAY")

            val inputs = listOf(
                Input(intArrayOf(2,6,4,8,10,9,15)),
                Input(intArrayOf(1,2,3,4)),
                Input(intArrayOf(1)),
                Input(intArrayOf(4,3,2,1)),
                Input(intArrayOf(1,2,4,3)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index+1}:")
            println("Input: " + "s='${input.array.printable()}'")
            val output = shortestUnsortedContinuousSubarray.execute(input.array)
            println("Output: $output")
            println()
        }
    }

    fun execute(nums: IntArray): Int {
        val stack = ArrayDeque<Int>()
        var startIdx = Integer.MAX_VALUE
        for (i in 0..<nums.size) {
            while (stack.isNotEmpty() && nums[stack.last()] > nums[i]) {
                startIdx = min(startIdx, stack.removeLast())
            }
            stack.add(i)
        }


        var endIdx = Integer.MIN_VALUE
        stack.clear()
        for (i in (nums.size - 1).downTo(0)) {
            while (stack.isNotEmpty() && nums[stack.last()] < nums[i]) {
                endIdx = max(endIdx, stack.removeLast())
            }
            stack.add(i)
        }

        return if (startIdx == Integer.MAX_VALUE && endIdx == Integer.MIN_VALUE)
            0
        else
            endIdx - startIdx + 1
    }

    private data class Input(val array: IntArray)
}