package TALLERES

data class Producto(
    val nombre: String,
    val categoria: String,
    val precio: Double,
    val stock: Int
)

fun productosDisponibles(productos: List<Producto>): List<Producto> {
    return productos.filter { it.stock > 0 }
}

fun productosCostosos(productos: List<Producto>): List<Producto> {
    return productos.filter { it.precio > 100000 }
}

fun buscarProductos(
    productos: List<Producto>,
    criterio: (Producto) -> Boolean
): List<Producto> {
    return productos.filter(criterio)
}

fun main() {

    val productos = listOf(
        Producto("Laptop", "Tecnologia", 2500000.0, 5),
        Producto("Mouse", "Tecnologia", 80000.0, 0),
        Producto("Camiseta", "Ropa", 60000.0, 10),
        Producto("Celular", "Tecnologia", 1500000.0, 3),
        Producto("Pantalon", "Ropa", 15000.0, 7)
    )

    val disponibles = productosDisponibles(productos)
    println("------------------------------------------------------------------------------------")
    println("Productos disponibles:")
    println(disponibles)

    val costosos = productosCostosos(productos)
    println("------------------------------------------------------------------------------------")
    println("Productos costosos:")
    println(costosos)

    val tecnologia = buscarProductos(productos) {
        it.categoria == "Tecnologia"
    }

    val ropa = buscarProductos(productos)  {
        it.categoria == "Ropa"
    }

    println("------------------------------------------------------------------------------------")
    println("Productos de tecnologia:")
    println(tecnologia)

    println("------------------------------------------------------------------------------------")
    println("Productos de bestir")
    println(ropa)

}