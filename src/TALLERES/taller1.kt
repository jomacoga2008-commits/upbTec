package TALLERES

// VEHICULOS CLASES

enum class EstadoVehiculo {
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
    private var estado: EstadoVehiculo = EstadoVehiculo.APAGADO,
    private var velocidadActual: Int = 0
) : Conducible {

    fun encender() {
        println("El vehículo de marca $marca está encendido.")
        estado = EstadoVehiculo.ENCENDIDO
    }

    fun apagar() {
        if (estado == EstadoVehiculo.EN_MOVIMIENTO) {
            println("No se puede apagar el vehículo porque está en movimiento.")
        } else {
            estado = EstadoVehiculo.APAGADO
            velocidadActual = 0
            println("El vehículo de marca $marca ha sido apagado.")
        }
    }

    fun mostrarInfo() {
        println(
            "Marca: $marca | Velocidad máxima: $velocidadMaxima km/h | " +
                    "Velocidad actual: $velocidadActual km/h | Estado: $estado"
        )
    }

    override fun conducir() {
        if (estado == EstadoVehiculo.ENCENDIDO) {
            estado = EstadoVehiculo.EN_MOVIMIENTO
            println("El vehículo de marca $marca está en movimiento.")
        } else {
            println("El vehículo de marca $marca no puede ponerse en movimiento porque está apagado.")
        }
    }

    fun cambiarVelocidad(nuevaVelocidad: Int) {

        if (estado == EstadoVehiculo.EN_MOVIMIENTO) {

            if (nuevaVelocidad <= velocidadMaxima) {

                velocidadActual = nuevaVelocidad
                println("La velocidad del vehículo $marca ahora es de $velocidadActual km/h.")

            } else {

                println("No se puede superar la velocidad máxima de $velocidadMaxima km/h.")

            }

        } else {

            println("El vehículo $marca no puede cambiar la velocidad porque no está en movimiento.")

        }
    }
}

fun main() {

    val bmw = Vehiculo("BMW", 280)
    val chevrolet = Vehiculo("Chevrolet", 180)
    val mazda = Vehiculo("Mazda", 220)

    val vehiculos = listOf(bmw, chevrolet, mazda)

    mostrarInfoVehiculos(vehiculos)

    bmw.encender()
    chevrolet.encender()

    mostrarInfoVehiculos(vehiculos)

    bmw.conducir()
    chevrolet.conducir()
    mazda.conducir()

    println("----------------------------------")

    bmw.cambiarVelocidad(150)
    chevrolet.cambiarVelocidad(100) // Supera la velocidad máxima
    mazda.cambiarVelocidad(100)     // Está apagado

    println("----------------------------------")

    bmw.apagar()        // No puede porque está en movimiento
    chevrolet.apagar()  // No puede porque está en movimiento

    mostrarInfoVehiculos(vehiculos)
}

private fun mostrarInfoVehiculos(vehiculos: List<Vehiculo>) {
    println("---------------------------------------------------------------")

    vehiculos.forEach {
        it.mostrarInfo()
    }

    println("---------------------------------------------------------------\n")
}