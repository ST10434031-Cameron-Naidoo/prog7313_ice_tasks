package com.dachkaboiz.tourist_attraction.fragments


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.dachkaboiz.tourist_attraction.adapters.TouristAttractionAdapter
import com.dachkaboiz.tourist_attraction.R
import com.dachkaboiz.tourist_attraction.data.AppData
import com.dachkaboiz.tourist_attraction.models.TouristAttraction

class TouristAttractionsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_tourist_attractions, container, false)

        val listView = view.findViewById<ListView>(R.id.attractionsList)
        val adapter = TouristAttractionAdapter(requireContext(), AppData.attractions)
        listView.adapter = adapter

        // Handle item click
        listView.setOnItemClickListener { _, _, position, _ ->
            val attraction = AppData.attractions[position]
            showAttractionDialog(attraction)
        }

        return view
    }

    private fun showAttractionDialog(attraction: TouristAttraction) {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_attraction_details, null)

        // Fill the dialog views with attraction data
        dialogView.findViewById<ImageView>(R.id.dialogImage)
            .setImageResource(attraction.imageResId)
        dialogView.findViewById<TextView>(R.id.dialogName).text = attraction.name
        dialogView.findViewById<TextView>(R.id.dialogLocation).text =
            "${attraction.city}, ${attraction.country}"
        dialogView.findViewById<TextView>(R.id.dialogDescription).text =
            "About: ${attraction.description}"
        dialogView.findViewById<TextView>(R.id.dialogBestTime).text =
            "Best time to visit: ${attraction.bestTimeToVisit}"
        dialogView.findViewById<TextView>(R.id.dialogTip).text =
            "Travel tip: ${attraction.travelTip}"

        // Build and show the dialog
        AlertDialog.Builder(requireContext())
            .setTitle(attraction.name)
            .setView(dialogView)
            .setPositiveButton("Close", null)
            .show()
    }
}