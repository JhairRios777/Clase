package com.example.kotlinbasico

fun main(){
    println("Operadores Elvis")

    var version: Int?=3
    println("La version de android es: $version")
    version=null
    println("la version es: $version")

    println("la version es: ${version?:-1}")


    println("Operadores Aritmeticos")
    print("Ingrese un numero: ")
    var num1=readln().toInt()
    print("Ingrese un numero: ")
    var num2=readln().toInt()
    println("Lasuma es: ${num1+num2}")

    println("Operadores de incremento")
    var x:Int=10
    var xmas=++x
    var xmenos=--x

    println(xmas)
    println(xmenos)

    println("Operadores de igualdad")
    var esIgual: Boolean= (3==3)
    println(esIgual)

    var noesIgual: Boolean=(3!=2)
    println(noesIgual)

    println("Operadores Logicos")
    val Valorx=(1==1 || 1==5)
    println(Valorx)

    val valorY=(1==1 && 1==5)
    println("and: $valorY")

    val ValorMenoroigualque=(1<=2)
    println("menor que :$ValorMenoroigualque")

    val ValorMayorigualque =(2>=1)
    println("Mayor que: $ValorMayorigualque")


}