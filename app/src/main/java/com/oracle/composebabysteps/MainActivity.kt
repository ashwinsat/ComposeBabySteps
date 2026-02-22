package com.oracle.composebabysteps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent

import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.oracle.composebabysteps.ui.main.SampleApp

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val dependencies = (applicationContext as CustomApplication).mainDependencies
        setContent{ // Test commit
            val widthSizeClass = calculateWindowSizeClass(this).widthSizeClass
                SampleApp(dependencies, widthSizeClass)
        }
    }
}