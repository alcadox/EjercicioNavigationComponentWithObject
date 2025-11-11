package com.example.ejercicionavigationcomponent.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import com.example.ejercicionavigationcomponent.databinding.FragmentSegundoBinding

class Segundo : Fragment() {
    private lateinit var binding: FragmentSegundoBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSegundoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val navegadorControlador = Navigation.findNavController(view)

        val argumentos = SegundoArgs.fromBundle(requireArguments())

        binding.textViewTexto.text = "El texto es: " + argumentos.texto
        binding.textViewNumero.text = "El número es: " + argumentos.textoNumero

        val accion = SegundoDirections.actionSegundoToTercero()

        binding.btnPantallaFinal.setOnClickListener {
            navegadorControlador.navigate(accion)
        }

    }
}