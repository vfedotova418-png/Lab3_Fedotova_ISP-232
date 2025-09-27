fun main() {
//    var number: Int
//    do {
//        print("Введите число больше 10: ")
//        number = readln().toInt()
//    } while (number <= 10)
//
//    println("Спасибо! Вы ввели $number.")

//    print("Введите пароль: ")
//    var password: String? = readln()
//
//    while (password != "qwerty") {
//        print("Введите пароль: ")
//        password = readln()
//    }
//
//    println("Доступ разрешён!")

    var password: String?

    do {
        print("Введите пароль: ")
        password = readln()
    } while (password != "qwerty")

    println("Доступ разрешён!")
}