package com.example.kotlinbasico

fun main(){
    println("sentencias oCondicionales")
    print("a:")
    val a = readln().toInt()
    println("b:")
    val b = readln().toInt()

    println("if")
    if(false) //Da una respuesta si es true
        println("Se cumplio")
    else
        println("No se Cumplio")

    println("Sentencia if else")
    var Comparadion =(a<b)

    if (Comparadion)
        println("a es mayor que b")
    else
        println("b es maryor que a")


    if ((a<b))
        println("a es mayor que b")
    else
        println("b es maryor que a")

    println("Sentencia ef else if")
    if(Comparadion)
        println(Comparadion)
    else if (a==b)
        println("no use la var comparacion")
    else
        println(Comparadion)

    println("sentencia When")

    println("Ingresa Tunombre para ver tu salario")
    val nombre=readln()
    when (nombre){
        "Lucas"-> println("Tusalario es de 3")
        "Angel"->{
            println("Salario de 5")
            println("Salario de 7")
        }
        else -> println("Que pedo")
    }
}