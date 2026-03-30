
fun main(){
    
    val myObject=Person()
    myObject.eat()
    myObject.walk()
    myObject.sleep()



}

// oop- object oriented programming-it is a way of structuring your code using objects and classes to make it organized

class Person{
    // attributes of person object
    var name="Joe"
    var age=20

    // behaviours of the person object
    fun eat(){
        println("The person $name can eat")
    }
    fun walk(){
        println("The person $name can walk well because he is $ age years old")
    }
    fun sleep(){
        println("The person $name can sleep")
    }
}