import com.example.analicis_de_calificaciones.AnalizadorCalificaciones
import com.example.analicis_de_calificaciones.cls_mutablesArrays
import com.example.analicis_de_calificaciones.tda_Triangulo2

fun main() {
    /*val dato:datos= datos();
    val arreglo:arrays= arrays()
    var n1: Int
    var n2: Int
    println("Hola 4B...");
    //dato.ejemplo1()
    //dato.EntradasSalidas()
    //capturando el valor 1
    /*println("Captura el valor 1")
    n1=readln().toInt()
    println("Captura el valor 2")
    n2=readln().toInt()
    println("El resultado de la suma es : ${dato.suma(n1,n2)}")
*/
    arreglo.ejemplo()

     arreglo.ejemplo()

    //ejemmplo de un commit*/
    val objeto = cls_mutablesArrays();
    val analisis = AnalizadorCalificaciones();
    // val tiangulo = tda_Triangulo2(5F, 4F, 5F);
    analisis.Captura();
    objeto.Imprimir();
    // println("El area del triangulo es : ${tiangulo.area()}");
    println("el promedio es : ${analisis.calcularPromedio()} ");
    println("las materias aprobadas  ${analisis.ContarAprobadas()} ");
    println("las materias reprobadas son ${analisis.contarReprobadas()}");
    println("las materia mas alta es de : ${analisis.obtenerCalificacionMaxima()}");
    println("las materia mas baja es de : ${analisis.obtenerCalificacionMinimas()}");
}



