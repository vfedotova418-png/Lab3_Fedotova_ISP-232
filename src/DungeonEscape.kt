fun main() {
    println("Добро пожаловать в подземелье!\nВаша задача - дойти до выхода на уровне 5.")
    var level  = 0
    while (level < 5) {
        println("В настоящий момент вы находетесь на уровне ${level}.")
        println("Вы можете:\n1. Пойти вперёд\n2. Осмотреться\n0. Сдаться")
        val choice = readLine()
        when (choice) {
            "1" -> {
                level++
                println("Вы перешли на уровень $level!")
            }
            "2" -> {
                println("Вы осмотрелись и не нашли ничего интересного.")
                continue
            }
            "0" -> {
                println("Игра окончена!")
                break
            }
            else -> {
                println("Неверный ввод! Попробуйте снова.")
                continue
            }
        }
        if (level == 5)
            println("Поздравляем! Вы выбрались из подземелья!")
    }


}