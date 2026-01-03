package com.example.barberagenda.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.barberagenda.data.AppDatabase
import com.example.barberagenda.model.Agendamento
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).agendamentoDao()
    val todosAgendamentos: LiveData<List<Agendamento>> = dao.listarTodos().asLiveData()

    fun adicionarAgendamento(nome: String, fone: String, data: String, servico: String, obs: String) {
        viewModelScope.launch {
            val novo = Agendamento(nomeCliente = nome, telefone = fone, dataHora = data, servico = servico, observacao = obs)
            dao.inserir(novo)
        }
    }

    fun deletarAgendamento(agendamento: Agendamento) {
        viewModelScope.launch { dao.deletar(agendamento) }
    }
}