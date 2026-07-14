package c00_practicals

import java.util.Scanner

interface Details {
    // abstract property
    val name:String

    // abstract function
    fun output (age:Int)

    val lastName: String
        get() = "Rathod"

    // default implementation function
    fun intro () {
        println("It's Great to Meet You")
    }
}

interface Resume {
    fun contact(mobNum:Int, linkedIn:String, github:String)
}

private class FirstClass(override val name:String) : Details, Resume {
    override fun output(age:Int) {
        println("Hello it's $name $lastName\nMy Age is: $age")
    }

    override fun contact(mobNum: Int, linkedIn: String, github: String) {
        println("""
            Mobile Number: $mobNum
            LinkedIn: $linkedIn
            Github: $github
        """.trimIndent())
    }

    override fun intro() {
        println("Nice to meet you")
        super.intro()
    }
}

data class ParentsDetails (val name:String, val age:Int, val mobNum:Long) {
    fun greeting() {
        println("Hello $name")
    }
}

// sealed classes

private interface GetStatus {
    fun getState() : String
}

val listOfModelsInStock = mapOf("Lenovo" to "Legion", "Asus" to "TUF Gaming", "Asus" to "ROG", "HP" to "OMEN", "Apple" to "MacBook AIR")

sealed class LaptopModelsInStock : GetStatus {
    class Fetching : LaptopModelsInStock() {
        override fun getState() : String {
            return """
                Fetching Companies Names...
                Fetching Model Names ...
            """.trimIndent()
        }
    }
    class List : LaptopModelsInStock() {
        override fun getState() : String {
            return """
                List of Laptops Companies
                ${listOfModelsInStock.keys}
                
                List of Laptop Models
                ${listOfModelsInStock.values}
                """.trimIndent()
        }
    }
    class Failed : LaptopModelsInStock() {
        override fun getState() : String {
            return """
                Failed to get List of Laptops Available in Stock
                Please try again!
            """.trimIndent()
        }
    }
}

// abstract class
private abstract class CollegeStudents {

    // abstract properties
    abstract val name: String
    abstract val age: Int
    abstract val email: String
    abstract val degree: String

    // abstract functions
    abstract fun printDetails() : String
}

// the subclass accessor needs to be same as the superclass accessor
private class InformationOfStudents(override val name:String, override val age:Int, override val email:String, override val degree:String) : CollegeStudents() {
    override fun printDetails() : String {
        return """
            Name - $name
            Age - $age
            Email - $email
            Degree - $degree
        """.trimIndent()
    }
}

// enum class
enum class CarModelOfSuzuki(val price: Double) {
    AltoK10(400000.00),
    Baleno(900000.00),
    Cultus(800000.00),
    SPresso(900000.00),
    WagonR(600000.00),
    Dzire(800000.00),
    Swift(800000.00),
    Across(700000.00),
    Brezza(100000.00),
    EVitara(1200000.00),
    Fronx(110000.00),
    GrandVitara(1200000.00),
    Jimny(900000.00),
    Ertiga(1100000.00),
    Solio(800000.00),
    Spacia(750000.00);

    companion object {
        fun printModels() {
            for (models in CarModelOfSuzuki.entries) {
                println("${models.ordinal} = ${models.name} | Price: ${models.price}")
            }
        }
    }
}

fun main() {
    val myPersonalDetails = FirstClass("Varun")
    myPersonalDetails.output(34)
    myPersonalDetails.intro()
    myPersonalDetails.contact(1234567890, "link", "github.com/Sarveshdp1")

    val fatherDetails = ParentsDetails("Manish", 35, 9876543210)
    println(fatherDetails.name)
    fatherDetails.greeting()
    println(fatherDetails.toString())

    // copy()
    val motherDetails = fatherDetails.copy(age = 32, name = "Olivia")

    // toString()
    println(motherDetails.toString())

    // equals()
    println(fatherDetails.equals(motherDetails))

    // hashCode()
    println(motherDetails.hashCode())

    // sealed class
    val scan = Scanner(System.`in`)

    print("""
        Enter Current State
        1. Fetching
        2. Done
        3. Error
        Enter : 
    """.trimIndent())

    val currentState = scan.nextInt()
    println()

    val objOfCurrentState = if (1 == currentState) {
        LaptopModelsInStock.Fetching()
    } else if (2 == currentState) {
        LaptopModelsInStock.List()
    } else {
        LaptopModelsInStock.Failed()
    }

    /* println(
        when (objOfCurrentState) {
            is LaptopModelsInStock.Fetching -> objOfCurrentState.getState()
            is LaptopModelsInStock.List -> objOfCurrentState.getState()
            is LaptopModelsInStock.Failed -> objOfCurrentState.getState()
        }
    ) */

    // or

    println(objOfCurrentState.getState())
    println()

    // abstract class
    val studInfo = InformationOfStudents("Rinku Yadav", 21, "rinkuyadav123@gmail.com", "BCA")
    println(studInfo.printDetails())
    println()

    // enum class (accessing function directly using companion object)
    println("List of Suzuki Car Models:")
    CarModelOfSuzuki.printModels()
    println("Value of Baleno is ${CarModelOfSuzuki.valueOf("Baleno")}")
}