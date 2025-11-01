package com.example.elsol

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        //Referencia al RecyclerView
        val recycler: RecyclerView = findViewById(R.id.recycler_solar)

        //Crear la lista de datos
        //(Reemplaza R.drawable.xxx con los nombres reales de tus imágenes)
        val datos: MutableList<ImagenSolar> = mutableListOf(
            ImagenSolar("Corona Solar", R.drawable.corona_solar),
            ImagenSolar("Erupción Solar", R.drawable.erupcionsolar),
            ImagenSolar("Espículas", R.drawable.espiculas),
            ImagenSolar("Filamentos", R.drawable.filamentos),
            ImagenSolar("Magnetosfera", R.drawable.magnetosfera),
            ImagenSolar("Mancha Solar", R.drawable.manchasolar)
        )

        //Crear el adaptador
        val adapter = SolarAdapter(datos)
        recycler.adapter = adapter

        //Configurar el LayoutManager como una rejilla de 2 columnas
        //¡Este es el paso clave para el diseño tabular!
        recycler.layoutManager = GridLayoutManager(this, 2)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        // Le decimos al sistema que use nuestro archivo 'menu_main.xml'
        menuInflater.inflate(R.menu.menu_main, menu)
        return true // Devolvemos 'true' para indicar que el menú debe mostrarse
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Usamos un 'when' para comprobar qué ítem se ha pulsado, usando su ID
        return when (item.itemId) {
            R.id.action_compare_planets -> {
                //creamos un intent para iniciar la actividad ComparePlanetsActivity
                val intent = Intent(this, ComparePlanetsActivity::class.java)
                //Se inicia la actividad
                startActivity(intent)

                true // Devolvemos 'true' para indicar que hemos manejado el evento
            }

            else -> super.onOptionsItemSelected(item) // Dejamos que el sistema maneje otros clics no reconocidos
        }
    }

}
