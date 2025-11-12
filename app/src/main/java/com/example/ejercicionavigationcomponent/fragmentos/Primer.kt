package com.example.ejercicionavigationcomponent.fragmentos

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import com.example.ejercicionavigationcomponent.Persona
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
            val nombre = binding.editTextNombre.text.toString()
            val apellidos = binding.editTextApellidos.text.toString()
            val telefono = binding.editTextTelefono.text.toString()

            if (nombre.isBlank() || apellidos.isBlank() || telefono.isBlank()){
                requireContext().muestraToast("Debes introducir un valor válido en todos los campos")
                return@setOnClickListener
            }

            val persona = Persona(nombre,apellidos,telefono)

            val accion = PrimerDirections.actionPrimerToSegundo(persona)

            navegadorControlador.navigate(accion)

        }
    }
    private fun Context.muestraToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
        Toast.makeText(this, message, duration).show()
    }
}