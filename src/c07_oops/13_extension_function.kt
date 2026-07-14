package c07_oops

import java.lang.Math

// extension function are used to add new function to an already existing class without modifying the class or inheritance
// this makes code readable , reusable and clean
// the extension function is a function that defined outside the class but can be call with the class object as it were the part of the class
// we can use this function on both user-defined and library classes (like String, Int, etc)

// extension function for user-defined class
class Circle(val radius:Double) {
    fun area():Double {
        return Math.PI * (radius * radius)
    }
}

fun Circle.perimeter() : Double {
    return 2 * Math.PI * radius
}

// extension function for library class
// kotlin not only allows the user-defined class to be extended using extension function but also the library classes can be extended as the user-defined one
fun Int.sumOf2Nums(num:Int): Double {
    return this.toDouble() + num.toDouble()
}

fun Int.checkNegativeOrPositive() : String {
    return if (this < 0) "$this is Negative Number" else "$this is Positive Number"
    // use - before this (-this) to make the number always positive weather it negative or positive
}

// extensions are resolved statically
// extension function is resolved statically meaning the execution depends totally on the type of the expression on which is invoked
// rather on the type resolved on the final execution on the runtime
open class A
class B : A()

fun A.printIt() = println("called A")
fun B.printIt() = println("called B")

// extension function can be defined with the class type that is nullable
fun String?.printName() {
    when (this) {
        null -> println("Null")
        else -> println("Name: $this")
    }
}

// extension functions for companion objects
class Marks {
    companion object
}

fun Marks.Companion.subsMarks(java:Double = 0.0, kotlin:Double = 0.0, python: Double = 0.0, communication:Double = 0.0) : Double {
    return (java+kotlin+python+communication) / 4
}

val obtainPercentage = Marks.subsMarks(
    85.6,
    95.8,
    75.4,
    88.5
)

// extension properties
// the extension properties don't have a backing field (it cannot store values)
// extension property must have accessors or be abstract
// as we know abstract cannot happen on top-level so the extension properties can only ab abstract inside abstract class
var Marks.Companion.percentage: Double
    get() = obtainPercentage
    set(value) = TODO("Will implement Later! Your input is $value")

/*
    TODO() is a kotlin function whose declaration is roughly - fun TODO(): Nothing
    TODO() is used when there is no implementation so when we execute the program which contains TODO()
    will gives a error - kotlin.NotImplementedError: An operation is not implemented.
    if we provided a parameter to it like TODO("Will implement later")
    this will give error - NotImplementedError: Will implement later
*/

// without TODO()
val Marks.Companion.x: Double
    get() = 1.0

var Marks.Companion.y: Double
    get() = 1.0
    set(value) = println("No implementation here!\n Your input is $value")

fun main() {

    // extension function for user-defined class
    val circle = Circle(2.5)
    println("Area of Circle : ${circle.area()}")
    println("Perimeter of Circle : ${circle.perimeter()}")
    println()

    // extension function for library class
    println(5.sumOf2Nums(3))
    println()

    println(5.checkNegativeOrPositive())
    println((-5).checkNegativeOrPositive())
    println()

    // extension function are resolved statically
    val obj1 = B() // type is B so it can access everything of B class and A class
    val obj2: A = B() // type if A even though the object is of B class, but it can only access everything of A class, but not of B class

    obj1.printIt()
    obj2.printIt()
    println()

    //null?.printIt()

    // extension function for nullable type
    val name1 = "Sarvesh"
    val name2 = null
    name1.printName()
    name2.printName()
    println()

    // extension function for companion object
    println("Percentage : ${Marks.subsMarks(
        77.6,
        85.8,
        65.4,
        88.5
    )}")

    // extension properties for companion object
    println("Percentage is : ${Marks.percentage}")
    println()

    println("${Marks.x} and ${Marks.y}")
    // Marks.x = 5.0 - x is val
    Marks.y = 10.0
}