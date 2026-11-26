fun main() {
    val numbers = readLine()!!.split(" ")
    val seen = mutableSetOf<String>()

    for (number in numbers) {
        if (number in seen) {
            println("YES")
        } else {
            println("NO")
            seen.add(number)
        }
    }
}

