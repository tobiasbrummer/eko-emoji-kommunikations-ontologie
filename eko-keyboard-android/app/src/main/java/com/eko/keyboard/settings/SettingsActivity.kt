package com.eko.keyboard.settings

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.eko.keyboard.R

/**
 * Settings/Launcher Activity - helps users enable the EKO keyboard
 */
class SettingsActivity : AppCompatActivity() {

    private lateinit var btnEnableKeyboard: MaterialButton
    private lateinit var btnSelectKeyboard: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        setupViews()
    }

    private fun setupViews() {
        btnEnableKeyboard = findViewById(R.id.btnEnableKeyboard)
        btnSelectKeyboard = findViewById(R.id.btnSelectKeyboard)

        btnEnableKeyboard.setOnClickListener {
            // Open input method settings
            startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
        }

        btnSelectKeyboard.setOnClickListener {
            // Show input method picker
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        }
    }

    override fun onResume() {
        super.onResume()
        updateButtonStates()
    }

    private fun updateButtonStates() {
        // Check if EKO keyboard is enabled
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        val enabledMethods = imm.enabledInputMethodList
        val isEnabled = enabledMethods.any { 
            it.packageName == packageName 
        }

        btnEnableKeyboard.isEnabled = !isEnabled
        btnSelectKeyboard.isEnabled = isEnabled

        if (isEnabled) {
            btnEnableKeyboard.text = "✓ EKO Keyboard aktiviert"
        } else {
            btnEnableKeyboard.text = getString(R.string.settings_enable_keyboard)
        }
    }
}
