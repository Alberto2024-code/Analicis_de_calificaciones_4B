package com.example.analicis_de_calificaciones

class cls_mutablesArrays {

    var Calificaciones=mutableListOf<Float>()
    var productos=mutableListOf<cls_producto>()

  /*  fun Captura(){
        println("Ejemplo de una data class")
        productos.add(cls_producto("Galletas",20.00F))
        println("Captura las Calificaciones...")

        for (i in 1..7){
            println("Captura la calificacion ${i}")
            val x=readln().toFloat()
            Calificaciones.add(x)
            //Calificaciones.add(readln().toFloat())
        }
    }

   */
    fun Imprimir(){
        println("Las calificaciones capturadas son...")
        for (i in 1 .. Calificaciones.size){
            println("La calificacion num ${i} es ${Calificaciones[i-1]}")
        }
    }
}