package c00_practicals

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
}