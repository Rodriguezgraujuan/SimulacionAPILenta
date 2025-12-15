package org.example

import kotlinx.coroutines.*

data class Usuario(val id: Int, val nombre: String)

suspend fun obtenerUsuario(): Usuario {
    delay(5000)
    return Usuario(1, "Carlos")
}

fun main() = runBlocking {
    println("📡 Llamando a la API...")
    val usuario = obtenerUsuario()
    println("👋 Usuario recibido: $usuario")
}
