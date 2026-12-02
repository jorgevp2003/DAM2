package com.example.componentesdinamicos


import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.FragmentActivity
import com.example.componentesdinamicos.ui.theme.HolaFragment

class MainActivity : FragmentActivity() {
    // Instanciamos los componentes / nuestros fragmentos
    lateinit var componente: Componente
    lateinit var componenteHola: HolaFragment
    var anterior =  ""
    var anteriorColor =  ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Layout principal (vertical)
        val raiz = LinearLayout(this)
        raiz.orientation = LinearLayout.VERTICAL
        raiz.setPadding(dp(16), dp(16), dp(16), dp(16))

        // Fila con los 2 botones
        val filaBotones = LinearLayout(this)
        filaBotones.orientation = LinearLayout.HORIZONTAL

        val btnUno = Button(this)
        btnUno.text = "Rojo"

        val btnDos = Button(this)
        btnDos.text = "Azul"

        filaBotones.addView(btnUno, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        filaBotones.addView(btnDos, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))

        // Contenedor del saludo (su propio id)
        val contSaludo = FrameLayout(this)
        contSaludo.id = ID_SALUDO

        // Contenedor del componente de color (su propio id)
        val contenedor = FrameLayout(this)
        contenedor.id = ID_CONTENEDOR

        // Orden en pantalla: botones -> saludo -> componente
        //Saludo
        raiz.addView(
            contSaludo,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
        //Botton
        raiz.addView(
            filaBotones,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
        //Contenedor
        raiz.addView(
            contenedor,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f   // ocupa todo el espacio que sobra
            )
        )

        setContentView(raiz)

        // Meter los fragments (solo la primera vez)
        if (savedInstanceState == null) {
            componente = Componente()
            componenteHola = HolaFragment()

            supportFragmentManager.beginTransaction()
                .add(ID_SALUDO, componenteHola, "HOLA")
                .add(ID_CONTENEDOR, componente, "COMPONENTE")
                .commitNow()
        } else {
            componente = supportFragmentManager.findFragmentByTag("COMPONENTE") as Componente
            componenteHola = supportFragmentManager.findFragmentByTag("HOLA") as HolaFragment
        }

        btnUno.setOnClickListener {
            anterior = componente.textoActual.toString()
            anteriorColor = componente.colorActual.toString()
            componente.cambiar("Soy rojo", "#E53935")
        }

        btnDos.setOnClickListener {
            anterior = componente.textoActual.toString()
            anteriorColor = componente.colorActual.toString()
            componente.cambiar("Soy azul", "#1E88E5")
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                componente.cambiar(anterior,anteriorColor)
            }
        })
    }


    private fun dp(valor: Int) = (valor * resources.displayMetrics.density).toInt()

    companion object {
        const val ID_CONTENEDOR = 1001
        const val ID_SALUDO = 1002
    }
}