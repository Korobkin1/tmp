// Ввод: n строк вида "Иван хлеб 2". Повторные покупки складываются.
fun main() {
    val n = readLine()!!.toInt()
    val purchases = mutableMapOf<String, MutableMap<String, Int>>()

    repeat(n) {
        val parts = readLine()!!.split(" ")
        val buyer = parts[0]
        val product = parts[1]
        val count = parts[2].toInt()

        val buyerPurchases = purchases.getOrPut(buyer) { mutableMapOf() }
        buyerPurchases[product] = (buyerPurchases[product] ?: 0) + count
    }

    for (buyer in purchases.keys.sorted()) {
        println("$buyer:")
        for (product in purchases[buyer]!!.keys.sorted()) {
            println("$product ${purchases[buyer]!![product]}")
        }
    }
}

