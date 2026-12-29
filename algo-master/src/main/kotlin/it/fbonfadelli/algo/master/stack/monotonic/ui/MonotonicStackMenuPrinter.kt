package it.fbonfadelli.algo.master.stack.monotonic.ui

import it.fbonfadelli.algo.master.Common
import it.fbonfadelli.algo.master.stack.monotonic.exercises.CarFleet
import it.fbonfadelli.algo.master.stack.monotonic.exercises.DailyTemperatures
import it.fbonfadelli.algo.master.stack.monotonic.exercises.FinalPricesWithASpecialDiscountInAShop
import it.fbonfadelli.algo.master.stack.monotonic.exercises.NextGreaterElementI
import it.fbonfadelli.algo.master.stack.monotonic.exercises.NextGreaterElementII
import it.fbonfadelli.algo.master.stack.monotonic.exercises.NextGreaterNodeInLinkedList
import it.fbonfadelli.algo.master.stack.monotonic.exercises.OnlineStockSpan
import it.fbonfadelli.algo.master.stack.monotonic.exercises.RemoveKDigits
import it.fbonfadelli.algo.master.stack.monotonic.exercises.ShortestUnsortedContinuousSubarray
import it.fbonfadelli.algo.master.stack.monotonic.exercises.SumOfSubarrayMinimums
import it.fbonfadelli.algo.master.stack.monotonic.exercises.SumOfSubarrayRange

object MonotonicStackMenuPrinter {

    fun execute() {
        println("MONOTONIC STACK OPTIONS:")
        println("1. Next Greater Element I")
        println("2. Daily Temperatures")
        println("3. Online Stock Span")
//        println("4. 132 Pattern")
//        println("5. Number of Visible People in a Queue")
//        println("6. Largest Rectangle in Histogram")
        println("7. Final Prices With a Special Discount in a Shop")
        println("8. Shortest Unsorted Continuous Subarray")
        println("9. Car Fleet")
        println("10. Next Greater Element II")
        println("11. Remove k digits")
        println("12. Next Greater Node In Linked List")
        println("13. Sum of Subarray Minimums")
        println("14. Sum of Subarray Ranges")
        println()
        println(Common.Messages.EXIT)
        println(Common.Messages.BACK)
        println(Common.Messages.ASK_FOR_COMMAND)

        val input = readlnOrNull()?.trim()?.uppercase()

        when (input) {
            "1" -> NextGreaterElementI.main()
            "2" -> DailyTemperatures.main()
            "3" -> OnlineStockSpan.main()
            "7" -> FinalPricesWithASpecialDiscountInAShop.main()
            "8" -> ShortestUnsortedContinuousSubarray.main()
            "9" -> CarFleet.main()
            "10" -> NextGreaterElementII.main()
            "11" -> RemoveKDigits.main()
            "12" -> NextGreaterNodeInLinkedList.main()
            "13" -> SumOfSubarrayMinimums.main()
            "14" -> SumOfSubarrayRange.main()

            Common.Commands.EXIT -> Common.Actions.sayGoodByeAndExit()
            Common.Commands.BACK -> Common.Actions.goBackToMainMenu()
            else -> Common.Actions.exitWithError()
        }
    }
}





