package com.example.evaluacion1

// importar todo de la carpeta modelo
import com.example.evaluacion1.modelo.CuentaMesa
import com.example.evaluacion1.modelo.ItemMenu
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.widget.addTextChangedListener
import java.text.NumberFormat
import java.util.Locale

@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {

    // las clases del modelo con los datos del restaurante
    private val pastelDeChoclo = ItemMenu("Pastel de Choclo", "12000")
    private val cazuela = ItemMenu("Cazuela", "10000")
    private val cuentaMesa = CuentaMesa()

    // crear a pesos
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 3. Vinculamos las vistas del XML con variables en Kotlin usando sus IDs
        val etCantidadPastel = findViewById<EditText>(R.id.etCantidadPastel)
        val etCantidadCazuela = findViewById<EditText>(R.id.etCantidadCazuela)

        val tvSubtotalPastel = findViewById<TextView>(R.id.tvSubtotalPastel)
        val tvSubtotalCazuela = findViewById<TextView>(R.id.tvSubtotalCazuela)

        val tvTotalComida = findViewById<TextView>(R.id.tvTotalComida)
        val switchPropina = findViewById<SwitchCompat>(R.id.switchPropina)
        val tvMontoPropina = findViewById<TextView>(R.id.tvMontoPropina)
        val tvTotalFinal = findViewById<TextView>(R.id.tvTotalFinal)

        // Función interna para actualizar los totales inferiores en la pantalla
        fun actualizarTotales() {
            tvTotalComida.text = formatoMoneda.format(cuentaMesa.calcularTotalSinPropina())
            tvMontoPropina.text = formatoMoneda.format(cuentaMesa.calcularPropina())
            tvTotalFinal.text = formatoMoneda.format(cuentaMesa.calcularTotalConPropina())
        }

        // 4. Gestión de eventos para el Pastel de Choclo
        etCantidadPastel.addTextChangedListener { texto ->
            // Convertimos el texto a número. Si esta vacio se asume que es 0
            val cantidad = texto.toString().toIntOrNull() ?: 0

            // Actualizamos el modelo
            cuentaMesa.agregarItem(pastelDeChoclo, cantidad)

            // Calculamos y mostramos el subtotal de este plato
            val subtotal = pastelDeChoclo.precio.toInt() * cantidad
            tvSubtotalPastel.text = formatoMoneda.format(subtotal)

            // Actualizamos los totales generales
            actualizarTotales()
        }

        // 5. Gestión de eventos para la Cazuela
        etCantidadCazuela.addTextChangedListener { texto ->
            val cantidad = texto.toString().toIntOrNull() ?: 0

            cuentaMesa.agregarItem(cazuela, cantidad)

            val subtotal = cazuela.precio.toInt() * cantidad
            tvSubtotalCazuela.text = formatoMoneda.format(subtotal)

            actualizarTotales()
        }

        // 6. Gestión del evento del Switch de la propina
        switchPropina.setOnCheckedChangeListener { _, estaChequeado ->
            cuentaMesa.aceptaPropina = estaChequeado
            actualizarTotales()
        }
    }
}