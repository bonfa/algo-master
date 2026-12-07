package it.fbonfadelli.algo.master.two.pointers.ui

import it.fbonfadelli.algo.master.Common
import it.fbonfadelli.algo.master.two.pointers.exercises.*

object TwoPointersMenuPrinter {

    fun execute() {
        println("TWO POINTERS OPTIONS:")
        println("[1] - Merge Sorted Arrays")
        println("[2] - Two Sum II - Input Array Is Sorted")
        println("[3] - Container With Most Water")
        println("[4] - 3Sum")
        println("[5] - Trapping Rain Water")
        println("[6] - Sort Colors")
        println()
        println(Common.Messages.EXIT)
        println(Common.Messages.BACK)
        println(Common.Messages.ASK_FOR_COMMAND)

        val input = readlnOrNull()?.trim()?.uppercase()

        when (input) {
            "1" -> MergeSortedArrays.main()
            "2" -> TwoSumII.main()
            "3" -> ContainerWithMostWater.main()
            "4" -> ThreeSum.main()
            "5" -> TrappingRainWater.main()
            "6" -> SortColors.main()
            Common.Commands.EXIT -> Common.Actions.sayGoodByeAndExit()
            Common.Commands.BACK -> Common.Actions.goBackToMainMenu()
            else -> Common.Actions.exitWithError()
        }
    }
}