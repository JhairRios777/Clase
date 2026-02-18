package com.example.kotlinbasico

fun main (){

    // booleanas
    val SoyPatepluma = true
    println("Soy Patepluma $SoyPatepluma")

    println("Numeros Enteros")

    var entero: Int = 120
    println("El valor de entero es $entero")

    val milisegundos: Long = 21_474_836_471L
    println("El Valor del Milisegundos $milisegundos")

    println("Numeros Decimales")
    val pi: Float = 3.1416F
    println("El Valor de Pi es $pi")

    println("Cadenas de Caracteres")
    val nombre: String ="Jhair"
    println("Valor de la variable nombre $nombre")

    val casosEspeciales: String = "Hola, soy \"n\" Jhair"

    println(":$casosEspeciales")

    println("Cancatenacion")
    print("I ngresa tu Nombre: ")
    val nombreCompleto=readln()
    println("Hola $nombreCompleto")


    print("Nulabilidad")
    var Sobrenombre: String?=null
    Sobrenombre = "Macaco"

    println("La longitud de la variable SobreNombre es: ${Sobrenombre!!.length}")
    Sobrenombre=null
    println("longitud de la variable sobrenombre es:${Sobrenombre?.length}")
}