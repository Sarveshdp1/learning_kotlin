package c05_functions

/*
- tail recursion is same as normal recursion, it mostly don't store the function calls on the stack memory so it never get stack overflow error
- in tail recursion the function call should be the last operation
- tailrec keyword is mandatory to tell the compiler to optimize it into a loop
 */

tailrec fun factorialTail(num: Int, x: Int = 1): Int {
    return if (num == 1) x
    else factorialTail(num-1, x*num)
}

// sum of array elements
tailrec fun sumOfArray(arr: Array<Int>, index: Int, x: Int = 0): Int {
    return if (index == 0) {
        x
    }
    else {
        sumOfArray(arr, index-1, x+arr[index-1])
    }
}

// fibonacci
tailrec fun fibonacciTail(num: Int, previous:Int = 0, current:Int = 1) : Int {
    return if (num == 1) current
    else fibonacciTail(num-1, current, previous+current)
}

fun main() {
    println(factorialTail(5))

    val a: Array<Int> = arrayOf(1, 2, 3)
    println(sumOfArray(a, a.size))

    println(fibonacciTail(6))
}