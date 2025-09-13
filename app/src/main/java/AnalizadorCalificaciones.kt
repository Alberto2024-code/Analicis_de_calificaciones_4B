package  com.example.analicis_de_calificaciones

import kotlin.math.min

class AnalizadorCalificaciones
{

 var calificaciones = mutableListOf<Float>();

    fun Captura() {
        println("captura de calificaciones ");
        for (i in 1..7) {
            println("captura las calificaciones de ${i}");
            var x = readln().toFloat();

            calificaciones.add(x);
        }
    }

        fun calcularPromedio(): Float {
            return calificaciones.average().toFloat()
        }

        fun ContarAprobadas(): Int {
            var aprobadas: Int = 0
            for (cal in calificaciones) {
                if (cal >= 7) {
                    aprobadas++
                }
            }
            return aprobadas
        }

        fun contarReprobadas(): Int {

            var reprobadas: Int = 0
            for (cal in calificaciones) {
                if (cal >= 7) {
                    reprobadas++
                }
            }
            return reprobadas
        }

        fun obtenerCalificacionMaxima(): Float {
            var maximos = calificaciones[0]

            for (cal in calificaciones) {
                if (cal > maximos) {
                    maximos = cal
                }
            }
            return  maximos
        }
        fun obtenerCalificacionMinimas(): Float
        {

           var  minimos=  calificaciones[0]

           for(cal in calificaciones){
               if(cal < minimos){
                   minimos = cal
               }
           }
            return  minimos
        }


    }
