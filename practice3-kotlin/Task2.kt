fun main() {
    val n = readLine()!!.toInt()
    val first = readLine()!!.split(" ").map { it.toInt() }.toSet()

    val m = readLine()!!.toInt()
    val second = readLine()!!.split(" ").map { it.toInt() }.toSet()

    val answer = first.intersect(second).sorted()
    println(answer.joinToString(" "))
}

