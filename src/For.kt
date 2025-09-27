fun main() {
    for (i in 1..5) {
        println("Шаг $i")
    }

    val fruits = listOf("apple", "banana", "cherry")
    for (fruit in fruits) {
        println("Фрукт: $fruit")
    }

    val sentence = "Kotlin is awesome"
    val words = sentence.split(" ")
    println(words)
    val data = "apple,banana,orange"
    val fruits1 = data.split(",")
    for (fruit in fruits1) {
        println(fruit)
    }
    val messy = "word1,word2;word3|word4"
    val parts = messy.split(",", ";", "|")
    println(parts)

    val fullName = "Иванов Иван"
    val parts1 = fullName.split(" ")
    val lastName = parts1[0]
    val firstName = parts1[1]
    println("Фамилия: $lastName, Имя: $firstName")

    print("введите числа через пробел: ")
    val input = readln()
    val numbers = input.split(" ")
    var sum = 0
    for (number in numbers) {
        sum += number.toInt()
    }
    println("Сумма чисел: $sum")
}