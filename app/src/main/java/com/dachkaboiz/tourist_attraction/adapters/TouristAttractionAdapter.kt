package com.dachkaboiz.tourist_attraction.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.dachkaboiz.tourist_attraction.R
import com.dachkaboiz.tourist_attraction.models.TouristAttraction

class TouristAttractionAdapter(
    context: Context,
    private val attractions: List<TouristAttraction>
) : ArrayAdapter<TouristAttraction>(context, 0, attractions) {

    // ViewHolder class to store row views
    class ViewHolder(view: View) {
        val image: ImageView = view.findViewById(R.id.ivAttractionImage)
        val name: TextView = view.findViewById(R.id.tvAttractionName)
        val country: TextView = view.findViewById(R.id.tvAttractionCountry)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val holder: ViewHolder
        val view: View

        if (convertView == null) {
            // Inflate the row layout only when necessary
            view = LayoutInflater.from(context).inflate(R.layout.list_item_attraction, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            // Reuse the existing view
            view = convertView
            holder = view.tag as ViewHolder
        }

        // Bind data to the views
        val attraction = attractions[position]
        holder.name.text = attraction.name
        holder.country.text = "${attraction.country}"
        holder.image.setImageResource(attraction.imageResId)

        return view
    }
}