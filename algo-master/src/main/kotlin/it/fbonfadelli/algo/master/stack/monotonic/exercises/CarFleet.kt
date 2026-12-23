package it.fbonfadelli.algo.master.stack.monotonic.exercises

class CarFleet {

    companion object {
        private val carFleet = CarFleet()

        fun main() {
            println("CAR FLEET")

            val inputs = listOf(
                Input(intArrayOf(10, 8, 0, 5, 3), intArrayOf(2, 4, 1, 1, 3), 12),
                Input(intArrayOf(3), intArrayOf(3), 10),
                Input(intArrayOf(0, 2, 4), intArrayOf(4, 2, 1), 100),
                Input(intArrayOf(0, 4, 2), intArrayOf(2, 1, 3), 10),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index + 1}:")
            println("Input: " + "s='${input}'")
            val output = carFleet.execute(input.target, input.position, input.speed)
            println("Output: ${output}")
            println()
        }
    }

    fun execute(target: Int, position: IntArray, speed: IntArray): Int {
        val positionAndSpeed = Array(position.size) { PositionAndSpeed(0,0) }
        for (i in 0..<position.size) {
            positionAndSpeed[i] = PositionAndSpeed(position[i], speed[i])
        }
        positionAndSpeed.sortByDescending { it.position }

        val timeToArrive = Array(position.size) { 0.0 }
        for (i in 0..<positionAndSpeed.size) {
            val pas = positionAndSpeed[i]
            timeToArrive[i] = (target - pas.position).toDouble() / pas.speed.toDouble()
        }

        val stack = ArrayDeque<Double>()

        for (tta in timeToArrive) {
            if (stack.isEmpty() || stack.last() < tta) {
                stack.add(tta)
            }
        }

        return stack.size
    }

    class PositionAndSpeed(val position: Int, val speed: Int)

    private data class Input(val position: IntArray, val speed: IntArray, val target: Int)
}