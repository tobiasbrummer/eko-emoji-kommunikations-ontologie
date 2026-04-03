package com.eko.keyboard.share

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.eko.keyboard.R
import com.eko.keyboard.core.EkoDecoder
import com.eko.keyboard.core.EkoParser

/**
 * Share Target Activity for decoding EKO sequences from shared text
 */
class ShareReceiverActivity : AppCompatActivity() {
    
    private lateinit var contentContainer: LinearLayout
    private lateinit var originalText: TextView
    private lateinit var ekoSequence: TextView
    private lateinit var decodedMeaning: TextView
    private lateinit var suggestedResponse: TextView
    private lateinit var noEkoMessage: TextView
    private lateinit var btnClose: Button
    private lateinit var btnCopy: Button

    private var decodedText: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_share_receiver)

        setupViews()
        handleIntent(intent)
    }

    private fun setupViews() {
        contentContainer = findViewById(R.id.contentContainer)
        originalText = findViewById(R.id.originalText)
        ekoSequence = findViewById(R.id.ekoSequence)
        decodedMeaning = findViewById(R.id.decodedMeaning)
        suggestedResponse = findViewById(R.id.suggestedResponse)
        noEkoMessage = findViewById(R.id.noEkoMessage)
        btnClose = findViewById(R.id.btnClose)
        btnCopy = findViewById(R.id.btnCopy)

        btnClose.setOnClickListener { finish() }
        btnCopy.setOnClickListener { copyToClipboard() }
        
        // Close when tapping outside
        findViewById<View>(R.id.rootLayout).setOnClickListener { finish() }
        contentContainer.setOnClickListener { /* consume click */ }
    }

    private fun handleIntent(intent: Intent?) {
        if (intent?.action != Intent.ACTION_SEND) {
            finish()
            return
        }

        val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)
        if (sharedText.isNullOrBlank()) {
            finish()
            return
        }

        displaySharedText(sharedText)
    }

    private fun displaySharedText(text: String) {
        originalText.text = text

        // Try to parse EKO sequences
        val sequences = EkoParser.parse(text)

        if (sequences.isEmpty()) {
            // No EKO found
            showNoEkoFound()
            return
        }

        // Decode first sequence (could extend to show all)
        val firstSequence = sequences.first()
        val decoded = EkoDecoder.decode(firstSequence)

        ekoSequence.text = firstSequence.raw
        decodedMeaning.text = decoded.fullDescription
        suggestedResponse.text = "💡 ${EkoDecoder.suggestResponse(firstSequence)}"

        // Store for clipboard
        decodedText = buildString {
            append("EKO: ${firstSequence.raw}\n\n")
            append("Bedeutung:\n${decoded.fullDescription}\n\n")
            append("Empfohlene Reaktion: ${EkoDecoder.suggestResponse(firstSequence)}")
        }

        showEkoFound()
    }

    private fun showNoEkoFound() {
        ekoSequence.visibility = View.GONE
        decodedMeaning.visibility = View.GONE
        suggestedResponse.visibility = View.GONE
        noEkoMessage.visibility = View.VISIBLE
        btnCopy.isEnabled = false
    }

    private fun showEkoFound() {
        ekoSequence.visibility = View.VISIBLE
        decodedMeaning.visibility = View.VISIBLE
        suggestedResponse.visibility = View.VISIBLE
        noEkoMessage.visibility = View.GONE
        btnCopy.isEnabled = true
    }

    private fun copyToClipboard() {
        if (decodedText.isBlank()) return

        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("EKO Dekodierung", decodedText)
        clipboard.setPrimaryClip(clip)

        Toast.makeText(this, "Kopiert!", Toast.LENGTH_SHORT).show()
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }
}
