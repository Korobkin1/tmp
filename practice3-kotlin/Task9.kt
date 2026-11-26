fun main() {
    val first = readLine()!!.lowercase()
        .filter { it.isLetterOrDigit() }
        .toList()
        .sorted()

    val second = readLine()!!.lowercase()
        .filter { it.isLetterOrDigit() }
        .toList()
        .sorted()

    if (first == second) {
        println("YES")
    } else {
        println("NO")
    }
}

