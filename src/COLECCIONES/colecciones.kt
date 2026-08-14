package COLECCIONES

import kotlin.collections.iterator

fun main() {
    // LISTA
    val myLista: List<Int> = listOf(1,2,3)
    val myLista1 = listOf<Int>(1,2,3)
    val myLista2 = listOf(1,2,3)
    val myLista3 = mutableListOf<Int>(1,2,3)
    myLista3.add(4)
    val myLista4 = mutableListOf<Int>()
    myLista4.add(1)
    myLista4.add(2)
    myLista4.add(3)
    myLista[0] //1
    myLista.first() //1

    // SET
    val mySet: Set<Int> = setOf(1,2,3)
    val mySet2 = setOf<Int>(1,2,3)
    val mySet3 = setOf(1,2,3)
    val mySet4 = mutableSetOf(1,2,3)

    //MAP
    val myMap: Map<String, Int> = mapOf(
        "first" to 1,
        "seconf" to 2,
        "rhird" to 3
    )

   // FILTER
    //val pairs = number.filter { it.contains(other = "0")}


    // CICLOS

    //for
    // intera indises
    for (i in 0..myLista.size-1){
        println(mySet.elementAt(index = i))
    }
    // intera elementos
    for (number in myMap) {
        println(number)
    }
    myLista.forEach { number ->
        println("el elemento $number")
    }
    myMap.forEach { key, number  ->
        println("el elemento $number con llave $key")
    }

    //while
    var nombre = 0
    while (nombre < 3){
        nombre++
        println(nombre)
    }
    //do while
    do {
        nombre++
        println(nombre)
    }while (true)


    convercionColeccionToStreing(myLista)
    convercionColeccionToStreing(lista= myLista)




}

fun convercionColeccionToStreing(lista: List<Int>): List<String> {
    return lista.map { "$it"}
}