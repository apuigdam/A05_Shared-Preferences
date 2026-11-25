package com.arnau.a05

import android.app.Application

// Aquesta aplicació s'executarà abans que l'activityMaiun
class A05Aplication: Application() {

    // Instancia de Prefs peruqè tothom pugui accedir
    companion object{
        lateinit var prefs: Prefs
    }

    //Reinplementem l'oncreate
    override fun onCreate() {
        super.onCreate()

        prefs = Prefs(applicationContext)

    }
}