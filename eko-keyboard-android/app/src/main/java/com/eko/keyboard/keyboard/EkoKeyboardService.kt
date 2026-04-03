package com.eko.keyboard.keyboard

import android.content.Context
import android.inputmethodservice.InputMethodService
import android.view.ContextThemeWrapper
import android.view.LayoutInflater
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.eko.keyboard.R
import com.eko.keyboard.core.*

/**
 * EKO Keyboard InputMethodService
 * 
 * A specialized keyboard for entering EKO (Emoji-Kommunikations-Ontologie) sequences.
 */
class EkoKeyboardService : InputMethodService() {

    private lateinit var keyboardView: View
    private lateinit var previewSequence: TextView
    private lateinit var previewMeaning: TextView
    private lateinit var categoryContainer: LinearLayout
    private lateinit var emojiGrid: RecyclerView
    private lateinit var btnClear: Button
    private lateinit var btnBackspace: Button
    private lateinit var btnSend: Button

    private lateinit var emojiAdapter: EmojiAdapter

    // Current EKO sequence being built
    private val currentSequence = StringBuilder()
    private var currentCategory: EkoCategory = EkoCategory.MARKER

    // Category buttons for selection state
    private val categoryButtons = mutableListOf<Button>()

    override fun onCreateInputView(): View {
        // Wrap context with app theme for proper styling
        val themedContext: Context = ContextThemeWrapper(this, R.style.Theme_EkoKeyboard)
        val themedInflater = LayoutInflater.from(themedContext)
        
        keyboardView = themedInflater.inflate(R.layout.keyboard_view, null)
        setupViews()
        setupCategoryButtons()
        setupEmojiGrid()
        setupActionButtons()
        return keyboardView
    }

    private fun setupViews() {
        previewSequence = keyboardView.findViewById(R.id.previewSequence)
        previewMeaning = keyboardView.findViewById(R.id.previewMeaning)
        categoryContainer = keyboardView.findViewById(R.id.categoryContainer)
        emojiGrid = keyboardView.findViewById(R.id.emojiGrid)
        btnClear = keyboardView.findViewById(R.id.btnClear)
        btnBackspace = keyboardView.findViewById(R.id.btnBackspace)
        btnSend = keyboardView.findViewById(R.id.btnSend)
    }

    private fun setupCategoryButtons() {
        categoryContainer.removeAllViews()
        categoryButtons.clear()

        EkoVocabulary.inputCategories.forEachIndexed { index, category ->
            val button = Button(keyboardView.context).apply {
                text = category.displayName
                textSize = 12f
                isAllCaps = false
                setBackgroundResource(R.drawable.chip_background)
                
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    marginEnd = 8
                }
                layoutParams = params

                setOnClickListener {
                    selectCategory(index, category)
                }
            }
            
            categoryButtons.add(button)
            categoryContainer.addView(button)
        }

        // Select first category
        updateCategorySelection(0)
    }

    private fun selectCategory(index: Int, category: EkoCategory) {
        currentCategory = category
        updateCategorySelection(index)
        updateEmojiGrid()
    }

    private fun updateCategorySelection(selectedIndex: Int) {
        categoryButtons.forEachIndexed { index, button ->
            button.isSelected = (index == selectedIndex)
        }
    }

    private fun setupEmojiGrid() {
        emojiAdapter = EmojiAdapter(
            onEmojiClick = { symbol -> insertEmoji(symbol) },
            onEmojiLongClick = { symbol ->
                showEmojiInfo(symbol)
                true
            }
        )

        emojiGrid.apply {
            layoutManager = GridLayoutManager(context, 4)
            adapter = emojiAdapter
        }

        updateEmojiGrid()
    }

    private fun setupActionButtons() {
        btnClear.setOnClickListener {
            android.util.Log.d("EKO", "Clear clicked")
            clearSequence()
        }

        btnBackspace.setOnClickListener {
            android.util.Log.d("EKO", "Backspace clicked, current: $currentSequence")
            deleteLastEmoji()
        }

        btnSend.setOnClickListener {
            sendSequence()
        }
    }

    private fun updateEmojiGrid() {
        val symbols = EkoVocabulary.getSymbolsForCategory(currentCategory)
        emojiAdapter.updateSymbols(symbols)
    }

    private fun insertEmoji(symbol: EkoSymbol) {
        android.util.Log.d("EKO", "insertEmoji called: ${symbol.emoji} (category=${symbol.category})")
        android.util.Log.d("EKO", "Before insert: '$currentSequence'")
        
        // Smart insertion logic
        when (symbol.category) {
            EkoCategory.MARKER -> {
                when (symbol) {
                    EkoMarker.YARN -> {
                        if (!currentSequence.startsWith("🧶")) {
                            currentSequence.insert(0, "🧶 ")
                        }
                    }
                    EkoMarker.LABEL -> {
                        // Always add label if yarn exists - use raw emoji check
                        val hasYarn = currentSequence.toString().contains("🧶")
                        val hasLabel = currentSequence.toString().contains("🏷")
                        android.util.Log.d("EKO", "Label: hasYarn=$hasYarn, hasLabel=$hasLabel")
                        if (hasYarn && !hasLabel) {
                            currentSequence.append(" 🏷️ ")
                        }
                    }
                    EkoMarker.META -> {
                        if (currentSequence.startsWith("🧶") && !currentSequence.contains("📖")) {
                            currentSequence.insert(1, "📖")
                        }
                    }
                    else -> currentSequence.append(symbol.emoji)
                }
            }
            else -> {
                // Auto-add yarn marker if not present
                if (currentSequence.isEmpty() && symbol.category != EkoCategory.MARKER) {
                    currentSequence.append("🧶 ")
                }
                currentSequence.append(symbol.emoji)
            }
        }

        android.util.Log.d("EKO", "After insert: '$currentSequence'")
        updatePreview()
        advanceToNextCategory(symbol)
    }

    private fun advanceToNextCategory(insertedSymbol: EkoSymbol) {
        // Smart category advancement based on EKO structure
        val nextCategory = when (insertedSymbol.category) {
            EkoCategory.MARKER -> EkoCategory.VALENCE
            EkoCategory.VALENCE -> EkoCategory.INTENSITY
            EkoCategory.INTENSITY -> EkoCategory.SITUATION
            EkoCategory.SITUATION -> EkoCategory.DIRECTION
            EkoCategory.DIRECTION -> EkoCategory.NEED
            EkoCategory.NEED -> EkoCategory.STYLE
            EkoCategory.STYLE -> EkoCategory.SCOPE
            EkoCategory.SCOPE -> EkoCategory.MARKER // Loop back
            else -> currentCategory
        }

        // Select the next category
        val index = EkoVocabulary.inputCategories.indexOf(nextCategory)
        if (index >= 0) {
            selectCategory(index, nextCategory)
        }
    }

    private fun deleteLastEmoji() {
        if (currentSequence.isEmpty()) {
            android.util.Log.d("EKO", "deleteLastEmoji: sequence empty")
            return
        }

        val text = currentSequence.toString()
        android.util.Log.d("EKO", "deleteLastEmoji before: '$text' (length=${text.length})")
        
        // Delete the last grapheme cluster (emoji or character)
        // Work backwards from the end
        var endIndex = text.length
        
        // Skip trailing whitespace first
        while (endIndex > 0 && text[endIndex - 1].isWhitespace()) {
            endIndex--
        }
        
        if (endIndex == 0) {
            currentSequence.clear()
            android.util.Log.d("EKO", "deleteLastEmoji after: '' (only whitespace)")
            updatePreview()
            return
        }
        
        // Now find the start of the last emoji/character
        var startIndex = endIndex
        
        // Walk backwards, handling multi-codepoint emojis
        while (startIndex > 0) {
            val prevChar = text[startIndex - 1]
            
            // Check for variation selector or ZWJ (part of emoji)
            if (prevChar == '\uFE0F' || prevChar == '\u200D') {
                startIndex--
                continue
            }
            
            // Check if this is a low surrogate (part of emoji pair)
            if (prevChar.isLowSurrogate() && startIndex >= 2) {
                startIndex -= 2  // Skip the surrogate pair
                continue
            }
            
            // If we're at start of loop, this is a single char to delete
            if (startIndex == endIndex) {
                startIndex--
                break
            }
            
            // We've found the boundary
            break
        }
        
        // Delete from startIndex to end
        currentSequence.delete(startIndex, currentSequence.length)
        
        // Trim trailing whitespace
        while (currentSequence.isNotEmpty() && currentSequence.last().isWhitespace()) {
            currentSequence.deleteCharAt(currentSequence.length - 1)
        }
        
        android.util.Log.d("EKO", "deleteLastEmoji after: '$currentSequence'")
        updatePreview()
    }

    private fun clearSequence() {
        currentSequence.clear()
        updatePreview()
        selectCategory(0, EkoCategory.MARKER)
    }

    private fun sendSequence() {
        if (currentSequence.isEmpty()) return

        val text = currentSequence.toString()
        currentInputConnection?.commitText(text, 1)
        clearSequence()
    }

    private fun updatePreview() {
        val text = currentSequence.toString()
        previewSequence.text = text.ifEmpty { "🧶 ..." }

        // Decode and show meaning
        val decoded = EkoDecoder.decodeFirst(text)
        previewMeaning.text = decoded?.childFriendlyDescription ?: ""
    }

    private fun showEmojiInfo(symbol: EkoSymbol) {
        Toast.makeText(this, "${symbol.emoji} = ${symbol.meaning}", Toast.LENGTH_SHORT).show()
    }

    override fun onStartInputView(info: EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        // Reset when keyboard opens
        if (!restarting) {
            clearSequence()
        }
    }
}
