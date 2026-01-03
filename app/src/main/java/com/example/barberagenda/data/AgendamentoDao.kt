package com.example.barberagenda.data

import androidx.room.Dao
import com.example.barberagenda.model.Agendamento
import kotlinx.coroutines.flow.Flow
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AgendamentoDao {
    @Query("SELECT * FROM tabela_agendamentos ORDER BY id DESC")
    fun listarTodos(): Flow<List<Agendamento>>

    @Insert
    suspend fun inserir(agendamento: Agendamento)

    @Delete
    suspend fun deletar(agendamento: Agendamento)
}