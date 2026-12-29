package it.fbonfadelli.algo.master.stack.monotonic.exercises

import it.fbonfadelli.algo.master.linked.list.util.ListNode
import it.fbonfadelli.algo.master.utils.printable

class NextGreaterNodeInLinkedList {

    companion object {
        private val nextGreaterNodeInLinkedList = NextGreaterNodeInLinkedList()

        fun main() {
            println("NEXT GREATER NODE IN LINKED LIST")

            val inputs = listOf(
                Input(intArrayOf(2, 1, 5)),
                Input(intArrayOf(2, 7, 4, 3, 5)),
            )

            inputs.forEachIndexed { index, input -> execute(index, input) }
        }

        private fun execute(index: Int, input: Input) {
            println("CASE ${index + 1}:")
            println("Input: " + "s='${input}'")
            val output = nextGreaterNodeInLinkedList.execute(input.linkedList())
            println("Output: ${output.printable()}")
            println()
        }
    }

    fun execute(head: ListNode?): IntArray {
        val n = calculateLength(head)
        val answers = IntArray(n) { 0 }
        val stack = ArrayDeque<IndexedValue>()
        var node: ListNode = head!!
        for (i in 0..<n) {
            while (stack.isNotEmpty() && stack.last().value < node.`val`) {
                val indexedValue = stack.removeLast()
                answers[indexedValue.index] = node.`val`
            }
            stack.add(IndexedValue(i, node.`val`))
            if (node.next != null) {
                node = node.next!!
            }
        }
        return answers
    }

    private fun calculateLength(head: ListNode?): Int {
        var length = 0
        var node = head
        while (node != null) {
            length++
            node = node.next
        }
        return length
    }

    private class IndexedValue(val index: Int, val value: Int)

    private data class Input(private val array: IntArray) {
        fun linkedList(): ListNode {
            val head: ListNode? = ListNode(array.first())
            var node = head
            for (i in 1 until array.size) {
                node!!.next = ListNode(array[i])
                node = node.next
            }
            return head!!
        }
    }
}