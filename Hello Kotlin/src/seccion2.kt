fun quizz2p6 () {
    // task1
    val aquariums = 2.plus(71).plus(233).minus(13).div(30).plus(1)

    //task2
    var rainbowColor: String = "Red"
    rainbowColor = "Green"

    val blackColor: String = "Black"
    //blackColor = "Blacxxx"


    //task3
    //rainbowColor = null
    var greenColor = null
    var blueColor: String? = null

    //task 4
    var list1 = listOf(greenColor, blueColor)
    var list2:List<String?> = listOf(greenColor, blueColor)

    var list3:List<String>? = null

    // task 5
    var nullTest: Int? = null

    val result = nullTest?.plus(1) ?: 0
    println(result)

}

fun quizz2p9(){

    // task 1
    val trout = "trout"
    var haddock = "haddock"
    var snapper = "snapper"
    println("I like $trout and $snapper, and $haddock")

    // task 2
    val fishName: String = "Fishxxddxxdd"
    when (fishName.length){
        0 -> println("Error xd")
        in 3..12 -> println("Good fish name")
        else -> println("ok fish name")
    }
}



fun quizz2p12(){
    //task 1
    val numbers_array = arrayOf(3,4,5,6,34,12,1,54,6,7, 6)
    val strings:MutableList<String> = mutableListOf()

    for (each_number in numbers_array){
        strings.add(each_number.toString())


    }

}

