package com.example.barberagenda

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.barberagenda.ui.AgendamentoAdapter
import com.example.barberagenda.viewmodel.MainViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: AgendamentoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        adapter = AgendamentoAdapter { agendamento ->
            viewModel.deletarAgendamento(agendamento)
            Toast.makeText(this, "Agendamento removido", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.todosAgendamentos.observe(this) { lista -> adapter.atualizarLista(lista) }

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener { abrirDialogoCadastro() }
    }

    private fun abrirDialogoCadastro() {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_add, null)
        AlertDialog.Builder(this)
            .setView(view)
            .setTitle("Novo Agendamento")
            .setPositiveButton("Salvar") { _, _ ->
                val nome = view.findViewById<EditText>(R.id.etNome).text.toString()
                val fone = view.findViewById<EditText>(R.id.etFone).text.toString()
                val data = view.findViewById<EditText>(R.id.etData).text.toString()
                val servico = view.findViewById<EditText>(R.id.etServico).text.toString()
                if(nome.isNotEmpty()) viewModel.adicionarAgendamento(nome, fone, data, servico, "...")
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}