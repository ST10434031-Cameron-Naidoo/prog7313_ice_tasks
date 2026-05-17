package com.dachkaboiz.tourist_attraction.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dachkaboiz.tourist_attraction.R
import com.dachkaboiz.tourist_attraction.data.AppData
class SettingsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)
        val etContinent = view.findViewById<EditText>(R.id.etContinent)
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        // Load existing saved setting
        etContinent.setText(AppData.preferredContinent)

        btnSave.setOnClickListener {
            AppData.preferredContinent = etContinent.text.toString().trim()
            Toast.makeText(requireContext(), "Settings saved!", Toast.LENGTH_SHORT).show()
        }
        return view
    }
}