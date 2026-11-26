fun main() {
    val n = readLine()!!.toInt()
    val numbers = readLine()!!.split(" ").map { it.toInt() }

    val different = numbers.toSet()
    println(different.size)
}

