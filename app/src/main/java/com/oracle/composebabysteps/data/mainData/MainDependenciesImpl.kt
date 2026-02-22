package com.oracle.composebabysteps.data.mainData

import android.content.Context
import com.oracle.composebabysteps.data.mainData.impl.MainRepositoryImpl

class MainDependenciesImpl(private val applicationContext: Context) : MainDependencies {
    override val mainRepository: MainRepositoryImpl by lazy {
        MainRepositoryImpl(applicationContext)
    }
}