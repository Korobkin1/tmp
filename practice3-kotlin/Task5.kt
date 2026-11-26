fun main() {
    val word = readLine()!!.uppercase()
    var score = 0

    for (letter in word) {
        score += when (letter) {
            'А', 'В', 'Е', 'И', 'Н', 'О', 'Р', 'С', 'Т' -> 1
            'Д', 'К', 'Л', 'М', 'П', 'У' -> 2
            'Б', 'Г', 'Ё', 'Ь', 'Я' -> 3
            'Й', 'Ы' -> 4
            'Ж', 'З', 'Х', 'Ц', 'Ч' -> 5
            'Ш', 'Э', 'Ю' -> 8
            'Ф', 'Щ', 'Ъ' -> 10
            else -> 0
        }
    }

    println(score)
}

