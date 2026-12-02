package com.example.componentesdinamicos

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class Componente : Fragment(){
    //Metodo al que llama kt cuando necesita vista de fragmento

    private lateinit var texto: TextView
    private lateinit var fondo: GradientDrawable

    var textoActual = "Hola"
    var colorActual = "FFFFFF"
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        //Texto
        texto = TextView(requireContext())
        texto.text = "Hola"
        texto.gravity = Gravity.CENTER


        //EstiloBackground
        fondo = GradientDrawable()
        fondo.setColor(Color.parseColor("#FFFFFF"))
        fondo.setStroke(dp(3), Color.parseColor("#FFFFFF"))
        fondo.cornerRadius = dp(16).toFloat()

        val caja = FrameLayout(requireContext())
        caja.background = fondo
        caja.setPadding(dp(24),dp(24),dp(24),dp(24))

        caja.addView(
            texto,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER
            )
        )



        return caja

    }
    //Cambiamos el color y texto añadiendo metodo cambiar
    fun cambiar(nuevoTexto: String, nuevoColor: String){
        val color = Color.parseColor(nuevoColor)
        texto.text = nuevoTexto
        fondo.setColor(color)
        fondo.setStroke(dp(3),color)
        // Guardamos el estado actual
        textoActual = nuevoTexto
        colorActual = nuevoColor
    }

    private fun dp(valor: Int) = (valor * resources.displayMetrics.density).toInt()
}