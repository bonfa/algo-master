package it.fbonfadelli.algo.master.stack.monotonic.exercises

class RemoveKDigits {

    companion object {
        private val removeKDigits = RemoveKDigits()

        fun main() {
            println("REMOVE K DIGITS")

            val inputs = listOf(
                Input("1432219", 3),
                Input("10200", 1),
                Input("10", 2),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index + 1}:")
            println("Input: " + "s='${input}'")
            val output = removeKDigits.execute(input.num, input.k)
            println("Output: $output")
            println()
        }
    }

    fun execute(num: String, k: Int): String {
        var kLeft = k
        val stack = ArrayDeque<Int>()
        for (i in 0..<num.length) {
            val digit = num[i] - '0'
            while (stack.isNotEmpty() && kLeft > 0 && stack.last() > digit) {
                stack.removeLast()
                kLeft--
            }

            stack.add(digit)
        }

        while (kLeft > 0) {
            stack.removeLast()
            kLeft--
        }

        while(stack.isNotEmpty() && stack.first() == 0) {
            stack.removeFirst()
        }


        return if (stack.isEmpty()) "0" else stack.joinToString("")
    }

    private data class Input(val num: String, val k: Int)
}