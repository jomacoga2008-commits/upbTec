package Ejercicios

fun main() {
    // Tempersturs + simbolo
    println("Ingrese temperatura a convertir: ")
    val input = readln()
    val splitted = input.toCharArray()
    val symbol = splitted.last()

    var temperaturaText: String = ""

    // for (i =0; i<N; i++)
    for (i in 0 until splitted.lastIndex-1) {
        temperaturaText += splitted[i]
    }
    val temperatura: Int = temperaturaText.toInt()
    val ountput = when(symbol) {
        'C' -> "Resultado ${(temperatura * 9 / 5) + 32}F"
        'F' -> "Resultado ${(temperatura - 32) * (5 / 9)}C"
        else -> "El simbolo debe ser C o F"
    }
    println(ountput)

}