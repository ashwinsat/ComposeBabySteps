package com.oracle.composebabysteps

import android.app.Application
import com.oracle.composebabysteps.data.mainData.MainDependencies
import com.oracle.composebabysteps.data.mainData.MainDependenciesImpl

class CustomApplication : Application() {

    lateinit var mainDependencies: MainDependencies
    override fun onCreate() {
        super.onCreate()
        mainDependencies = MainDependenciesImpl(this)
    }
}