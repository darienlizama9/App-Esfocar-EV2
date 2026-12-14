package com.example.appesfocar

import com.example.appesfocar.data.Rubrica
import com.example.appesfocar.data.Usuario
import com.example.appesfocar.repository.ResultadoSync
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RepositoryUnitTest {

    @Test
    fun testResultadoSyncExitoServidor() = runTest {
        val usuario = Usuario(id = 1, nombre = "Test", apellido = "User", fechaNacimiento = "01/01/2000", correo = "test@esfocar.cl", contrasena = "123456", rut = "12345678-9")
        val resultado: ResultadoSync<Usuario> = ResultadoSync.ExitoServidor(usuario, "Guardado exitoso en Render/Neon")

        assertTrue(resultado is ResultadoSync.ExitoServidor)
        assertEquals("Guardado exitoso en Render/Neon", (resultado as ResultadoSync.ExitoServidor).mensaje)
        assertEquals("12345678-9", resultado.data.rut)
    }

    @Test
    fun testResultadoSyncGuardadoLocalOffline() = runTest {
        val rubrica = Rubrica(id = 1, titulo = "Evaluación Local", nota = 5.0, rutAlumno = "12345678-9")
        val resultado: ResultadoSync<Rubrica> = ResultadoSync.GuardadoLocalOffline(rubrica, "Modo Offline: Guardado en Room local")

        assertTrue(resultado is ResultadoSync.GuardadoLocalOffline)
        assertEquals("Modo Offline: Guardado en Room local", (resultado as ResultadoSync.GuardadoLocalOffline).mensaje)
        assertEquals(5.0, resultado.data.nota, 0.01)
    }

    @Test
    fun testResultadoSyncErrorDuplicado() = runTest {
        val resultado: ResultadoSync<Usuario> = ResultadoSync.Error("El RUT ya se encuentra registrado")

        assertTrue(resultado is ResultadoSync.Error)
        assertEquals("El RUT ya se encuentra registrado", (resultado as ResultadoSync.Error).mensaje)
    }
}
