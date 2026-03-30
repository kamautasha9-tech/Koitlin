fun main(){
    val myObject=Square()
    myObject.area()
    myObject.perimeter()


}

class Square{
     val length=5
     val width=5

     fun area(){
        val area=length*width
        println("The area of a square is $area")

     }
     fun perimeter(){
        val perimeter=length +width
        println("The  perimeter of a square is $perimeter")
     }
}