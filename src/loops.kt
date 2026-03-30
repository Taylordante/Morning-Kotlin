fun main() {
    //While Loop
    var num = 20


    while (num <= 25) {
        println("Number is $num")
        num++
    }
    // For Loop
    for (x in 30..40) {
        println("Number : $x")


    }
    for (letter in 'a'..'d')
        println("My letter is$letter")


    //Arrays
    var cars = arrayOf("Volvo", "Mercedes", "Toyota")

    for (car in cars) {
        println(car)
    }
    //Break and continue
}