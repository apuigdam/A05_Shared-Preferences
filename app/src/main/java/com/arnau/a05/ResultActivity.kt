package com.arnau.a05

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.arnau.a05.A05Aplication.Companion.prefs
import com.arnau.a05.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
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

        InitUI()
    }

    fun InitUI() {
        binding.btnLogout.setOnClickListener {
            prefs.wipe()
            onBackPressed()
        }

        val name: String = prefs.getName()
        val surname: String = prefs.getSurname()
        val github: String = prefs.getGithub()
        val isFormal: Boolean = prefs.getFormal()

        if (isFormal) {
            binding.tvWelcome.text = "Benvolgut/da Sr./Sra. $name $surname"
        }
        else {
            binding.tvWelcome.text = "Eii $name $surname!"
        }

        binding.tvGithub.text = github
    }
}