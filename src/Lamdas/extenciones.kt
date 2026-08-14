package Lamdas

class Moto(
    val marca: String,
    val placa: String,
)

fun Moto.Info(){
    println("La moto de placa ${this.placa} y marca ${this.marca}")
}
fun String.saludar(edad: Int){
    println("Hola $this de $edad años, tu nombre contiene ${this.length}  caracteres")
}
fun String.saludoSeguro(){
    this?.let{
        println("Hola $this, tu nombre contiene ${this.length}  caracteres")
    } ?: println("no te puedo saludar por que ni nombre te cargas crack")
}

fun main() {
    val nombre = "Juan"
    nombre.saludar(40)
    nombre.saludoSeguro()

    val nombre2: String? = null
    nombre2?.saludar(40)
    nombre2?.saludoSeguro()
}