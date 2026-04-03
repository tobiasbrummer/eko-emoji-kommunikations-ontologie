package com.eko.keyboard.keyboard

import android.content.Context
import android.inputmethodservice.InputMethodService
import android.view.ContextThemeWrapper
import android.view.LayoutInflater
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.eko.keyboard.R
import com.eko.keyboard.core.*

/**
 * EKO Keyboard v2 - Structured input with visual grid preview
 */
class EkoKeyboardServiceV2 : InputMethodService() {

    // State
    private var state = EkoState()
    private var currentSection = EkoSection.VALENCE

    // Views
    private lateinit var keyboardView: View
    private lateinit var cellValence: TextView
    private lateinit var cellSituation: TextView
    private lateinit var cellNeed: TextView
    private lateinit var cellStyle: TextView
    private lateinit var line2Container: LinearLayout
    private lateinit var sentencePreview: TextView
    
    private lateinit var sectionValence: LinearLayout
    private lateinit var sectionSituation: LinearLayout
    private lateinit var sectionNeed: LinearLayout
    private lateinit var sectionStyle: LinearLayout
    
    private lateinit var btnClear: Button
    private lateinit var btnSendLine1: Button
    private lateinit var btnContinue: Button
    private lateinit var btnSend: Button

    // Intensity buttons for selection state
    private lateinit var intensityButtons: List<Button>
    private var selectedIntensity: Button? = null

    // Direction buttons
    private lateinit var btnDirNeed: Button
    private lateinit var btnDirShare: Button
    private var selectedDirection: EkoDirection = EkoDirection.NEED

    override fun onCreateInputView(): View {
        val themedContext: Context = ContextThemeWrapper(this, R.style.Theme_EkoKeyboard)
        val themedInflater = LayoutInflater.from(themedContext)
        
        keyboardView = themedInflater.inflate(R.layout.keyboard_view_v2, null)
        bindViews()
        setupClickListeners()
        updateUI()
        return keyboardView
    }

    private fun bindViews() {
        cellValence = keyboardView.findViewById(R.id.cellValence)
        cellSituation = keyboardView.findViewById(R.id.cellSituation)
        cellNeed = keyboardView.findViewById(R.id.cellNeed)
        cellStyle = keyboardView.findViewById(R.id.cellStyle)
        line2Container = keyboardView.findViewById(R.id.line2Container)
        sentencePreview = keyboardView.findViewById(R.id.sentencePreview)
        
        sectionValence = keyboardView.findViewById(R.id.sectionValence)
        sectionSituation = keyboardView.findViewById(R.id.sectionSituation)
        sectionNeed = keyboardView.findViewById(R.id.sectionNeed)
        sectionStyle = keyboardView.findViewById(R.id.sectionStyle)
        
        btnClear = keyboardView.findViewById(R.id.btnClear)
        btnSendLine1 = keyboardView.findViewById(R.id.btnSendLine1)
        btnContinue = keyboardView.findViewById(R.id.btnContinue)
        btnSend = keyboardView.findViewById(R.id.btnSend)

        intensityButtons = listOf(
            keyboardView.findViewById(R.id.btnIntensity1),
            keyboardView.findViewById(R.id.btnIntensity2),
            keyboardView.findViewById(R.id.btnIntensity3)
        )

        btnDirNeed = keyboardView.findViewById(R.id.btnDirNeed)
        btnDirShare = keyboardView.findViewById(R.id.btnDirShare)
    }

    private fun setupClickListeners() {
        // Grid cell clicks for navigation
        cellValence.setOnClickListener { navigateToSection(EkoSection.VALENCE) }
        cellSituation.setOnClickListener { navigateToSection(EkoSection.SITUATION) }
        cellNeed.setOnClickListener { navigateToSection(EkoSection.NEED) }
        cellStyle.setOnClickListener { navigateToSection(EkoSection.STYLE) }

        // Valence buttons
        setupValenceButton(R.id.btnValence1, EkoValence.VERY_POSITIVE)
        setupValenceButton(R.id.btnValence2, EkoValence.POSITIVE)
        setupValenceButton(R.id.btnValence3, EkoValence.NEUTRAL)
        setupValenceButton(R.id.btnValence4, EkoValence.NEGATIVE)
        setupValenceButton(R.id.btnValence5, EkoValence.VERY_NEGATIVE)

        // Intensity buttons
        intensityButtons[0].setOnClickListener { selectIntensity(EkoIntensity.MILD, it as Button) }
        intensityButtons[1].setOnClickListener { selectIntensity(EkoIntensity.MEDIUM, it as Button) }
        intensityButtons[2].setOnClickListener { selectIntensity(EkoIntensity.STRONG, it as Button) }

        // Situation buttons
        setupSituationButton(R.id.btnSit1, EkoSituation.SENSORY)
        setupSituationButton(R.id.btnSit2, EkoSituation.PHYSICAL)
        setupSituationButton(R.id.btnSit3, EkoSituation.SOCIAL)
        setupSituationButton(R.id.btnSit4, EkoSituation.TIME)
        setupSituationButton(R.id.btnSit5, EkoSituation.COGNITIVE)
        setupSituationButton(R.id.btnSit6, EkoSituation.ACHIEVEMENT)
        setupSituationButton(R.id.btnSit7, EkoSituation.EXPECTATION)
        setupSituationButton(R.id.btnSit8, EkoSituation.CHANGE)
        setupSituationButton(R.id.btnSit9, EkoSituation.WORK_IN_PROGRESS)

        // Direction buttons
        btnDirNeed.setOnClickListener { 
            selectedDirection = EkoDirection.NEED
            btnDirNeed.isSelected = true
            btnDirShare.isSelected = false
        }
        btnDirShare.setOnClickListener { 
            selectedDirection = EkoDirection.SHARE
            btnDirNeed.isSelected = false
            btnDirShare.isSelected = true
        }

        // Need buttons
        setupNeedButton(R.id.btnNeed1, EkoNeed.IDEAS)
        setupNeedButton(R.id.btnNeed2, EkoNeed.EMPATHY)
        setupNeedButton(R.id.btnNeed3, EkoNeed.ASSESSMENT)
        setupNeedButton(R.id.btnNeed4, EkoNeed.INFORMATION)
        setupNeedButton(R.id.btnNeed5, EkoNeed.ACTION)

        // Style buttons
        setupStyleButton(R.id.btnStyle1, EkoStyle.CRITICAL)
        setupStyleButton(R.id.btnStyle2, EkoStyle.BALANCED)
        setupStyleButton(R.id.btnStyle3, EkoStyle.HONEST)
        setupStyleButton(R.id.btnStyle4, EkoStyle.SUPPORTIVE)

        // Scope buttons
        setupScopeButton(R.id.btnScope1, EkoScope.DETAILED)
        setupScopeButton(R.id.btnScope2, EkoScope.NORMAL)
        setupScopeButton(R.id.btnScope3, EkoScope.COMPACT)

        // Action buttons
        btnClear.setOnClickListener { clearAll() }
        btnSendLine1.setOnClickListener { sendLine1Only() }
        btnContinue.setOnClickListener { continueToLine2() }
        btnSend.setOnClickListener { sendSequence() }
    }

    private fun setupValenceButton(id: Int, valence: EkoValence) {
        keyboardView.findViewById<Button>(id).setOnClickListener {
            state = state.copy(valence = valence)
            // Stay in valence section to allow intensity selection
            // User can manually navigate or intensity auto-advances
            updateUI()
        }
    }

    private fun selectIntensity(intensity: EkoIntensity, button: Button) {
        selectedIntensity?.isSelected = false
        button.isSelected = true
        selectedIntensity = button
        state = state.copy(intensity = intensity)
        // After intensity, move to situation
        navigateToSection(EkoSection.SITUATION)
        updateUI()
    }

    private fun setupSituationButton(id: Int, situation: EkoSituation) {
        keyboardView.findViewById<Button>(id).setOnClickListener {
            state = state.copy(situation = situation)
            // After situation, show action buttons
            updateUI()
        }
    }

    private fun setupNeedButton(id: Int, need: EkoNeed) {
        keyboardView.findViewById<Button>(id).setOnClickListener {
            state = state.copy(direction = selectedDirection, need = need)
            navigateToSection(EkoSection.STYLE)
            updateUI()
        }
    }

    private fun setupStyleButton(id: Int, style: EkoStyle) {
        keyboardView.findViewById<Button>(id).setOnClickListener {
            state = state.copy(style = style)
            updateUI()
        }
    }

    private fun setupScopeButton(id: Int, scope: EkoScope) {
        keyboardView.findViewById<Button>(id).setOnClickListener {
            state = state.copy(scope = scope)
            updateUI()
        }
    }

    private fun navigateToSection(section: EkoSection) {
        currentSection = section
        showSection(section)
    }

    private fun showSection(section: EkoSection) {
        sectionValence.visibility = if (section == EkoSection.VALENCE || section == EkoSection.INTENSITY) View.VISIBLE else View.GONE
        sectionSituation.visibility = if (section == EkoSection.SITUATION) View.VISIBLE else View.GONE
        sectionNeed.visibility = if (section == EkoSection.NEED || section == EkoSection.DIRECTION) View.VISIBLE else View.GONE
        sectionStyle.visibility = if (section == EkoSection.STYLE || section == EkoSection.SCOPE) View.VISIBLE else View.GONE
    }

    private fun updateUI() {
        // Update grid cells
        cellValence.text = buildString {
            state.valence?.let { append(it.emoji) }
            state.intensity?.let { append(it.emoji) }
        }.ifEmpty { null }
        cellValence.hint = if (cellValence.text.isNullOrEmpty()) "Stimmung" else null

        cellSituation.text = state.situation?.emoji
        cellSituation.hint = if (state.situation == null) "Kontext" else null

        cellNeed.text = buildString {
            state.direction?.let { append(it.emoji) }
            state.need?.let { append(it.emoji) }
        }.ifEmpty { null }
        cellNeed.hint = if (cellNeed.text.isNullOrEmpty()) "Bedarf" else null

        cellStyle.text = buildString {
            state.style?.let { append(it.emoji) }
            state.scope?.let { append(it.emoji) }
        }.ifEmpty { null }
        cellStyle.hint = if (cellStyle.text.isNullOrEmpty()) "Stil" else null

        // Update line 2 visibility
        line2Container.alpha = if (state.hasLine1) 1.0f else 0.5f

        // Update sentence preview
        sentencePreview.text = state.toSentence()

        // Update action buttons
        val hasLine1 = state.hasLine1
        val hasLine2 = state.hasLine2

        btnSendLine1.visibility = if (hasLine1 && !hasLine2) View.VISIBLE else View.GONE
        btnContinue.visibility = if (hasLine1 && !hasLine2) View.VISIBLE else View.GONE
        btnSend.visibility = if (!hasLine1 || hasLine2) View.VISIBLE else View.GONE
    }

    private fun clearAll() {
        state = EkoState()
        selectedIntensity?.isSelected = false
        selectedIntensity = null
        selectedDirection = EkoDirection.NEED
        btnDirNeed.isSelected = false
        btnDirShare.isSelected = false
        navigateToSection(EkoSection.VALENCE)
        updateUI()
    }

    private fun sendLine1Only() {
        val sequence = "🧶 ${state.valence?.emoji ?: ""}${state.intensity?.emoji ?: ""}${state.situation?.emoji ?: ""}"
        currentInputConnection?.commitText(sequence, 1)
        clearAll()
    }

    private fun continueToLine2() {
        navigateToSection(EkoSection.NEED)
    }

    private fun sendSequence() {
        val sequence = state.toSequence()
        if (sequence.isNotEmpty()) {
            currentInputConnection?.commitText(sequence, 1)
        }
        clearAll()
    }

    override fun onStartInputView(info: EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        if (!restarting) {
            clearAll()
        }
    }
}
