package com.example.inprideexchange.Tutor.ViewUI

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.inprideexchange.R
import com.example.inprideexchange.Tutor.viewmodel.HomeViewModel

class BasicMainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_basic_main)

    }
}