package Ejercicios

fun main() {
    var edad = readln().toInt()

    if (edad >= 0 && edad <= 12){
        println("niño")
    }
    if (edad >= 13 && edad <= 17){
        println("adolescente")
    }
    if (edad >= 18 && edad <= 59) {
        println("adulto")
    }
    if (edad >= 60) {
        println("adulto mayor")
    }
}