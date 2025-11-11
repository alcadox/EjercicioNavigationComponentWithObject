package com.example.ejercicionavigationcomponent.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import com.example.ejercicionavigationcomponent.databinding.FragmentTerceroBinding

class Tercero : Fragment() {
    private lateinit var binding: FragmentTerceroBinding


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTerceroBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val navegador = Navigation.findNavController(view)
        val accion = TerceroDirections.actionTerceroToPrimer()

        binding.btnVolverInicio.setOnClickListener {
            navegador.navigate(accion)
        }

    }

}