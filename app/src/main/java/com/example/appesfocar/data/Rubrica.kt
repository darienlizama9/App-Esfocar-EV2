package com.example.appesfocar.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rubricas")
data class Rubrica(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String = "",
    val tipo: String = "",
    val nota: Double = 0.0,
    val feedback: String = "",
    val rutAlumno: String = "",
    val nombreAlumno: String = "",
    val apellidoAlumno: String = "",
    val tituloRubrica: String = "",
    val notaFinal: Double = 0.0,
    val estado: String = "",
    val feedbackDocente: String = "",
    val plantillaRubricaId: Long? = null,
    val puntaje1: Double = 0.0,
    val puntaje2: Double = 0.0,
    val puntaje3: Double = 0.0,
    val puntaje4: Double = 0.0,
    val rutaPdfRubrica: String = "",
    val nombrePdfRubrica: String = ""
)
