package Ejercicios

data class Estudiante(
    val nombre: String,
    val edad: Int,
    val notas: List<Double>
) {
    val promedio = "%.2f".format(calcularPromedio())

    fun calcularPromedio(): Double {
        return notas.average()
    }
}

fun List<Estudiante>.imprimirResultado(rendimiento: String){
    this.forEach {
        println("${it.nombre} $rendimiento con ${it.promedio}")
    }
}

private fun estudiantesAprobados(estudiantes: List<Estudiante>): List<Estudiante> {
    return estudiantes.filter {
        it.calcularPromedio() >= 3.0
    }
}

private fun analizarEstudiantes(
    estudiantes: List<Estudiante>,
    criterio: (Estudiante) -> Boolean
): List<Estudiante>{
    return estudiantes.filter {criterio(it)}
}

fun main() {
    val estudiantes = listOf(
        Estudiante(nombre = "Juan", edad = 40, notas = listOf(1.2, 2.3, 3.4)),
        Estudiante(nombre = "Carlos", edad = 22, notas = listOf(1.2, 2.3, 3.4)),
        Estudiante(nombre = "Pierre", edad = 30, notas = listOf(1.2, 2.3, 3.4)),
        Estudiante(nombre = "Laura", edad = 31, notas = listOf(1.2, 2.3, 3.4))
    )

    estudiantes.forEach { estudiante ->

        println("El promedio de ${estudiante.nombre} es de $estudiante.")
    }
    println("------------------------------------")
    println("Estudiantes aprobados:")
    estudiantesAprobados(estudiantes).imprimirResultado("aprobo")

    println("------------------------------")

    println("Estudiantes reprobados:")
    analizarEstudiantes(estudiantes){ estudiante ->
        estudiante.calcularPromedio() < 3.0
    }.imprimirResultado("reprobo")

    println("-------------------------------")

    println("Estudiantes destacados:")
    analizarEstudiantes(estudiantes){
            estudiante ->
        estudiante.calcularPromedio() > 4.5
    }.imprimirResultado("desalto")


}