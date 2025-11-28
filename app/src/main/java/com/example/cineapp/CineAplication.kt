package com.example.cineapp

import android.app.Application
import com.example.cineapp.data.AppContainer
import com.example.cineapp.data.AppDataContainer

class CineAplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
