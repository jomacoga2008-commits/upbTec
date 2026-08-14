package ProOAObjetos
/*                 PROGRAMACION ORIENTADA A OBJETOS
CONTRUCTORES:
PRIMARO
class Persona {
     val nombre: String


PROPIEDADES
Las prpiedades almacenan la infprmacion de un objeto


MODIFICADIRES
 */

open class Persona (
    val nombre: String,
    var edad: Int,
    var cedula: Int,
) {
    fun saludar() {
        println("Hola soy $nombre, tengo $edad años y mi cedula es $cedula")

    }

//    private fun obtenerID(): String {
//        return cedula
//    }
}

class Estudiante(
    val nombreEstudiante: String,
    val edadEstudiante: Int,
    val cedulaEstudiante: String,
    private val semestre: Int,
) //Persona(nombreEstudiante, edadEstudiante, cedulaEstudiante){

//}

//fun main () {
//    val persona = Persona("Juan", 5, "")
//    persona.edad = 20 // usuario el setter que creo Kotlin
//    //persona.cedula =
//    println(persona.cedula) // usuario el getter que creo Kotlin
//}