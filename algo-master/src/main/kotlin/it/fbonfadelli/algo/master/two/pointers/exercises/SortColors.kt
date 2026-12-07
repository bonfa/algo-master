package it.fbonfadelli.algo.master.two.pointers.exercises

import it.fbonfadelli.algo.master.utils.printable

class SortColors {

    companion object {
        private val sortColors = SortColors()

        fun main() {
            println("SORT COLORS")

            val inputs = listOf(
                Input(intArrayOf(2,0,2,1,1,0)),
                Input(intArrayOf(2,0,1)),
                Input(intArrayOf(2)),
                Input(intArrayOf(1)),
                Input(intArrayOf(0)),
                Input(intArrayOf(0,0,0)),
                Input(intArrayOf(1,1,1)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index+1}:")
            println("Input: $input")
            sortColors.execute(input.nums)
            println("Output: ${input.nums.printable()}")
            println()
        }
    }

    fun execute(numbers: IntArray) {
        sortColors(numbers)
    }

    private val red = 0
    private val white = 1
    private val blue = 2

    fun sortColors(nums: IntArray) {
        var whiteCount = 0
        var redCount = 0
        var blueCount = 0

        //create 3 counters
        for (num in nums) {
            when (num) {
                red -> redCount++
                white -> whiteCount++
                else -> blueCount++
            }
        }

        //substitute the values in the array
        for (i in 0..redCount - 1) {
            nums[i] = red
        }
        for (i in redCount..redCount + whiteCount - 1) {
            nums[i] = white
        }
        for (i in redCount+whiteCount..redCount + whiteCount + blueCount - 1) {
            nums[i] = blue
        }
    }

    private data class Input(val nums: IntArray)
}