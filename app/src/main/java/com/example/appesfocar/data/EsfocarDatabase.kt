package com.example.appesfocar.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Usuario::class, Rubrica::class, Documento::class], version = 5, exportSchema = false)
abstract class EsfocarDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun rubricaDao(): RubricaDao
    abstract fun documentoDao(): DocumentoDao

    companion object {
        @Volatile
        private var INSTANCE: EsfocarDatabase? = null

        fun getDatabase(context: Context): EsfocarDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EsfocarDatabase::class.java,
                    "esfocar_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                            super.onCreate(db)
                            db.execSQL(
                                "INSERT OR REPLACE INTO usuarios (nombre, apellido, fechaNacimiento, correo, contrasena, rol, cuentaActiva, rut, pendienteSincronizar) " +
                                "VALUES ('Jefe', 'Instructor', '01/01/1980', 'admin@esfocar.cl', '123456', 'Admin', 1, '11111111-1', 0)"
                            )
                        }
                    })
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
