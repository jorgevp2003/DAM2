package com.example.componentesdinamicosfruta

import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.annotation.DrawableRes
import androidx.fragment.app.FragmentActivity

class MainActivity : FragmentActivity() {
    private lateinit var compFruta: Fruta
    private var img = R.drawable.frutas
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val raiz = LinearLayout(this)
        raiz.orientation = LinearLayout.VERTICAL

        val filaBotones = LinearLayout(this)
        filaBotones.orientation = LinearLayout.VERTICAL

        val btnManzana = Button(this)
        btnManzana.text = "Manzana"

        val btnPlatano = Button(this)
        btnPlatano.text = "Platano"   // antes btnManzana

        val btnPera = Button(this)
        btnPera.text = "Pera"         // antes btnManzana

        filaBotones.orientation = LinearLayout.VERTICAL

        filaBotones.addView(btnManzana, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        filaBotones.addView(btnPlatano, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        filaBotones.addView(btnPera, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        val contFruta = FrameLayout(this)
        contFruta.id = ID_CONTENEDOR

        raiz.addView(
            filaBotones,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
        raiz.addView(
            contFruta,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(raiz)

        if (savedInstanceState == null) {
            compFruta = Fruta()
            supportFragmentManager.beginTransaction()
                .add(ID_CONTENEDOR, compFruta, "Componente Frutas")
                .commitNow()
        } else {
            compFruta = supportFragmentManager.findFragmentByTag("Componente Frutas") as Fruta
        }

        btnPera.setOnClickListener {
            compFruta.cambiar(R.drawable.pera)
        }
        btnPlatano.setOnClickListener {
            compFruta.cambiar(R.drawable.platano)
        }
        btnManzana.setOnClickListener {
            compFruta.cambiar(R.drawable.manzana)
        }
    }
    private fun dp(valor: Int) = (valor * resources.displayMetrics.density).toInt()
    companion object {
        const val ID_CONTENEDOR = 1001
    }

}