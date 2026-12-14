package com.example.appesfocar.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface UsuarioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun registrarUsuario(usuario: Usuario)

    @Query("SELECT * FROM usuarios WHERE correo = :correo AND contrasena = :contrasena LIMIT 1")
    suspend fun iniciarSesion(correo: String, contrasena: String): Usuario?

    @Query("SELECT * FROM usuarios WHERE cuentaActiva = 0")
    suspend fun obtenerUsuariosPendientes(): List<Usuario>

    @Query("SELECT * FROM usuarios WHERE pendienteSincronizar = 1")
    suspend fun obtenerUsuariosPendientesSincronizar(): List<Usuario>

    @Query("UPDATE usuarios SET pendienteSincronizar = 0 WHERE id = :id")
    suspend fun marcarUsuarioComoSincronizado(id: Int)

    @Query("SELECT * FROM usuarios")
    suspend fun obtenerTodosLosUsuarios(): List<Usuario>

    @Update
    suspend fun actualizarUsuario(usuario: Usuario)

    @Query("SELECT * FROM usuarios WHERE correo = :correo LIMIT 1")
    suspend fun obtenerUsuarioPorCorreo(correo: String): Usuario?

    @Query("SELECT * FROM usuarios WHERE rut = :rut LIMIT 1")
    suspend fun obtenerUsuarioPorRut(rut: String): Usuario?

    @Delete
    suspend fun eliminarUsuario(usuario: Usuario)
}
