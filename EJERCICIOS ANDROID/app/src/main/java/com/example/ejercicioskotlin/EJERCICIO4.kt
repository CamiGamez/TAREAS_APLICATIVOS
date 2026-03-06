package com.example.ejercicioskotlin

class Song(
    val title: String,
    val artist: String,
    val yearPublished: Int,
    val playCount: Int
) {

    val isPopular: Boolean
        get() = playCount >= 1000

    fun printDescription() {
        println("$title, interpretada por $artist, se lanzó en $yearPublished")
    }
}

fun main() {

    val song1 = Song("Viva la Vida", "Coldplay", 2008, 5000)

    song1.printDescription()

    println("¿Es popular? ${if (song1.isPopular) "Sí" else "No"}")
}