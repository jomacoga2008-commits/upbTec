package Lamdas

fun main (){
    val suma = operar(10, 5) {
        a,b -> a+b
    }
    val resta = operar(10, 5) {
            a,b -> a-b
    }
    val multi = operar(10, 5) {
            a,b -> a*b
    }
    val divi = operar(10, 5) {
            a,b -> a/b
    }
}

fun operar(
    a: Int,
    b: Int,
    operacion: (Int, Int) -> Int,
): Int {
    return operacion(a,b)
}

fun retornarOperacion(
    a: Int,
    b: Int,
    ): (Int, Int) -> Int{
    return { a: Int, b: Int -> a*b}
}

