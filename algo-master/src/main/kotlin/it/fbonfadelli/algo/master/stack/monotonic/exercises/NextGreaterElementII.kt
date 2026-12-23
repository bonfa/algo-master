package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable

class NextGreaterElementII {

    companion object {
        private val nextGreaterElementII = NextGreaterElementII()

        fun main() {
            println("NEXT GREATER ELEMENT II")

            val inputs = listOf(
                Input(intArrayOf(1, 2, 1)),
                Input(intArrayOf(1, 2, 3, 4, 3)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index + 1}:")
            println("Input: " + "s='${input}'")
            val output = nextGreaterElementII.execute(input.nums)
            println("Output: ${output.printable()}")
            println()
        }
    }

    fun execute(nums: IntArray): IntArray {
        val doubled = IntArray(nums.size * 2)
        for (i in 0..<nums.size) {
            doubled[i] = nums[i]
            doubled[nums.size + i] = nums[i]
        }

        val result = IntArray(nums.size) { -1 }
        val stack = ArrayDeque<Int>()
        for (i in 0..<doubled.size) {
            while(stack.isNotEmpty() && doubled[stack.last()] < doubled[i]) {
                val prevIdx = stack.removeLast()
                result[prevIdx] = doubled[i]
            }

            if (i < nums.size)
                stack.add(i)
        }

        return result
    }

    private data class Input(val nums: IntArray)
}