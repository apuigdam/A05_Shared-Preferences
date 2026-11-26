package com.arnau.a05

import android.content.Context

class Prefs(val context: Context) {
    val SHARED_NAME = "Mydtb"
    val SHARED_NAME_KEY = "user_name"
    val SHARED_SURNAME_KEY = "user_surname"
    val SHARED_GITHUB_KEY = "user_github"
    val SHARED_FORMAL_KEY = "user_formal"

    // Instrucció per recuperar les preferències
    val storage = context.getSharedPreferences(SHARED_NAME,0)

    // Funcions per introduir dades
    fun saveName(name:String){
        storage.edit().putString(SHARED_NAME_KEY,name).apply()
    }
    fun saveSurname(surname:String){
        storage.edit().putString(SHARED_SURNAME_KEY,surname).apply()
    }
    fun saveGithub(github:String){
        storage.edit().putString(SHARED_GITHUB_KEY,github).apply()
    }
    fun saveFormal(formal:Boolean){
        storage.edit().putBoolean(SHARED_FORMAL_KEY,formal).apply()
    }

    // Funcions per recuperar dades
    fun getName():String{
        return storage.getString(SHARED_NAME_KEY,"")!!
    }
    fun getSurname():String{
        return storage.getString(SHARED_SURNAME_KEY,"")!!
    }
    fun getGithub():String{
        return storage.getString(SHARED_GITHUB_KEY,"")!!
    }
    fun getFormal():Boolean{
        return storage.getBoolean(SHARED_FORMAL_KEY,false)
    }

    // Natejar dades
    fun wipe(){
        storage.edit().clear().apply()
    }
}