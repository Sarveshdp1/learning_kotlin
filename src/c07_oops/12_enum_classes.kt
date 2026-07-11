package c07_oops

/*

 enum classes are used for enumeration (enums are a list of constants)
 when we want the variable to have specific values for this programming languages supports enumeration
 enums are classes in kotlin

 enum is a specific type in kotlin that holds a fixed set of constant values, each value is like an object, and we cannot create instance of them

 */

// here Months is the enum class, and it's a fixed set of constants and values are the jan,feb....
enum class Months {
    January,
    February,
    March,
    April,
    May,
    June,
    July,
    August,
    September,
    October,
    November,
    December
}

// adding properties to enum values
// enum can have constructor, functions, and properties
// since enum constants are instance of an enum class the constant can be initialized by passing specific value to the primary constructor
enum class CarType(val types: String) {
    NormalCar("Normal Car"),
    ElectricCar("Electric Car")
}

// enum properties and methods - kotlin enums class have some inbuild properties and functions which can be used by programmer
// Properties
// 1. ordinal - this property stores the ordinal values of the constant, which is usually a zero based index
// 2. name - this property stores the name fo constants

// functions
// 1. values() - this method returns list of all constants defined within enum class
// 2. valueOf() - this method returns the enum constant defined in enum

    enum class Students {Rahul,Mukul,Ganesh,Puja,Rohini,Nikita,Pankaj,Harish}

    fun main() {
        println(CarType.NormalCar.types)
        println(CarType.ElectricCar.types)

        for (i in Students.values()) {
            println("${i.ordinal} = ${i.name}")
        }

        println(Students.values().size)
        println(Students.valueOf("Rohini"))
    }