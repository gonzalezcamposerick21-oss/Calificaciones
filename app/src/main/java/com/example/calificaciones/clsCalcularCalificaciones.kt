package com.example.calificaciones

class clsCalcularCalificaciones {
    var calificaciones = mutableListOf<Float>()

    fun AnadirCalif(calificacion: Float) {
        calificaciones.add(calificacion)
    }


    fun Mostrar() {
        println("Las calificaciones capturadas son:")

        for (i in 1..calificaciones.size) {
            println("La calificacion numero ${i} es :${calificaciones[i - 1]}")
        }
    }
    fun ContadorReprobadas(){
        var reprobadas: Int=0
        for(i in calificaciones){
            if(i<7.0F){
                reprobadas++
            }
        }
        println("El numero de calificaciones reprobadas es : ${reprobadas}")
    }
    fun ContadorAprobadas(){
        var aprobadas: Int=0
        for(i in calificaciones){
            if(i>=7.0F){
                aprobadas++
            }
        }
        println("El numero de calificaciones aprobadas es : ${aprobadas}")
    }
    fun ObtenerPromedio(){
        var calif=calificaciones.average()
        var calificacion=String.format("%.2f",calif)
        println("El promedio de las calificaciones es : ${calificacion}")
    }

    fun CalifMaxima(){
        var maxima=calificaciones.maxOrNull()
        println("La calificacion maxima es : ${maxima}")

    }
    fun ObtenerCalfMinima(){
        var minima=calificaciones.minOrNull()
        println("La calificacion minima es : ${minima}")
    }
}
