//fun showChatMessage(text: String) {println(text)
//
//}
//fun greetPlayer() {
//    println("Добро пожаловать в игру!")
//}
//
//fun showPlayerStats(name: String, i: Int) {
//    println("Игрок:$name | Здоровье:$i HP")
//
//}
//
//fun createCharacter (name: String, level: Int= 1, classType: String = "Новичок") {
//    println("Имя: $name | Уровень: $level | Класс: $classType")
//}
//fun createItem(name: String, price: Int, isMagic: Boolean= false) {
//        println("Предмет: $name | Цена: $price${if (isMagic) " (магический)" else ""}")
//        }
//fun buffAttack (attack: Int) {
//    attack =attack * 2 // Ошибка: Val cannot be reassigned!
//}
//
//fun upgradeWeapon (weapon: MutableList<String>) {
//    weapon.add("Улучшение +1") // Так можно!
//}
//fun calculateDamage (baseDamage: Int, multiplier: Double): Int {
//    return (baseDamage *multiplier).toInt()
//}
//fun showWarning (message: String): Unit {
//    println("ВНИМАНИЕ: $message")
//}
//fun isPlayerAlive (health: Int): Boolean =health >0
//
//fun sum(a: Int, b: Int): Int{
//        return a + b
//}
//fun sum(a: Double, b: Double): Double{
//    return a +b
//}
//fun sum(a: Int, b: Int, c: Int): Int{
//    return a + b + c
//}
//fun sum(a: Int, b: Double): Double{
//        return a + b
//}
//fun sum(a: Double, b: Int): Double{
//        return a + b
//}
//var greet= fun(name: String) {
//        println("Привет, $name!")}
//val attack = { enemy: String -> println("Атакован $enemy!") }
//val calculateDamage = { base: Int, multiplier: Double -> (base * multiplier).toInt()
//}
////Анонимная функция (return возвращает из самой функции)
//val sum1 = fun(x: Int, y: Int): Int {
//    return x + y
//}
//// Или сокращенно:
//val sum2 = fun(x: Int, y: Int): Int = x + y
//// Лямбда-выражение (return возвращает из внешней функции (не из лямбды)
//val sum3 = {x: Int, y: Int -> x + y }
//// Или с явным типом:
// val sum4: (Int, Int) -> Int ={ x, y -> x + y }
//fun applyEffect(effect: (Int) -> Int) {
//    val health = 100
//    println("Новое здоровье: ${effect(health)}")
//    }
//fun onEvent(eventType: String, action: (String) -> Unit) {
//    println("Событие: $eventType")
//    action(eventType)
//}
//fun createCounter(): () -> Int {
//    var count = 0
//    return { ++count } // Захватывает переменную сount
//}

    fun main() {
//    greetPlayer()
//    showChatMessage("hello")
//    showPlayerStats("Aragon",150)
//    createCharacter(name = "Apaгорн", level = 10, classType = "Рыцарь") // Все параметры переданы
//    createCharacter(name = "Леголас", level = 5) // Пропущен classType (используется "Новичок")
//    createCharacter (name = "Гэндальф") // Только обязательный пате
//    createItem(name = "Меч", price = 50)
//    createItem( price=200, name= "Зелье")
//    createItem("Посох", isMagic =true, price =150) // Порядок не важен!
//
//    val sword = mutableListOf("Меч")
//    upgradeWeapon (weapon = sword)
//    println(sword) // [Меч, Улучшение +1]
//    val damage =calculateDamage (baseDamage = 50, multiplier = 1.5)
//    println("Нанесён урон: $damage HP") // Нанесён урон: 75 НР
//
//    showWarning("Низкий уровень здоровья!")
//
//    println(isPlayerAlive (health = 10))
//// true
//    println(isPlayerAlive (health = 0))
//// false
//    val a =sum(1, 2 )
//    val b = sum(1.5,  2.5 )
//    val c = sum(1,  2 , 3 )
//    val d = sum(2, 1.5 )
//    val e =sum(1.5,  2 )
//    greet=("Игрок")
//    val sum = fun(x: Int, y: Int): Int = x + y
//    println(sum(10,15))
//    val sum = fun(a: Int, b: Int): Int = a + b
//    println(sum(10, 15))
//    println(
//        fun(a: Int, b: Int): Int {
//            return a + b
//        }
//            (10, 15))
//    val hello = {println("Hello Kotlin")}
//    hello()
//    hello()
//    val hello: ()->Unit = {println("Hello Kotlin")}
//    attack("Гоблин") // Атакован Гоблин!
//    println("Урон: ${calculateDamage (10, 1.5)}") // Урон: 15
//    applyEffect { it + 20 } // Новое здоровье: 120 (лечение)
//    applyEffect { it -50 } // Новое здоровье: 50 (урон)
//    onEvent(eventType = "Дождь") {
//        println("Игрок получает эффект 'Мокрый")
//    }
//    val kills = createCounter()
//    println(kills()) // 1
//    println(kills()) // 2

    }