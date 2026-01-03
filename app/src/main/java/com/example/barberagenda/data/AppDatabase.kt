package com.example.barberagenda.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.barberagenda.model.Agendamento

@Database(entities = [Agendamento::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun agendamentoDao(): AgendamentoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "barber_agenda_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}