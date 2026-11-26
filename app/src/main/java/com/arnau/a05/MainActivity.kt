package com.arnau.a05

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.arnau.a05.A05Aplication.Companion.prefs
import com.arnau.a05.databinding.ActivityMainBinding
import kotlin.jvm.java
import kotlin.toString

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Formatar marges de la app
        val mainView = findViewById<View>(R.id.main)
        val basePadding = mainView.paddingLeft
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left + basePadding,
                systemBars.top + basePadding,
                systemBars.right + basePadding,
                systemBars.bottom + basePadding
            )
            insets
        }

        // Inicialitzem l'activity
        initUI()

        // Accedim a les dades guardades
        checkUserValues()

    }

    fun checkUserValues()
    {
        //Si tenim dades guardades obrirem directament la ResultActivity
        if(prefs.getName().isNotEmpty())
        {
            goToDetail()
        }
    }

    fun initUI(){
        binding.btnRegist.setOnClickListener{accesToDatail()}
    }

    //Accedim a les dades guardades
    fun accesToDatail()
    {
        //Validem el nom
        if(binding.etName.text.toString().isNotEmpty() &&
            binding.etSurname.text.toString().isNotEmpty() &&
            binding.etGithub.text.toString().isNotEmpty())
        {
            prefs.saveName(binding.etName.text.toString())
            prefs.saveSurname(binding.etSurname.text.toString())
            prefs.saveGithub(binding.etGithub.text.toString())
            prefs.saveFormal(binding.chkbFormal.isChecked)
            goToDetail()
        }
    }
    fun goToDetail()
    {
        startActivity(Intent(this,ResultActivity::class.java))
    }

}