package com.example.evaluacion1.modelo

class CuentaMesa {
    // Almacena los platos consumidos por mesa
    val items: MutableList<ItemMesa> = mutableListOf()

    // Controla si se aplica o no el recargo del 10%
    var aceptaPropina: Boolean = true

    // Funcion para agregar o actualizar un plato en la lista
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val itemExistente = items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (itemExistente != null) {
            itemExistente.cantidad = cantidad
        } else {
            items.add(ItemMesa(itemMenu, cantidad))
        }
    }

    // Calcula la suma de todos los subtotales
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    // Calcula el 10% opcional del total
    fun calcularPropina(): Int {
        return if (aceptaPropina) {
            (calcularTotalSinPropina() * 0.1).toInt()
        } else {
            0
        }
    }

    // Suma el total más la propina
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}