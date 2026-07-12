package c07_oops

import kotlin.system.exitProcess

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

/*
 enum properties and methods - kotlin enums class have some inbuild properties and functions which can be used by programmer
 Properties
    1. ordinal - this property stores the ordinal values of the constant, which is usually a zero based index
    2. name - this property stores the name of constants
    3. entries (new in kotlin) - works the same way as the values() function

 functions
    1. values() - this method returns list of all constants defined within enum class
    2. valueOf() - this method returns the enum constant defined in enum class
*/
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
        fun isLeapYearCheck(year: Years): Boolean {
            return year.name.compareTo("Yr2000") == 0 || year.name.contains("Yr2004") || year.name.contains("Yr2008") || year.name.compareTo("Yr2009") == 0
        }
    }
}

// enums as Anonymous classes
// enum constants also behaves as Anonymous class by implementing their own functions along with overriding the abstract function of the class
// the most important thing is that each enum constant must override
enum class Weather {
    Summer {
        override fun description() = "Temperature is Hot in Summer "
    },
    Winter {
        override fun description():String {
            return "Temperature is Cold in Winter"
        }
    };

    abstract fun description():String
}

// using when expression with enum class
// it works the same way as the sealed class because an enum class constants are also fixed in type
enum class Days {
    Sunday,
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday;
}

fun main() {

    // accessing constants of enum class
    println(Months.April)
    println()

    // constants with properties
    println(CarType.NormalCar.types)
    println(CarType.ElectricCar.types)
    println()

    // built-in functions and properties of enum class
    for (i in Students.entries) {
        println("${i.ordinal} = ${i.name}")
    }
    println()

    println("Total numbers of constants in enum class: ${Students.values().size}")
    println(Students.valueOf("Rohini"))
    println()

    // properties and function of enum class
    for (year in Years.entries) {
        println("${year.ordinal} = ${year.name} is a Leap Year ? %s".format(if (year.isLeapYear) "Yes" else "No"))
    }
    println()

    val year = Years.Yr2006
    println("Is $year is a Leap Year ? ${Years.isLeapYearCheck(year)}")
    println()

    // abstract function with Anonymous enum class constant
    println(Weather.Summer.description())
    println(Weather.Winter.description())
    println()

    // when expression with enum class
    print("Enter today Day: ")
    val today : Days =
        when (readln().replaceFirstChar { it.uppercase() }) {
            "Sunday" -> Days.Sunday
            "Monday" -> Days.Monday
            "Tuesday" -> Days.Tuesday
            "Wednesday" -> Days.Wednesday
            "Thursday" -> Days.Thursday
            "Friday" -> Days.Friday
            "Saturday" -> Days.Saturday
            else -> exitProcess(1) // this function allows to exit the application (JVM), the 1 is error code it can be any integer 1 to n, if its 0 there is no error
        }

    val isWeekend = when (today) {
        Days.Sunday -> "Today is the Weekend"
        Days.Monday -> "Today is not a Weekend"
        Days.Tuesday -> "Today is not a Weekend"
        Days.Wednesday -> "Today is not a Weekend"
        Days.Thursday -> "Today is not a Weekend"
        Days.Friday -> "Today is not a Weekend"
        Days.Saturday -> "Today is the Weekend"
    }

    println(isWeekend)
}