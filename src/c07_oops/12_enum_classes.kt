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
// 1. ordinal/entries - this property stores the ordinal values of the constant, which is usually a zero based index
// 2. name - this property stores the name fo constants

// functions
// 1. values() - this method returns list of all constants defined within enum class
// 2. valueOf() - this method returns the enum constant defined in enum
enum class Students {Rahul,Mukul,Ganesh,Puja,Rohini,Nikita,Pankaj,Harish}


// properties and functions of enum class
// the properties of enum class has to defined with there default value, if not provided than the constant should provide a value for the property
// the function is defined with a companion object so the function is not depend on a specific instance, the functions can even declare without companion object

enum class Years (val isLeapYear: Boolean = false) {
    Yr2000(true),
    Yr2001,
    Yr2002,
    Yr2003,
    Yr2004(true),
    Yr2005,
    Yr2006,
    Yr2007,
    Yr2008(true),
    Yr2009,
    Yr2010,
    Yr2011,
    Yr2012(true); // the final constant needs to be ended with ;

    companion object {
        fun currentYear(year: Years): Boolean {
            return year.name.compareTo("Yr2000") == 0 || year.name.contains("Yr2004") || year.name.contains("Yr2008") || year.name.compareTo("Yr2009") == 0
        }
    }
}

fun main() {
    println(CarType.NormalCar.types)
    println(CarType.ElectricCar.types)
    println()

    for (i in Students.entries) {
        println("${i.ordinal} = ${i.name}")
    }
    println()

    println("Total numbers of constants in enum class: ${Students.values().size}")
    println(Students.valueOf("Rohini"))
    println()

    for (year in Years.entries) {
        println("${year.ordinal} = ${year.name} is a Leap Year ? %s".format(if (year.isLeapYear) "Yes" else "No"))
    }
    println()

    val year = Years.Yr2006
    println("Is $year is a Leap Year ? ${Years.currentYear(year)}")
}