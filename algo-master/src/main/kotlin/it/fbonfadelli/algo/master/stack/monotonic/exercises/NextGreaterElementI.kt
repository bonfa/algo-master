package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.utils.printable

class NextGreaterElementI {

    companion object {
        private val nextGreaterElementI = NextGreaterElementI()

        fun main() {
            println("NEXT GREATER ELEMENT I")

            val inputs = listOf(
                Input(intArrayOf(4,1,2), intArrayOf(1,3,4,2)),
                Input(intArrayOf(2,4), intArrayOf(1,2,3,4)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index+1}:")
            println("Input: " + "s='${input}'")
            val output = nextGreaterElementI.execute(input.nums1, input.nums2)
            println("Output: ${output.printable()}")
            println()
        }
    }

    fun execute(nums1: IntArray, nums2: IntArray): IntArray {
        val stack = ArrayDeque<Int>()
        val map = mutableMapOf<Int, Int>()
        for (i in 0..<nums2.size) {
            while(stack.isNotEmpty() && nums2[stack.last()] < nums2[i]) {
                map[nums2[stack.removeLast()]] = nums2[i]
            }
            stack.add(i)
        }

        val result = IntArray(nums1.size)
        for (j in 0..<nums1.size) {
            result[j] = map[nums1[j]] ?: -1
        }

        return result
    }

    private data class Input(val nums1: IntArray, val nums2: IntArray)
}