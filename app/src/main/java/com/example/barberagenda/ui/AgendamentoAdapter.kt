package com.example.barberagenda.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.barberagenda.R
import com.example.barberagenda.model.Agendamento

class AgendamentoAdapter(private val onItemClick: (Agendamento) -> Unit) : RecyclerView.Adapter<AgendamentoAdapter.ViewHolder>() {
    private var lista = emptyList<Agendamento>()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtData: TextView = view.findViewById(R.id.txtDataHora)
        val txtNome: TextView = view.findViewById(R.id.txtNomeCliente)
        val txtServico: TextView = view.findViewById(R.id.txtServico)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_agendamento, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        holder.txtData.text = item.dataHora
        holder.txtNome.text = "${item.nomeCliente} - ${item.telefone}"
        holder.txtServico.text = "${item.servico} (${item.observacao})"
        holder.itemView.setOnLongClickListener { onItemClick(item); true }
    }

    override fun getItemCount() = lista.size

    fun atualizarLista(novaLista: List<Agendamento>) {
        lista = novaLista
        notifyDataSetChanged()
    }
}