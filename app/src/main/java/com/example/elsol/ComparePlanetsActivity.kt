package com.example.elsol

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.travels.Planet


class ComparePlanetsActivity : AppCompatActivity() {

    // Lista inmutable con los datos de los planetas
    private val planets = listOf(
        Planet("Mercurio", "0,382", "0,387", "5400"),
        Planet("Venus", "0,949", "0,723", "5250"),
        Planet("Tierra", "1", "1", "5520"),
        Planet("Marte", "0,53", "1,542", "3960"),
        Planet("Júpiter", "11,2", "5,203", "1350"),
        Planet("Saturno", "9,41", "9,539", "700"),
        Planet("Urano", "3,38", "19,81", "1200"),
        Planet("Neptuno", "3,81", "30,07", "1500"),
        Planet("Plutón", "???", "39,44", "5?")

    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compare_planets)

        // Referencias a las vistas del primer planeta
        val autoCompletePlanet1 = findViewById<AutoCompleteTextView>(R.id.autoComplete_planet1)
        val tvDiameter1 = findViewById<TextView>(R.id.tvPlanet1Diameter)
        val tvDistance1 = findViewById<TextView>(R.id.tvPlanet1Distance)
        val tvDensity1 = findViewById<TextView>(R.id.tvPlanet1Density)

        // Referencias a las vistas del segundo planeta
        val autoCompletePlanet2 = findViewById<AutoCompleteTextView>(R.id.autocomplete_planet2)
        val tvDiameter2 = findViewById<TextView>(R.id.tvPlanet2Diameter)
        val tvDistance2 = findViewById<TextView>(R.id.tvPlanet2Distance)
        val tvDensity2 = findViewById<TextView>(R.id.tvPlanet2Density)

        // Creamos un adaptador para los AutoCompleteTextView
        // Usamos la lista de planetas, que gracias al override de toString(), mostrará solo los nombres.
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, planets)

        // Configuramos el primer selector
        autoCompletePlanet1.setAdapter(adapter)
        autoCompletePlanet1.setOnItemClickListener { parent, _, position, _ ->
            val selectedPlanet = parent.getItemAtPosition(position) as Planet
            tvDiameter1.text = "${selectedPlanet.diameter}"
            tvDistance1.text = "${selectedPlanet.distance}"
            tvDensity1.text = "${selectedPlanet.density}"
        }

        // Configuramos el segundo selector
        autoCompletePlanet2.setAdapter(adapter)
        autoCompletePlanet2.setOnItemClickListener { parent, _, position, _ ->
            val selectedPlanet = parent.getItemAtPosition(position) as Planet
            tvDiameter2.text = "${selectedPlanet.diameter}"
            tvDistance2.text = "${selectedPlanet.distance}"
            tvDensity2.text = "${selectedPlanet.density}"
        }
    }
}
    