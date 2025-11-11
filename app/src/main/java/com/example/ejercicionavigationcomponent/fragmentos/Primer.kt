package com.example.ejercicionavigationcomponent.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import com.example.ejercicionavigationcomponent.databinding.FragmentPrimerBinding

class Primer : Fragment() {

    private lateinit var binding: FragmentPrimerBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPrimerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val navegadorControlador = view.findNavController()

        binding.btnSegundaPantalla.setOnClickListener {
            val texto = binding.editTextTexto.text.toString().trim()
            val textoNumero = binding.editTextNumero.text.toString().trim()
            if (texto.isBlank() || textoNumero.isBlank()){
                return@setOnClickListener
            }

            val accion = PrimerDirections.actionPrimerToSegundo(texto, textoNumero)

            navegadorControlador.navigate(accion)

        }
    }
}