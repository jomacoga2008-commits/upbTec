package Lamdas

fun <T> obtenerPrimerElemento(lista: List<T>): T {
    return lista.first()
}

fun main(){
    val nombres = listOf("Juan", "Manuel")
    val numeros = listOf(1,2,3,4,5)

    val primerNombre = obtenerPrimerElemento(nombres)
    val primerNumero = obtenerPrimerElemento(numeros)
}