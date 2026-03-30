

fun main() {
    //Standard Library Functions- Already exist
    var number = Math.sqrt(169.0)
    println(number)

    var num =Math.max(23, 56)
    println(num)

    day()
    student("John",7)
    student("Mark",23)


}
//User-Defined Functions
fun day(){
    println("Today is Wednesday")

}
fun student(name:String, age :Int){
    println("$name is $age years old")

}