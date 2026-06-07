//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val dog0:Animal = Dog("Hachiko")
    val cat0:Animal = Cat("Tom")

    val mouse0: Mouse = Mouse("Jerry")

    moveAndMakeASound(dog0)
    moveAndMakeASound(cat0)
    moveAndMakeASound(mouse0)

    mouse0.StealCheese(8)
    mouse0.EatCheese()
}

fun moveAndMakeASound(animal:Animal){
    animal.move("forward")
    animal.makeASound()
}