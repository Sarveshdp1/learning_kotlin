package c07_oops

// sealed classes used when we know in advanced that the value can only have limited set of types
// sealed class let us create restricted class hierarchy, meaning all the possible subclasses are known at compile time

// sealed classes help to make the code safer and easier to manage because the condition like when expression already know the possible subclasses of the sealed class
// we don't need to use else case in a when block

// sealed classes cannot be instantiated on their own (cant create objects) because the classes are implicitly abstract, and it meant to be extended
// sealed classes subclasses are recommended to declare inside the same Kotlin file

// creation of sealed class (use "sealed" keyword before "class" keyword)
private sealed class Data {
    class Reading : Data()  {
        fun pnt() {
            println("Reading data...")
        }
    }
    class Copied : Data() {
        fun pnt() {
            println("Data copied!")
        }
    }
    fun a(name:String) {
        println("g")
    }
}


/*

// sealed classes constructors are protected so we cannot access it outside the class or its subclasses

sealed class AA(val a:Int) {
    val empty = String()
    class XX : AA(55) {
        init {
            // we can access sealed class members inside SubClass
            println("$empty")
        }
    }
}

val obj = AA.XX() // creating object of SubClass
val canDo = obj.a // we can access sealed class members via object of subClass or inside SubClass
val cannotDo = gp.AA(5) // error sealedClass cannot be instantiated directly

*/

// List of Students in Classes
val studentsList = arrayOf(
    // class 1
    arrayOf("Sarvesh", "Rahul", "Chetan", "Siddique", "Sameer", "Manish", "Pankaj", "Kanika", "Ragini", "Rinku"),
    // class 2
    arrayOf("Nimita", "Kiran", "Pratik", "Mohan", "Gargi", "Priya", "Jagdish"))

private sealed class FetchingStudentsData {
    class AccessingListOfStudents : FetchingStudentsData()
    class NumberOfStudents(val numOfStudents:Int = studentsList[0].size + studentsList[1].size, val nameOfStudents:String = studentsList.contentDeepToString()) : FetchingStudentsData() {
        fun numOfStuds():String {
            return """
                List of Students: $nameOfStudents
                Total Number of Students: $numOfStudents
            """.trimIndent()
        }
    }
    class Failed : FetchingStudentsData()
}

fun main() {
    // status
    val obj: Data = Data.Reading()

    // condition
    when (obj) {
        is Data.Copied -> {Data.Copied().pnt()}
        is Data.Reading -> {Data.Reading().pnt()}
    }

    // Accessing Students Data
    val fetchingStatus: FetchingStudentsData = FetchingStudentsData.NumberOfStudents()
    val currentFetchingStatus = when (fetchingStatus) {
        is FetchingStudentsData.AccessingListOfStudents -> "Accessing List of Students for Counting..."
        is FetchingStudentsData.NumberOfStudents -> FetchingStudentsData.NumberOfStudents().numOfStuds()
        is FetchingStudentsData.Failed -> "Failed to Access Student Data!"
    }
    println(currentFetchingStatus)
}