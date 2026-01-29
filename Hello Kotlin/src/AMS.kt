import java.util.Calendar
import java.util.*
import kotlin.text.get

fun main(args: Array<String>) {
    println("Hello ${args[0]}")
    val hour = args[1].toInt()
    if (hour < 12) println("Good morning") else println("Good night ${args[0]}")
    feedTheFish()

    println("Your fortune is: ${getFortuneCookie()}")


}

var dirty = 20
val waterFilter: (Int) -> Int = {dirty -> dirty / 2}
fun feedFish(dity: Int) = dirty + 10

fun updateDirty(dirty: Int, operation: (Int) -> Int): Int { return operation(dirty)}

fun dirtyProcessor(){
    dirty = updateDirty(dirty, waterFilter)
    dirty = updateDirty(dirty, ::feedFish)
    dirty = updateDirty(dirty, {dirty-> dirty + 50})
}


fun isTooHot(temperature: Int) = temperature > 30
fun isDirty(dirty: Int) = dirty > 40

fun fitMoreFish(tankSize: Int, currentFish: List<Int>, fishSize: Int = 2, hasDecorations: Boolean = true): Boolean {
    var capacity = tankSize
    if (hasDecorations) {
        capacity = (tankSize * 0.8).toInt()
    }

    var totalFishSize = 0
    for (fish in currentFish) {
        totalFishSize += fish
    }

    return totalFishSize + fishSize <= capacity
}




fun shouldChangeWater(day: String, temperature: Int = 22, dirty: Int = 20): Boolean {
    return if (dirty < 50) true else false
}

fun feedTheFish(){
    val day = randomDay()
    val food =  fishFood(day)
    println("Today is $day and the fish eat $food")
    swim(50, speed="slow")
    shouldChangeWater(day, 20, 50)
    shouldChangeWater(day)
    if(shouldChangeWater(day)){

    }
}

fun swim(time: Int, speed: String = "fast") {
    println("Swimming $speed")
}


fun getBirthday(): Int  {
    print("Enter your birthday: ")
    return readLine()?.toIntOrNull() ?: 1
}

fun getFortuneCookie(): String{
    val list_of_tells = listOf(
        "You will have a great day!",
        "Things will go well for you today.",
        "Enjoy a wonderful day of success.",
        "Be humble and all will turn out well.",
        "Today is a good day for exercising restraint.",
        "Take it easy and enjoy life!",
        "Treasure your friends because they are your greatest fortune."
    )

    val birthday = getBirthday()
    if(birthday >= 7){
        return list_of_tells[birthday]
    }

    val index = birthday % list_of_tells.size
    return list_of_tells[index]
}



fun randomDay(): String {
    val week = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    return week[Random().nextInt(7)]
}

fun fishFood(day: String): String{
    var food = "fasting"
    when (day){
        "Monday" -> food = "bread"
        "Tuesday" -> food = "purple"
        "Wednesday" -> food = "red"
        "Thursday" -> food = "pink"
        "Friday" -> food = "deep_purple"
        "Saturday" -> food = "deep_pink"
        "Sunday" -> food = "yellow"
        else -> food = "fasting"
    }
    return food;
}

fun dayOfWeek() {
    println("What day is today?")
        val dayOfTheWeek = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)

        when (dayOfTheWeek) {
            1 -> println("Monday")
            2 -> println("Tuesday")
            3 -> println("Wednesday")
            4 -> println("Thursday")
            5 -> println("Friday")
            6 -> println("Saturday")
            7 -> println("Sunday")
        }
}


