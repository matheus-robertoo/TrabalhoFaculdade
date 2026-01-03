package com.example.barberagenda.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabela_agendamentos")
data class Agendamento(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nomeCliente: String,
    val telefone: String,
    val dataHora: String,
    val servico: String,
    val observacao: String
)