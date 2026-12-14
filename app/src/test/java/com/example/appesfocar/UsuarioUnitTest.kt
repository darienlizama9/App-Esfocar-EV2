package com.example.appesfocar

import com.example.appesfocar.data.Usuario
import com.example.appesfocar.util.normalizarRut
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UsuarioUnitTest {

    fun validarBloqueoRutDuplicado(listaExistente: List<Usuario>, nuevoUsuario: Usuario): Boolean {
        val rutNuevoNorm = normalizarRut(nuevoUsuario.rut)
        val correoNuevoNorm = nuevoUsuario.correo.trim().lowercase()
        return listaExistente.any {
            (rutNuevoNorm.isNotBlank() && normalizarRut(it.rut) == rutNuevoNorm) ||
                    it.correo.trim().lowercase() == correoNuevoNorm
        }
    }

    @Test
    fun testDetectarRutDuplicado() {
        val usuariosEnBD = listOf(
            Usuario(id = 1, nombre = "Juan", apellido = "Pérez", fechaNacimiento = "01/01/2000", correo = "juan@esfocar.cl", contrasena = "123456", rut = "12345678-9")
        )
        val nuevoMismoRut = Usuario(id = 2, nombre = "Pedro", apellido = "Soto", fechaNacimiento = "02/02/2001", correo = "pedro@esfocar.cl", contrasena = "654321", rut = "12.345.678-9")
        val nuevoDistintoRut = Usuario(id = 3, nombre = "Maria", apellido = "Gomez", fechaNacimiento = "03/03/2002", correo = "maria@esfocar.cl", contrasena = "111111", rut = "98765432-1")

        assertTrue(validarBloqueoRutDuplicado(usuariosEnBD, nuevoMismoRut))
        assertFalse(validarBloqueoRutDuplicado(usuariosEnBD, nuevoDistintoRut))
    }

    @Test
    fun testDetectarCorreoDuplicado() {
        val usuariosEnBD = listOf(
            Usuario(id = 1, nombre = "Juan", apellido = "Pérez", fechaNacimiento = "01/01/2000", correo = "juan@esfocar.cl", contrasena = "123456", rut = "12345678-9")
        )
        val nuevoMismoCorreo = Usuario(id = 2, nombre = "Juan", apellido = "Pérez", fechaNacimiento = "01/01/2000", correo = "JUAN@esfocar.cl", contrasena = "123456", rut = "99999999-9")

        assertTrue(validarBloqueoRutDuplicado(usuariosEnBD, nuevoMismoCorreo))
    }
}
