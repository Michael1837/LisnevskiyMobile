package example.myapp

class Shark(fishColor: FishColor): FishColor by fishColor, FishAction by PrintingFishAction("hunt and eat fish") {
}

class Plecostomus(fishColor: FishColor = GoldColor): FishAction by PrintingFishAction("eat aglae"), FishColor by fishColor {
}

interface FishAction  {
    fun eat()
}

interface FishColor {
    val color: String
}

object GoldColor : FishColor {
    override val color = "gold"
}

class PrintingFishAction(val food: String) : FishAction {
    override fun eat() {
        println(food)
    }
}