import kotlin.math.max

//                1
/*
    fun main() {
        val morningNotification = 51
        val eveningNotification = 135

        printNotificationSummary(morningNotification)
        printNotificationSummary(eveningNotification)
    }


    fun printNotificationSummary(numberOfMessages: Int) {
        if (numberOfMessages <= 99) {
            println("You have $numberOfMessages notifications.")
        } else {
            println("Your phone is blowing up! You have 99+ notifications.")
        }
    }
*/
//                2
/*
fun main() {
    val child = 5
    val adult = 28
    val senior = 87

    val isMonday = true

    println("The movie ticket price for a person aged $child is \$${ticketPrice(child, isMonday)}.")
    println("The movie ticket price for a person aged $adult is \$${ticketPrice(adult, isMonday)}.")
    println("The movie ticket price for a person aged $senior is \$${ticketPrice(senior, isMonday)}.")
}

fun ticketPrice(age: Int, isMonday: Boolean): Int {
    return when (age) {
        in 1..12 -> 15
        in 13..60 -> if (isMonday) 25 else 30
        in 61..100 -> 20
        else -> -1
    }
}
*/
//                3
/*
fun main() {
    val conversC2F: (Double) -> Double = { it ->
        9.0 /5.0 * it + 32
    }
    val conversK2C: (Double) -> Double = { it ->
        it - 273.15
    }
    val conversF2K: (Double) -> Double = { it ->
        5.0 / 9.0 * (it - 32) + 273.15
    }
    printFinalTemperature(27.0, "Celcius", "Fahrenheit", conversC2F)
    printFinalTemperature(350.0, "Kelvin", "Celcius", conversK2C)
    printFinalTemperature(10.0, "Fahrenheit", "Kelvin", conversF2K)
}


fun printFinalTemperature(
    initialMeasurement: Double,
    initialUnit: String,
    finalUnit: String,
    conversionFormula: (Double) -> Double
) {
    val finalMeasurement = String.format("%.2f", conversionFormula(initialMeasurement)) // two decimal places
    println("$initialMeasurement degrees $initialUnit is $finalMeasurement degrees $finalUnit.")
}
*/
//                4
/*
class Song (val title: String,
            val artist: String,
            val year: Int,
            val playCount: Int, ) {
    val isPopular = if (playCount < 1000) false else true

    fun printDescription() {
        println("${title.capitalize()}, performed by $artist, was released in $year.")
    }
}
*/
//                5
/*
fun main() {
    val amanda = Person("Amanda", 33, "play tennis", null)
    val atiqah = Person("Atiqah", 28, "climb", amanda)

    amanda.showProfile()
    atiqah.showProfile()
}


class Person(val name: String, val age: Int, val hobby: String?, val referrer: Person?) {
    fun showProfile() {
        println("Name: $name")
        println("Age: $age")
        var otherInfo: String = if (hobby != null) "Likes to $hobby. " else "Does not have a hobby. "
        //otherInfo += if (referrer != null) "Has a refferer named ${referrer?.name}, who ${if (referrer?.hobby != null) "likes to ${referrer?.hobby}" else "doesn't have a hobby"}." else "Doesn't hava a refferer."
        if (referrer != null) {
            if (referrer?.hobby != null) {
                otherInfo += "Has a refferer named ${referrer?.name}, who likes to ${referrer?.hobby}."
            } else {
                otherInfo += "Has a refferer named ${referrer?.name}, who doesn't have a hobby."
            }
        } else {
            otherInfo += "Doesn't hava a refferer."
        }
        println(otherInfo)
    }
}
*/
//                6
/*
class Phone(var isScreenLightOn: Boolean = false){
    var isFolded: Boolean = true

    fun switchOn() {
        if (!isFolded) {
            isScreenLightOn = true
        }
    }

    fun fold () {
        isFolded = true
    }

    fun unfold() {
        isFolded = false
    }

    fun switchOff() {
        isScreenLightOn = false
    }

    fun checkPhoneScreenLight() {
        val phoneScreenLight = if (isScreenLightOn) "on" else "off"
        println("The phone screen's light is $phoneScreenLight.")
    }
}
*/
//                7
/*
fun main() {
    val winningBid = Bid(5000, "Private Collector")

    println("Item A is sold at ${auctionPrice(winningBid, 2000)}.")
    println("Item B is sold at ${auctionPrice(null, 3000)}.")
}

class Bid(val amount: Int, val bidder: String)

fun auctionPrice(bid: Bid?, minimumPrice: Int): Int {
    if (bid == null) {
        return minimumPrice
    } else {
        return max(bid.amount, minimumPrice)
    }
    //  return bid?.amount ?: minimumPrice  // - не мое решение
}
*/
