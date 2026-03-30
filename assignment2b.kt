

import kotlin.io.println// using if statement or when statement,create a program to find if given year is leap or not

fun main(){
    val year=2024

    
    if(year>=4)
    println("its a Leap year")
    else{
        println("Not a leap year")

    }

    // When

    val leap=2024
    when(leap %4){
        0->println("leap year")
        else->println("not a leap year")

    }
    

    // using if statements check if a given number is odd or even

    val num=30
    if (num%2==0){
    println("Even number")
    }
    else{
        println("Odd number")

    }

    
        

    
}