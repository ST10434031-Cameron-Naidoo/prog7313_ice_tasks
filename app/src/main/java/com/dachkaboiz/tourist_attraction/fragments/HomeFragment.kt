package com.dachkaboiz.tourist_attraction.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.dachkaboiz.tourist_attraction.R
import com.dachkaboiz.tourist_attraction.data.AppData

class HomeFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        val tvWelcome = view.findViewById<TextView>(R.id.tvWelcome)
        //welcome message
        tvWelcome.text = "Welcome, ${AppData.loggedInUser?.name ?: "Guest"}!"
        return view
    }
}