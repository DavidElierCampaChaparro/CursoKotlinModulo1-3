




fun whatShouldIDoToday(mood: String, weather:String = "Sunny", temperature: Int = 24 ): String {
    return when {
        mood == "happy" && weather == "Sunny" -> "Go for a walk"
        mood == "sad" && weather == "Rainy" -> "Stay home and watch a movie"
        mood == "tired" && temperature > 25 -> "take a nap"
        else -> "stay home and read"
    }
}

