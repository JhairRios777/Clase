package com.example.kotlinbasico

fun main(){
    println("Ciclos o bucle")

    println("For: ")
    for(i in 1..5)
        println(i)

    val nombre = "Jose"
    for( i in 0..nombre.length-1)
        println(nombre[i])

    for(letra in nombre)
        print(letra)

    nombre.forEach { letra->print(letra) }
    nombre.forEach { print(it) }
    println("")

    println("while y do Whole")
    var indice = 0
    while(indice<nombre.length){
        println("indice: $indice = ${nombre[indice]}")
        indice++
    }

    indice=1
    do {
        indice--
        println("indice: $indice = ${nombre[indice]}")

    }while (indice<0)
}//main