package Ejercicios

fun main(){
    println("Digite el primer numero:")
    val num1 : Int = readln().toInt()
    println("Digite el segunedo numero:")
    val num2 : Int = readln().toInt()
    println("Digite la operacion a realizar  (+, -, *, /):")
    val operasion : Char = readln().first()

    var result: Int = 0

    when(operasion){
        '+' -> result = num1 + num2
        '-' -> result = num1 - num2
        '*' -> result = num1 * num2
        '/' -> {
            if(num2 == 0){
                println("ERROR: no se puede dividir por 0!")
            } else {
                num1 / num2
            }
        }
    }



    if (operasion == '+') {
        result = num1 + num2
    }
    if (operasion == '-') {
        result = num1 - num2
    }
    if (operasion == '*') {
        result = num1 * num2
    }
    if (operasion == '/') {
        if(num2 == 0){
            println("ERROR: no se puede dividir por 0!")
        }
        result = num1 / num2
    }

    println("El resultado de la operacion $num1 $operasion $num2 = $result")

}