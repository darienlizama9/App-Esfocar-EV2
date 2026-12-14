package com.example.appesfocar

import com.example.appesfocar.data.Rubrica
import com.example.appesfocar.network.EvaluacionAlumnoDto
import com.example.appesfocar.network.PlantillaRubricaDto
import com.example.appesfocar.network.toEvaluacionAlumnoDto
import com.example.appesfocar.network.toRubrica
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RubricaUnitTest {

    @Test
    fun testEvaluacionRubricaCreadaMapping() {
        val dto = EvaluacionAlumnoDto(
            id = 10L,
            plantillaRubricaId = 5L,
            tituloRubrica = "Orden Cerrado",
            nombreAlumno = "Juan",
            apellidoAlumno = "Pérez",
            rutAlumno = "12.345.678-9",
            puntaje1 = 4.0,
            puntaje2 = 4.0,
            puntaje3 = 3.0,
            puntaje4 = 4.0,
            feedbackDocente = "Excelente desempeño",
            notaFinal = 6.62,
            estado = "APROBADO"
        )

        val rubricaEntity = dto.toRubrica()
        assertEquals("12345678-9", rubricaEntity.rutAlumno)
        assertEquals(6.62, rubricaEntity.notaFinal, 0.01)
        assertEquals("APROBADO", rubricaEntity.estado)
        assertEquals(5L, rubricaEntity.plantillaRubricaId)

        val dtoReconvertido = rubricaEntity.toEvaluacionAlumnoDto()
        assertEquals("12345678-9", dtoReconvertido.rutAlumno)
        assertEquals(6.62, dtoReconvertido.notaFinal ?: 0.0, 0.01)
    }

    @Test
    fun testEvaluacionRubricaPdfMappingPreservaNotaValida() {
        val notaManual = 5.8
        val rubricaPdf = Rubrica(
            id = 1,
            titulo = "Evaluación PDF (Pauta_Táctica.pdf) - Mario Silva",
            tipo = "PDF: Pauta_Táctica.pdf",
            nota = notaManual,
            feedback = "Pauta adjunta revisada correctamente",
            rutAlumno = "98765432-1",
            nombreAlumno = "Mario",
            apellidoAlumno = "Silva",
            tituloRubrica = "Rúbrica PDF: Pauta_Táctica.pdf",
            notaFinal = notaManual,
            estado = "APROBADO",
            feedbackDocente = "Pauta adjunta revisada correctamente",
            rutaPdfRubrica = "content://com.android.providers.downloads.documents/10",
            nombrePdfRubrica = "Pauta_Táctica.pdf",
            puntaje1 = notaManual,
            puntaje2 = notaManual,
            puntaje3 = notaManual,
            puntaje4 = notaManual
        )

        val dto = rubricaPdf.toEvaluacionAlumnoDto()
        assertEquals("Pauta_Táctica.pdf", dto.nombrePdfRubrica)
        assertEquals("98765432-1", dto.rutAlumno)
        assertEquals(5.8, dto.notaFinal ?: 0.0, 0.01)
        assertEquals(5.8, dto.puntaje1, 0.01)
        assertTrue(dto.rutaPdfRubrica.contains("content://"))

        val rubricaDevuelta = dto.toRubrica()
        assertEquals(5.8, rubricaDevuelta.notaFinal, 0.01)
        assertEquals(5.8, rubricaDevuelta.nota, 0.01)
    }

    @Test
    fun testPlantillaRubricaDtoDefaults() {
        val plantillaDto = PlantillaRubricaDto(
            id = 1L,
            titulo = "Rúbrica Táctica",
            tipo = "Individual",
            criterio1Nombre = "1. Técnica",
            criterio2Nombre = "2. Procedimiento",
            criterio3Nombre = "3. Seguridad",
            criterio4Nombre = "4. Comunicación",
            puntajeMaximo = 16.0
        )
        assertEquals(16.0, plantillaDto.puntajeMaximo, 0.01)
        assertEquals("1. Técnica", plantillaDto.criterio1Nombre)
    }
}
