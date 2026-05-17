package com.dachkaboiz.tourist_attraction.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.dachkaboiz.tourist_attraction.R
import com.dachkaboiz.tourist_attraction.data.AppData

class ProfileFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        val user = AppData.loggedInUser
        //load data
        view.findViewById<TextView>(R.id.tvName).text = "Name: ${user?.name} ${user?.surname}"
        view.findViewById<TextView>(R.id.tvUsername).text = "Username: ${user?.username}"
        view.findViewById<TextView>(R.id.tvCountry).text = "Country: ${user?.country}"
        view.findViewById<TextView>(R.id.tvInterest).text = "Travel Interest: ${user?.travelInterest}"
        return view
    }
}