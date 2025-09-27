fun main() {
    var number = 1
    while (number <= 10) {
        println("Число: $number")
        number++
        if (number == 5) {
            println("Останавливаемся на $number")
            break
        }
    }
    var number1 = 0
    while (number1 < 10) {
        number1++
        if (number1 == 3) {
            println("Останавливаемся на $number1")
            continue
        }
        println(number1)
    }
    println("Напишите что-нибудь (для выхода введите 'выход'):")

    while (true) {
        val input = readLine()
        if (input == "выход") {
            println("До свидания!")
            break
        }
        println("Вы ввели: $input")
    }
    var letter = 'A'
    while (letter <= 'Z') {
        print(letter)
        letter++
    }

}