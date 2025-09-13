package com.example.calificaciones

fun main ()
{

    val calif = clsCalcularCalificaciones()

    println("Captura las calificaciones...")
    for(i in 1..7){
        println("Captura la calificación  ${i}"+": ")
        val calificacion=readln().toFloat()
        calif.AnadirCalif(calificacion)
    }

    calif.Mostrar()
    println("PROMEDIO: ")
    calif.ObtenerPromedio()

    println("REPROBADAS: ")
    calif.ContadorReprobadas()
    println("APROBADAS: ")
    calif.ContadorAprobadas()
    println("CALIFICACION MAXIMA: ")
    calif.CalifMaxima()
    println("CALIFICACION MINIMA: ")
    calif.ObtenerCalfMinima()



}