// Ввод: n строк вида "кошка - cat, kitty".
fun main() {
    val n = readLine()!!.toInt()
    val dictionary = mutableMapOf<String, MutableList<String>>()

    repeat(n) {
        val parts = readLine()!!.split(" - ", limit = 2)
        val russianWord = parts[0].trim()
        val englishWords = parts[1].split(",").map { it.trim() }

        for (englishWord in englishWords) {
            dictionary.getOrPut(englishWord) { mutableListOf() }.add(russianWord)
        }
    }

    for (englishWord in dictionary.keys.sorted()) {
        println("$englishWord - ${dictionary[englishWord]!!.joinToString(", ")}")
    }
}

