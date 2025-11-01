package com.example.elsol

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView

class SolarAdapter(private val listaImagenes: MutableList<ImagenSolar>) :
    RecyclerView.Adapter<SolarAdapter.SolarViewHolder>() {

    // El ViewHolder contiene las referencias a las vistas de cada tarjeta
    inner class SolarViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imagenSol: ImageView = view.findViewById(R.id.imagen_sol)
        val nombreImagen: TextView = view.findViewById(R.id.nombre_imagen)
        val toolbar: Toolbar = view.findViewById(R.id.toolbar_item)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SolarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_imagen_sol, parent, false)
        return SolarViewHolder(view)
    }

    override fun getItemCount(): Int {
        return listaImagenes.size
    }

    //Función pública para eliminar un elemento de la lista
    fun deleteItem(position: Int) {
        // Comprobamos que la posición es válida para evitar errores
        if (position >= 0 && position < listaImagenes.size) {
            val nombreItem = listaImagenes[position].nombre
            listaImagenes.removeAt(position)
            // Notificamos al adaptador que un ítem ha sido eliminado en esa posición.
            // Esto dispara la animación de eliminación.
            notifyItemRemoved(position)
            // Opcional: mostrar un Toast de confirmación
            // Toast.makeText(context, "Eliminado: $nombreItem", Toast.LENGTH_SHORT).show()
        }
    }

    // 3. Función pública para copiar un elemento
    fun copyItem(position: Int) {
        if (position >= 0 && position < listaImagenes.size) {
            val itemOriginal = listaImagenes[position]
            // Creamos una copia del objeto. El metodo .copy() es generado por las data classes.
            val itemCopiado = itemOriginal.copy(nombre = "${itemOriginal.nombre} (Copia)")

            // Insertamos la copia justo debajo del original
            listaImagenes.add(position + 1, itemCopiado)
            // Notificamos al adaptador que un nuevo ítem ha sido insertado.
            // Esto dispara la animación de inserción.
            notifyItemInserted(position + 1)
        }
    }



    override fun onBindViewHolder(holder: SolarViewHolder, position: Int) {
        val imagenActual = listaImagenes[position]

        // 1. Asigna los datos a las vistas
        holder.nombreImagen.text = imagenActual.nombre
        holder.imagenSol.setImageResource(imagenActual.idRecursoImagen)

        // 2. Configura la Toolbar y el menú de cada tarjeta
        holder.toolbar.inflateMenu(R.menu.menu_item_sol)
        holder.toolbar.setOnMenuItemClickListener { menuItem ->
            // Obtenemos la posición más actualizada y segura del ViewHolder
            val safePosition = holder.adapterPosition
            // Verificamos que la posición sea válida antes de usarla
            if (safePosition == RecyclerView.NO_POSITION) {
                return@setOnMenuItemClickListener false
            }
            when (menuItem.itemId) {
                R.id.action_rename -> {
                    Toast.makeText(holder.itemView.context, "Renombrar: ${imagenActual.nombre}", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.action_copy -> {
                    copyItem(safePosition)
                    true
                }
                R.id.action_cut -> {
                    Toast.makeText(holder.itemView.context, "Cortar: ${imagenActual.nombre}", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.action_delete -> {
                    deleteItem(safePosition)
                    true
                }
                R.id.action_move -> {
                    Toast.makeText(holder.itemView.context, "Mover: ${imagenActual.nombre}", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }
}
