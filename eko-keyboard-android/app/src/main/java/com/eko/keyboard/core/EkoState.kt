package com.eko.keyboard.core

/**
 * EKO State - holds current keyboard input state
 */
data class EkoState(
    val valence: EkoValence? = null,
    val intensity: EkoIntensity? = null,
    val situation: EkoSituation? = null,
    val direction: EkoDirection? = null,
    val need: EkoNeed? = null,
    val style: EkoStyle? = null,
    val scope: EkoScope? = null
) {
    val hasLine1: Boolean get() = valence != null && situation != null
    val hasLine2: Boolean get() = direction != null && need != null
    val isEmpty: Boolean get() = valence == null && situation == null

    /**
     * Build the emoji sequence with proper grouping
     */
    fun toSequence(): String = buildString {
        if (valence == null) return@buildString

        // Line 1: 🧶 [Valenz][Intensität] [Situation]
        append("🧶 ")
        append(valence.emoji)
        intensity?.let { append(it.emoji) }
        situation?.let { append(it.emoji) }

        // Line 2: 🏷️ [Richtung][Bedarf] [Stil][Umfang]
        if (direction != null) {
            append("\n🏷️ ")
            append(direction.emoji)
            need?.let { append(it.emoji) }
            if (style != null || scope != null) {
                append(" ")
                style?.let { append(it.emoji) }
                scope?.let { append(it.emoji) }
            }
        }
    }

    /**
     * Generate natural German sentence describing the EKO state
     */
    fun toSentence(): String = buildString {
        if (valence == null) {
            append("Wähle deine Stimmung...")
            return@buildString
        }

        // Line 1: "Fühle mich [intensität] [valenz] wegen [situation]."
        append("Fühle mich ")
        intensity?.let { append("${it.sentencePart} ") }
        append(valence.sentencePart)
        situation?.let { append(" wegen ${it.sentencePart}") }
        append(".")

        // Line 2: "[Richtung] [Bedarf], [Stil] [Umfang]."
        if (direction != null && need != null) {
            append(" ")
            append(direction.sentencePart)
            append(" ")
            append(need.sentencePart)
            if (style != null || scope != null) {
                append(", ")
                style?.let { append(it.sentencePart) }
                scope?.let { 
                    if (style != null) append(" & ")
                    append(it.sentencePart) 
                }
            }
            append(".")
        }
    }

    /**
     * Current editing section based on state
     */
    val currentSection: EkoSection get() = when {
        valence == null -> EkoSection.VALENCE
        situation == null -> EkoSection.SITUATION
        direction == null -> EkoSection.DIRECTION
        need == null -> EkoSection.NEED
        style == null && scope == null -> EkoSection.STYLE
        else -> EkoSection.COMPLETE
    }

    /**
     * Clear specific section and all following
     */
    fun clearFrom(section: EkoSection): EkoState = when (section) {
        EkoSection.VALENCE -> EkoState()
        EkoSection.INTENSITY -> copy(intensity = null)
        EkoSection.SITUATION -> copy(situation = null, direction = null, need = null, style = null, scope = null)
        EkoSection.DIRECTION -> copy(direction = null, need = null, style = null, scope = null)
        EkoSection.NEED -> copy(need = null, style = null, scope = null)
        EkoSection.STYLE -> copy(style = null, scope = null)
        EkoSection.SCOPE -> copy(scope = null)
        EkoSection.COMPLETE -> this
    }
}

/**
 * Sections of the EKO input flow
 */
enum class EkoSection {
    VALENCE,
    INTENSITY,
    SITUATION,
    DIRECTION,
    NEED,
    STYLE,
    SCOPE,
    COMPLETE
}

// Extension properties for sentence parts
val EkoValence.sentencePart: String get() = when (this) {
    EkoValence.VERY_POSITIVE -> "mega gut"
    EkoValence.POSITIVE -> "gut"
    EkoValence.NEUTRAL -> "neutral"
    EkoValence.NEGATIVE -> "nicht gut"
    EkoValence.VERY_NEGATIVE -> "sehr schlecht"
}

val EkoIntensity.sentencePart: String get() = when (this) {
    EkoIntensity.MILD -> "etwas"
    EkoIntensity.MEDIUM -> "ziemlich"
    EkoIntensity.STRONG -> "extrem"
}

val EkoSituation.sentencePart: String get() = when (this) {
    EkoSituation.SENSORY -> "Reizüberflutung"
    EkoSituation.PHYSICAL -> "körperlichem"
    EkoSituation.SOCIAL -> "sozialem"
    EkoSituation.TIME -> "Zeitdruck"
    EkoSituation.COGNITIVE -> "Verständnis"
    EkoSituation.ACHIEVEMENT -> "Leistung"
    EkoSituation.EXPECTATION -> "Erwartungen"
    EkoSituation.CHANGE -> "Veränderung"
    EkoSituation.WORK_IN_PROGRESS -> "laufender Arbeit"
}

val EkoDirection.sentencePart: String get() = when (this) {
    EkoDirection.NEED -> "Brauche"
    EkoDirection.SHARE -> "Teile"
}

val EkoNeed.sentencePart: String get() = when (this) {
    EkoNeed.IDEAS -> "Ideen"
    EkoNeed.EMPATHY -> "Empathie"
    EkoNeed.ASSESSMENT -> "Einschätzung"
    EkoNeed.INFORMATION -> "Infos"
    EkoNeed.ACTION -> "Handlung"
}

val EkoStyle.sentencePart: String get() = when (this) {
    EkoStyle.CRITICAL -> "kritisch"
    EkoStyle.BALANCED -> "ausgewogen"
    EkoStyle.HONEST -> "ehrlich"
    EkoStyle.SUPPORTIVE -> "ermutigend"
}

val EkoScope.sentencePart: String get() = when (this) {
    EkoScope.DETAILED -> "ausführlich"
    EkoScope.NORMAL -> "normal"
    EkoScope.COMPACT -> "kompakt"
}
