package Ejercicios

// BEICULOS CLASES

enum class EstadoVeiculo{
    APAGADO,
    ENCENDIDO,
    EN_MOVIMIENTO,
}

interface Conducible {
    fun conducir()
}

class Vehiculo(
    val marca: String,
    val velocidadMaxima: Int,
    private var estado: EstadoVeiculo = EstadoVeiculo.APAGADO,
): Conducible {
    fun encender(){
        println("El veiculo de marca: $marca esta encendido")
        estado = EstadoVeiculo.ENCENDIDO
    }

    fun mostrarInfo(){
        println("El vehiculo de marca $marca tiene una velocidad maxima de $velocidadMaxima km/h y esta en un estado $estado")
    }

    override fun conducir() {
        if(estado == EstadoVeiculo.ENCENDIDO){
            println("El vehiculo de marca $marca eta en movimineto")
            estado = EstadoVeiculo.EN_MOVIMIENTO
        } else {
            println("El vehiculo de marca $marca no se puede condusir por que esta apagado")
        }
    }
}

fun main() {
    val bmw = Vehiculo("BMW", 280)
    val chevrolet = Vehiculo("Chevrolet", 180)
    val mazda = Vehiculo("Mazda", 220)
    val vehiculos = listOf(bmw, chevrolet, mazda)

    // Mostrar INFO
    mostrarInfoVehiculos(vehiculos)

    // Encender Vehiculos
    bmw.encender()
    chevrolet.encender()

    // Mostrar INFO
    mostrarInfoVehiculos(vehiculos)

    // Conducir
    bmw.conducir()
    chevrolet.conducir()
    mazda.conducir()

    // Mostrar INFO
    mostrarInfoVehiculos(vehiculos)
}


private fun mostrarInfoVehiculos(vehiculos: List<Vehiculo>) {
    println("------------------------------------------------------------------------")
    vehiculos.forEach { vehiculo ->
        vehiculo.mostrarInfo()
    }
    println("------------------------------------------------------------------------ \n")

}