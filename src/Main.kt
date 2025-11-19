//list
fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    println("Все четные элементы списка:")
    for (number in numbers) {
        if (number % 2 == 0) {
            print("$number ")
        }
    }
}

//set
fun main() {
    val list1 = listOf(1, 2, 3, 4, 5, 6)
    val list2 = listOf(4, 5, 6, 7, 8, 9)

    val set1 = list1.toSet()
    val set2 = list2.toSet()
    val commonCount = set1.intersect(set2).size

    println("Количество общих чисел: $commonCount")
}

//map
fun main() {
    val synonyms = mapOf(
        "Hello" to "Hi",
        "Bye" to "Goodbye",
        "List" to "Array",
        "Big" to "Large"
    )

    print("Введите слово: ")
    val word = readLine()!!

    val synonym = when {
        synonyms.containsKey(word) -> synonyms[word]
        synonyms.containsValue(word) -> synonyms.entries.find { it.value == word }?.key
        else -> null
    }

    println("Синоним для '$word': ${synonym ?: "не найден"}")
}