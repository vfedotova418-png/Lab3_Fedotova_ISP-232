import kotlin.random.Random

fun main() {
    //Задание 1
    println("Задание 1")
    println()
    val target = Random.nextInt(1, 100)
    println("Угадай число от 1 до 100")
    while (true) {
        print("Введи число: ")
        val input = readln().toInt()
        when {
            input < target -> println("Загаданное число больше.")
            input > target -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Ты угадал число: $target")
                break
            }
        }
    }
    println()

    //Задание 2
    println("Задание 2")
    println()
    fun countVowels(stroka: String): Int {
        var count: Int = 0
        val vowels = arrayOf('a', 'e', 'u', 'i', 'o', 'y')
        for (vowel in vowels) {
                for (letter in stroka) {
                    if (letter == vowel)
                        count++
                }
        }
        return count
    }
    print("Введите строку: ")
    val stroka = readln()
    println("Количество гласных в строке: ${countVowels(stroka)}")
    println()

    //Задание 3
    println("Задание 3")
    println()
    print("Введите число N: ")
    var N = readln().toInt()
    do {
        print("$N ")
        N--
    } while (N > 0)
    println()

    //Задание 4
    println("Задание 4")
    println()
    fun GeneratePassword() {
        var password = ""
        val randLength = Random.nextInt(8, 17)
        for (i in 1..randLength) {
            var choice = Random.nextInt(1, 5)
            when (choice) {
                1 -> {
                    val randLettersUpper = listOf('Q', 'W', 'E', 'R', 'T', 'Y', 'U', 'I', 'O', 'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'Z', 'X', 'C', 'V', 'B', 'N', 'M')
                    val rand1 = Random.nextInt(0, 26)
                    password += randLettersUpper[rand1]
                }
                2 -> {
                    val randLettersLower = listOf('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'z', 'x', 'c', 'v', 'b', 'n', 'm')
                    val rand2 = Random.nextInt(0, 26)
                    password += randLettersLower[rand2]
                }
                3 -> {
                    val randNumbers = listOf('0', '1', '2', '3', '4', '5', '6', '7', '8', '9')
                    val rand3 = Random.nextInt(0, 10)
                    password += randNumbers[rand3]
                }
                4 -> {
                    val randSymbols = listOf('!', '@', '#', '$', '%', '^', '&', '*', '(', ')', '-', '_', '=', '+', '[', ']', '{', '}', ';', ':', "'", '"', ',', '.', '<', '>', '/', '?', '\\', '|', '~')
                    val rand4 = Random.nextInt(0, 31)
                    password += randSymbols[rand4]
                }
            }
        }
        println("Ваш пароль: $password")
    }
    GeneratePassword()
    println()

    //Задание 5
    println("Задание 5")
    println()
    print("Введите ваше имя: ")
    val name = readln()
    println("Ответьте на 3 простых вопроса (ответы напишите на одной строке через пробел): ")
    println("1. Какой формы Земля?\n2. Кто президент России?\n3. Бог есть?")
    val answers = readln().split(" ")
    val correctAnswers = arrayOf("Геоид", "В.В.Путин", ";)")
    val goodbye = listOf("Ты крутой!", "Хорошая работа!")
    println("Ваше имя: $name")
    for (i in 0..2) {
        println("Ваш ответ на ${i+1} вопрос: ${answers[i]}\nПравильный ответ: ${correctAnswers[i]}")
    }
    println(goodbye[Random.nextInt(0, 2)])
    println()

    //Задание 6
    println("Задание 6")
    println()
    print("Введите число N: ")
    val num = readln().toInt()
    for (i in 1..num) {
        print("$i ")
    }
    println()

    //Задание 7
    println("Задание 7")
    println()
    for (i in 1..10) {
        println("Бросок $i: ${Random.nextInt(1, 6)}")
    }
    println()

    //Задание 8
    println("Задание 8")
    println()
    var count = 0
    for (i in 1..3) {
        var j = Random.nextInt(0, 5)
        print("$j ")
            if (j == 5)
                count++
    }
    if (count == 3)
        println("Джекпот!")
    println()

    //Задание 9
    println("Задание 9")
    println()
    var summa = Random.nextInt(100, 1000)
    while (summa > 0) {
        val minus = Random.nextInt(10, 100)
        summa -= minus
        if (summa < 0) {
            println("Вы сняли $minus рублей и ушли в минус ($summa рублей)!")
            break
        }
        println("Вы сняли $minus рублей. Остаток суммы на сегодня: $summa")
    }
    println()

    //Задание 10
    println("Задание 10")
    println()
    for (i in 1..7) {
        var temp = Random.nextInt(-10, 30)
        var msg = ""
        when (i) {
            1 -> msg = "В понедельник был минус."
            2 -> msg = "Во вторник был минус."
            3 -> msg = "В среду был минус."
            4 -> msg = "В четверг был минус."
            5 -> msg = "В пятницу был минус."
            6 -> msg = "В субботу был минус."
            7 -> msg = "В воскресенье был минус."
        }
        if (temp < 0) {
            println(msg)
        }
    }
}