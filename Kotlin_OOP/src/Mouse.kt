class Mouse(_name: String = "The mouse"): Animal(_name){
    private var CheeseAmount = 0

    override fun makeASound(){
        squeak()
    }

    private fun squeak(){
        println("$animalName squeaks")
    }

    fun StealCheese(x: Int){
        CheeseAmount += x
    }

    fun EatCheese(){
        CheeseAmount --
    }
}