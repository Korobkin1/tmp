fun main() {
    val text = readLine()!!.lowercase()
    val words = text.split(Regex("[^\\p{L}\\p{N}]+"))
        .filter { it.isNotEmpty() }
    val counts = mutableMapOf<String, Int>()

    for (word in words) {
        counts[word] = (counts[word] ?: 0) + 1
    }

    if (counts.isNotEmpty()) {
        val answer = counts.keys.minWith(
            compareBy<String> { counts[it] }.thenBy { it }
        )
        println(answer)
    }
}

