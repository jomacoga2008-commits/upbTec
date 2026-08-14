package Errores

class Usuario(
    val nombre: String,
    val apellido: String,
)

fun main() {
    val numero = "abc".toInt()
    println(numero)

    // let
    var name : String? = "Juan"


    name?.let {
        println(it)
    }

    if ( name != null) {
        println(name)
    }

    val name2: String = "Juan"
    name2?.let {
        println(it)
    }

    val name3: String = "Juan"
    println(name3.length)
    println("Hola")
    println(name3.uppercase())

    // with
    with(name3) {
        println(length)
        println(uppercase())

    }

    // run
    val usuario = Usuario("Juan", "Rojas")
    val usuario2 = Usuario("Juan", "Rojas")

    val nombreCompleto: String = usuario.run {
        "$nombre $apellido"
    }
    val nombreCompleto2: CharArray = usuario2.run {
        "$nombre $apellido".toCharArray()
    }
    println(nombreCompleto)

    // apply
    val usuario3 = Usuario("Juan", "Rojas")
    usuario3.apply {
        val nombre = "Manuel"
        val apellido = "Reyes"
    }

    // also
    usuario3.also {
        // guardar logs
        println("Juan estuvo aqui")
    }

    val name4: String = "Juan"
    println(name4.length)
    println("HOLA")
    println(name4.uppercase())
}

