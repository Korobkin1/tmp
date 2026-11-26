// Ввод: n строк вида "Мурка 3 Иван Петров".
fun main() {
    val n = readLine()!!.toInt()
    val cats = mutableMapOf<String, MutableList<String>>()

    repeat(n) {
        val parts = readLine()!!.split(" ")
        val catName = parts[0]
        val age = parts[1]
        val owner = parts[2] + " " + parts[3]

        cats.getOrPut(owner) { mutableListOf() }.add("$catName, $age")
    }

    for (owner in cats.keys.sorted()) {
        println("$owner: ${cats[owner]!!.joinToString("; ")}")
    }
}

