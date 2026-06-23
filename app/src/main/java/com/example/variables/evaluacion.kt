package com.example.variables
/**
 * Project: evaluacion
 * From: com.example.evaluacion
 * Created by: ignaciohernandez
 * On: 6/23/2026
 * All rights reserved: 2026
 */
val nombres = mutableListOf<String>()
val puntos = mutableListOf<Int>()
val categoria = arrayOf("novato", "competidor", "experto", "leyenda")

fun main() {
    var continuar = true

    while (continuar) {
        print("""
            1. regsistrar participante
            2. registrar puntos
            3. consultar participanter
            4. mostrar estadísticas
            5. finalizar programa
            elige una opción: 
        """.trimIndent())

        val opcion = readlnOrNull()

        when (opcion) {
            "1" -> registrarParticipante()
            "2" -> registrarPuntos()
            "3" -> consultarParticipante()
            "4" -> mostrarEstadisticas()
            "5" -> {
                println("cerrando sistema")
                continuar = false
            }
            else -> println("opción no valida.")
        }
    }
}
fun registrarParticipante() {
    print("nombre del participante:")
    val nombre = readlnOrNull()?.trim() ?: ""

    if (nombre.isEmpty()) {
        println("el nombre no puede estar vacio.")
    } else if (nombres.contains(nombre)) {
        println("este participante ya esta registrado.")
    } else {
        nombres.add(nombre)
        puntos.add(0)
        println("participante registrado")
    }
}

fun registrarPuntos() {
    print("nombre del participante: ")
    val nombre = readlnOrNull()
    val indice = nombres.indexOf(nombre)

    if (indice != -1) {
        print("puntos a sumar: ")
        val puntosNuevos = readlnOrNull()?.toIntOrNull()

        if (puntosNuevos != null && puntosNuevos > 0) {
            puntos[indice] += puntosNuevos
            println("puntos registrados correctamente. Total: ${puntos[indice]}")
        } else {
            println("los puntos deben ser mayor a cero")
        }
    } else {
        println("participante no encontrado")
    }
}

fun obtenerCategoria(pts: Int): String {
    return when {
        pts >= 1000 -> categoria[3]
        pts >= 500 -> categoria[2]
        pts >= 200 -> categoria[1]
        else -> categoria[0]
    }
}

fun consultarParticipante() {
    print("nombre del participante: ")
    val nombre = readlnOrNull()
    val indice = nombres.indexOf(nombre)

    if (indice != -1) {
        val puntosActuales = puntos[indice]
        println("""
            
            --- datos del participante ---
            nombre: ${nombres[indice]}
            Puntos: $puntosActuales
            categoría: ${obtenerCategoria(puntosActuales)}
        """.trimIndent())
    } else {
        println("participante no encontrado.")
    }
}
fun mostrarEstadisticas() {
    if (nombres.isEmpty()) {
        println("no hay participantes")
        return
    }

    val totalParticipantes = nombres.size
    var totalPuntos = 0

    for (p in puntos) {
        totalPuntos += p
    }

    val promedio = totalPuntos.toDouble() / totalParticipantes

    var maxPuntos = -1
    var minPuntos = Int.MAX_VALUE
    var indiceMayor = 0
    var indiceMenor = 0

    for (i in puntos.indices) {
        if (puntos[i] > maxPuntos) {
            maxPuntos = puntos[i]
            indiceMayor = i
        }
        if (puntos[i] < minPuntos) {
            minPuntos = puntos[i]
            indiceMenor = i
        }
    }
    println("""
        
        === estadisticas ===
        cantidad de participantes: $totalParticipantes
        total de puntos: $totalPuntos
        promedio de puntos: $promedio
        mayor puntuación: ${nombres[indiceMayor]} ($maxPuntos pts)
        menor puntuación: ${nombres[indiceMenor]} ($minPuntos pts)
    """.trimIndent())

    var novatos = 0
    var competidores = 0
    var expertos = 0
    var leyendas = 0

    for (p in puntos) {
        when (obtenerCategoria(p)) {
            categoria[0] -> novatos++
            categoria[1] -> competidores++
            categoria[2] -> expertos++
            categoria[3] -> leyendas++
        }
    }
    println("""
        
        --- participantes por categoría ---
        ${categoria[3]}: $leyendas
        ${categoria[2]}: $expertos
        ${categoria[1]}: $competidores
        ${categoria[0]}: $novatos
    """.trimIndent())
        }