package Ejercicios

fun mostrarFrutas(frutas: List<String>) {
    var numero = 1

    for (i in frutas.indices) {
        var repetida = false

        for (j in 0 until i) {
            if (frutas[i] == frutas[j]) {
                repetida = true
            }
        }

        if (!repetida) {
            println("$numero. ${frutas[i]}")
            numero++
        }
    }
}

fun contarFruta(frutas: List<String>, opcion: Int) {
    var numero = 1
    var frutaElegida = ""

    for (i in frutas.indices) {
        var repetida = false

        for (j in 0 until i) {
            if (frutas[i] == frutas[j]) {
                repetida = true
            }
        }

        if (!repetida) {

            when (numero) {
                opcion -> frutaElegida = frutas[i]
            }

            numero++
        }
    }

    var cantidad = 0

    for (fruta in frutas) {
        if (fruta == frutaElegida) {
            cantidad++
        }
    }

    if (frutaElegida != "") {
        println("La fruta llamada $frutaElegida se encuentra $cantidad veces en la lista.")
    } else {
        println("Número no válido.")
    }
}

fun main() {
    val frutas = mutableListOf<String>()

    println("Ingrese 10 frutas:")

    for (i in 1..10) {
        print("Fruta $i: ")
        val fruta = readln().lowercase()
        frutas.add(fruta)
    }

    println("\nLISTA DE FRUTAS SIN REPETIR")
    mostrarFrutas(frutas)

    println()
    print("Ingrese el número de la fruta que desea consultar: ")
    val opcion = readln().toInt()

    contarFruta(frutas, opcion)
}