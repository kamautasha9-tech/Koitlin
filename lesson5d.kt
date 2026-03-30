fun main(){
    val obj=Car()
    obj.move()
    obj.hoot()


}

open class Vehicle{
    fun move(){
        println("The vehicle can move")

    }
    
}
class  Car:Vehicle() {
    fun hoot(){
        println("The car can hoot")
    }
    
}