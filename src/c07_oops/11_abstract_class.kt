package c07_oops

import javax.xml.namespace.QName

/*

 the abstract class cannot be instantiated (cannot create direct object) and is meant to be subclassed
 it may contain both abstract functions (without body) and concrete method (with body)
 abstract class provides a common interface and implementation for its subclass
 when a subclass extend abstract class it must provide implementation for all the abstract members defined in the abstract class

 in-short it work's the same way as the interfaces works

 1. cant create object of the abstract class
 2. all the members of the abstract class are non-abstract by default to override it in subclass we must define it using open keyword
 3. if member is declared using abstract keyword, no need to use open keyword its by default open
 4. an abstract member function doesn't have a body it must be implemented in derived class
 5. abstract class can contain both abstract and non-abstract members

 */

abstract class Company(val department: String) { // non-abstract property

    // abstract property
    abstract val name: String

    // non-abstract function
    fun intro(message:String) {
        println(message)
    }

    // abstract property
    abstract fun printWelcomeMessage(name: String, age: Int)
}

class Candidate(val candidateName:String) : Company("Android") {
    override val name:String = candidateName

    override fun printWelcomeMessage(name: String, age: Int) {
        println("Welcome $name,\n\tHow are you\n\tTell me something about yourself")
    }
}


// overriding non-abstract methods with abstract ones
// in kotlin its possible for an abstract class to override non-abstract method from its superclass and make it abstract again, subclass of abstract class must have to implement it
// subclass of a normal class can be abstract class
open class Fuel {
    open fun petrolDiesel() {
        println("Engine uses Petrol or Diesel")
    }
    open fun battery() {
        println("Electric Motor uses Battery")
    }
}

abstract class NewVehicle : Fuel() {
    abstract override fun petrolDiesel()
    abstract override fun battery()
}

class Bike : NewVehicle() {
    override fun petrolDiesel() {println("This Vehicle uses Petrol or Diesel")}
    override fun battery() {println("This Vehicle uses Battery")}
}
class Car : NewVehicle() {
    override fun petrolDiesel() {println("This Vehicle uses Petrol or Diesel")}
    override fun battery() {println("This Vehicle uses Battery")}
}

// multiple subclasses implementing abstract classes
abstract class Math{
    abstract fun result(a : Int, b : Int)
}

class NewFactorial : Math() {
    override fun result(a: Int, b: Int) {
        var resultOfA = 1
        var resultOfB = 1
        for (i in a downTo 1) {
            resultOfA *= i
        }
        for (i in b downTo 1) {
            resultOfB *= i
        }
        println("Factorial of $a is $resultOfA")
        println("Factorial of $b is $resultOfB")
    }
}

class NewFibonacci : Math() {

    var resultOfA1 = 0
    var resultOfA2 = 1

    var resultOfB1 = 0
    var resultOfB2 = 1

    override fun result(a: Int, b: Int) {
        for (i in 1..<a) {
            val temp = resultOfA1 + resultOfA2
            resultOfA1 = resultOfA2
            resultOfA2 = temp
        }
        println("Fibonacci number on $a is $resultOfA1")

        for (i in 1 until b) {
            val temp = resultOfB1 + resultOfB2
            resultOfB1 = resultOfB2
            resultOfB2 = temp
        }
        println("Fibonacci number on $b is $resultOfB1")
    }
}

fun main() {

    print("Enter your name: ")
    val name = readln()

    print("Enter your age: ")
    val age = readln().toInt()

    val prof = Candidate(name)
    prof.printWelcomeMessage(name,age)
    println()

    prof.intro("""
        I'm $name
            and i'm $age years old.
            Currently learning kotlin OOPs concept
            I want to become a Native Android Developer
    """.trimIndent())

    println()

    // conversion of normal method to abstract one
    val bikeFuels = Bike()
    val carFuels = Car()

    println("Bike")
    bikeFuels.petrolDiesel()
    bikeFuels.battery()
    println()

    println("Car")
    carFuels.petrolDiesel()
    carFuels.battery()
    println()

    // multiple implementation of abstract classes
    val factorial = NewFactorial().result(5,8); println()
    val fibonacci = NewFibonacci().result(5,8)
}