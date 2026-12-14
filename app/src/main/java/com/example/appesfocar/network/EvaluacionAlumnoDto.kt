package com.example.appesfocar.network

import com.example.appesfocar.data.Rubrica
import com.example.appesfocar.util.normalizarRut

data class EvaluacionAlumnoDto(
    val id: Long? = null,
    val plantillaRubricaId: Long? = null,
    val tituloRubrica: String = "",
    val nombreAlumno: String = "",
    val apellidoAlumno: String = "",
    val rutAlumno: String = "",
    val puntaje1: Double = 0.0,
    val puntaje2: Double = 0.0,
    val puntaje3: Double = 0.0,
    val puntaje4: Double = 0.0,
    val feedbackDocente: String = "",
    val notaFinal: Double? = null,
    val estado: String? = null,
    val rutaPdfRubrica: String = "",
    val nombrePdfRubrica: String = ""
)

fun EvaluacionAlumnoDto.toRubrica(): Rubrica {
    val notaCalc = when {
        this.notaFinal != null && this.notaFinal > 0.0 -> this.notaFinal
        (this.puntaje1 + this.puntaje2 + this.puntaje3 + this.puntaje4) > 0.0 -> (this.puntaje1 + this.puntaje2 + this.puntaje3 + this.puntaje4) / 4.0
        else -> 1.0
    }
    val estadoCalc = this.estado ?: if (notaCalc >= 4.0) "APROBADO" else "REPROBADO"
    val rutNorm = normalizarRut(this.rutAlumno)
    val p1 = if (this.puntaje1 > 0.0) this.puntaje1 else notaCalc
    val p2 = if (this.puntaje2 > 0.0) this.puntaje2 else notaCalc
    val p3 = if (this.puntaje3 > 0.0) this.puntaje3 else notaCalc
    val p4 = if (this.puntaje4 > 0.0) this.puntaje4 else notaCalc

    return Rubrica(
        id = this.id?.toInt() ?: 0,
        titulo = "Evaluación Alumno: ${this.nombreAlumno} ${this.apellidoAlumno}",
        tipo = if (this.nombrePdfRubrica.isNotBlank()) "PDF: ${this.nombrePdfRubrica}" else "RUT: $rutNorm",
        nota = notaCalc,
        feedback = this.feedbackDocente,
        rutAlumno = rutNorm,
        nombreAlumno = this.nombreAlumno,
        apellidoAlumno = this.apellidoAlumno,
        tituloRubrica = if (this.tituloRubrica.isNotBlank()) this.tituloRubrica else "Evaluación Práctica ESFOCAR",
        notaFinal = notaCalc,
        estado = estadoCalc,
        feedbackDocente = this.feedbackDocente,
        plantillaRubricaId = this.plantillaRubricaId,
        puntaje1 = p1,
        puntaje2 = p2,
        puntaje3 = p3,
        puntaje4 = p4,
        rutaPdfRubrica = this.rutaPdfRubrica,
        nombrePdfRubrica = this.nombrePdfRubrica
    )
}

fun Rubrica.toEvaluacionAlumnoDto(): EvaluacionAlumnoDto {
    val notaCalc = if (this.notaFinal > 0.0) this.notaFinal else if (this.nota > 0.0) this.nota else 1.0
    val estadoCalc = if (this.estado.isNotBlank()) this.estado else if (notaCalc >= 4.0) "APROBADO" else "REPROBADO"
    val rutNorm = normalizarRut(this.rutAlumno)
    val p1 = if (this.puntaje1 > 0.0) this.puntaje1 else notaCalc
    val p2 = if (this.puntaje2 > 0.0) this.puntaje2 else notaCalc
    val p3 = if (this.puntaje3 > 0.0) this.puntaje3 else notaCalc
    val p4 = if (this.puntaje4 > 0.0) this.puntaje4 else notaCalc

    return EvaluacionAlumnoDto(
        id = if (this.id > 0) this.id.toLong() else null,
        plantillaRubricaId = this.plantillaRubricaId,
        tituloRubrica = if (this.tituloRubrica.isNotBlank()) this.tituloRubrica else this.titulo,
        nombreAlumno = this.nombreAlumno,
        apellidoAlumno = this.apellidoAlumno,
        rutAlumno = rutNorm,
        puntaje1 = p1,
        puntaje2 = p2,
        puntaje3 = p3,
        puntaje4 = p4,
        feedbackDocente = if (this.feedbackDocente.isNotBlank()) this.feedbackDocente else this.feedback,
        notaFinal = notaCalc,
        estado = estadoCalc,
        rutaPdfRubrica = this.rutaPdfRubrica,
        nombrePdfRubrica = this.nombrePdfRubrica
    )
}
