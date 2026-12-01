class Student(
    val fullName: String,
    val grades: List<Int>,
    val course: Int,
    var group: Int
) {
    init {
        require(grades.size == 3) {
            "У студента должно быть ровно три оценки"
        }
    }

    fun passSession(): Boolean {
        return grades.all { it >= 3 }
    }

    fun changeGroup(newGroup: Int) {
        group = newGroup
    }

    fun printInfo() {
        println("$fullName: курс $course, группа $group, оценки $grades")
    }
}

fun main() {
    val anna = Student("Анна Иванова", listOf(5, 4, 3), 1, 101)
    val boris = Student("Борис Петров", listOf(4, 2, 5), 2, 202)
    val maria = Student("Мария Сидорова", listOf(3, 4, 4), 1, 101)

    println("${anna.fullName}: сессия сдана — ${anna.passSession()}")
    println("${boris.fullName}: сессия сдана — ${boris.passSession()}")

    println("\nДо перевода:")
    maria.printInfo()

    maria.changeGroup(102)

    println("После перевода:")
    maria.printInfo()
}
