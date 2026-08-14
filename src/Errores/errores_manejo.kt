package Errores

fun main() {
    var name: String? = "Juan"
    var notNullName: String = "Juan"

    // safe call
    println(name?.length) // retorna el null a la longitud del texto
    name = null
    println(name?.length) // retorna el null a la longitud del texto

    // Elves
    var notNullName2: String = name ?: "Juan"
    println(name?.length ?: 0)

    // not null assertion
    name = ""
    println(name!!.length)
}