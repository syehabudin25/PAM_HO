fun makeCounter(): () -> Int {
    var count : Int = 0
    return {
        ++count
    }
}

fun main() {
    val counterA = makeCounter()
    val counterB = makeCounter()

    println(counterA()) 
    println(counterA())
    println(counterA()) 

    println(counterB()) 
    println(counterB()) 
}
