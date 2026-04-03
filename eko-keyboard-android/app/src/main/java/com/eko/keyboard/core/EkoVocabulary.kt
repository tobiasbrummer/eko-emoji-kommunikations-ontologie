package com.eko.keyboard.core

/**
 * EKO v0.3.0 Vocabulary
 * Complete emoji ontology as sealed class hierarchy
 */

// ============================================
// CATEGORIES
// ============================================

enum class EkoCategory(val displayName: String) {
    MARKER("Marker"),
    VALENCE("Valenz"),
    INTENSITY("Stärke"),
    SITUATION("Situation"),
    DIRECTION("Richtung"),
    NEED("Bedarf"),
    STYLE("Stil"),
    SCOPE("Umfang"),
    RESPONSE("Antwort")
}

// ============================================
// BASE INTERFACE
// ============================================

interface EkoSymbol {
    val emoji: String
    val meaning: String
    val meaningChild: String
    val category: EkoCategory
}

// ============================================
// MARKER
// ============================================

enum class EkoMarker(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String = meaning
) : EkoSymbol {
    YARN("🧶", "Zeile 1: Innerer Zustand", "Wie geht's mir"),
    LABEL("🏷️", "Zeile 2: Bedarf/Auftrag", "Was brauche ich"),
    META("📖", "Meta: Frage zu EKO", "Frage über EKO");

    override val category = EkoCategory.MARKER
}

// ============================================
// VALENCE (Emotional tone)
// ============================================

enum class EkoValence(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String
) : EkoSymbol {
    VERY_POSITIVE("😄", "Sehr positiv", "Mega happy"),
    POSITIVE("😊", "Positiv", "Gut"),
    NEUTRAL("😐", "Neutral", "Weiß nicht / gemischt"),
    NEGATIVE("😔", "Negativ", "Nicht gut"),
    VERY_NEGATIVE("😠", "Sehr negativ", "Sauer / gestresst");

    override val category = EkoCategory.VALENCE
}

// ============================================
// INTENSITY
// ============================================

enum class EkoIntensity(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String
) : EkoSymbol {
    MILD("🟢", "Mild", "Ein bisschen"),
    MEDIUM("🟡", "Mittel", "Ziemlich"),
    STRONG("🔴", "Stark", "Extrem");

    override val category = EkoCategory.INTENSITY
}

// ============================================
// SITUATION (Context)
// ============================================

enum class EkoSituation(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String
) : EkoSymbol {
    SENSORY("⚡", "Sensorisch (Licht, Lärm, Reize)", "Zu laut / zu hell"),
    PHYSICAL("🩹", "Körperlich (Schmerz, Krankheit)", "Tut weh"),
    SOCIAL("👥", "Sozial (Menschen, Beziehungen)", "Mit anderen"),
    TIME("⏰", "Zeit (Deadline, Druck)", "Keine Zeit"),
    COGNITIVE("🧠", "Kognitiv (Verstehen, Denken)", "Versteh nicht"),
    ACHIEVEMENT("🥇", "Leistung (Erfolg, Arbeit)", "Geschafft!"),
    EXPECTATION("💭", "Erwartung (Hoffnung, Enttäuschung)", "Anders als gedacht"),
    CHANGE("🍂", "Veränderung", "Etwas ändert sich"),
    WORK_IN_PROGRESS("🔧", "Arbeit / In Progress", "Arbeite dran");

    override val category = EkoCategory.SITUATION
}

// ============================================
// DIRECTION (Input/Output)
// ============================================

enum class EkoDirection(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String
) : EkoSymbol {
    NEED("🤲", "Ich brauche (Input)", "Gib mir"),
    SHARE("🫴", "Ich teile (Output)", "Ich gebe");

    override val category = EkoCategory.DIRECTION
}

// ============================================
// NEED (What is needed)
// ============================================

enum class EkoNeed(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String
) : EkoSymbol {
    IDEAS("💡", "Gedanken / Ideen", "Lass uns überlegen"),
    EMPATHY("❤️", "Gefühl / Empathie", "Einfach zuhören"),
    ASSESSMENT("🔮", "Einschätzung / Rat", "Was denkst du?"),
    INFORMATION("📚", "Information", "Erklär mir das"),
    ACTION("🛠️", "Handlung", "Mach bitte");

    override val category = EkoCategory.NEED
}

// ============================================
// STYLE (Response style)
// ============================================

enum class EkoStyle(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String = meaning
) : EkoSymbol {
    CRITICAL("🔍", "Kritisch", "Hinterfrage"),
    BALANCED("⚖️", "Ausgewogen", "Pro und Contra"),
    HONEST("🛡️", "Ehrlich", "Keine Beschönigung"),
    SUPPORTIVE("🤝", "Unterstützend", "Ermutigend");

    override val category = EkoCategory.STYLE
}

// ============================================
// SCOPE (Response length)
// ============================================

enum class EkoScope(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String
) : EkoSymbol {
    DETAILED("🐌", "Ausführlich", "Alles erklären"),
    NORMAL("🐇", "Normal", "Standard"),
    COMPACT("🐎", "Kompakt", "Nur das Wichtigste");

    override val category = EkoCategory.SCOPE
}

// ============================================
// RESPONSE (For receiver)
// ============================================

enum class EkoResponse(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String = meaning
) : EkoSymbol {
    UNDERSTOOD("✔️", "Verstanden"),
    UNDERSTOOD_QUESTION("✔️❓", "Verstanden, Nachfrage"),
    UNDERSTOOD_CANNOT("✔️❌", "Verstanden, kann nicht helfen"),
    NOT_UNDERSTOOD("❓", "Nicht verstanden"),
    CANNOT_HELP("❌", "Kann nicht helfen");

    override val category = EkoCategory.RESPONSE
}

enum class EkoConfidence(
    override val emoji: String,
    override val meaning: String,
    override val meaningChild: String = meaning
) : EkoSymbol {
    CONFIDENT("🤖🟢", "Sicher"),
    UNCERTAIN("🤖🟡", "Unentschlossen"),
    SPECULATIVE("🤖🔴", "Unsicher");

    override val category = EkoCategory.RESPONSE
}

// ============================================
// HELPER: Get all symbols by category
// ============================================

object EkoVocabulary {
    fun getSymbolsForCategory(category: EkoCategory): List<EkoSymbol> = when (category) {
        EkoCategory.MARKER -> EkoMarker.entries
        EkoCategory.VALENCE -> EkoValence.entries
        EkoCategory.INTENSITY -> EkoIntensity.entries
        EkoCategory.SITUATION -> EkoSituation.entries
        EkoCategory.DIRECTION -> EkoDirection.entries
        EkoCategory.NEED -> EkoNeed.entries
        EkoCategory.STYLE -> EkoStyle.entries
        EkoCategory.SCOPE -> EkoScope.entries
        EkoCategory.RESPONSE -> EkoResponse.entries + EkoConfidence.entries
    }

    fun getAllSymbols(): List<EkoSymbol> = EkoCategory.entries.flatMap { getSymbolsForCategory(it) }

    fun findByEmoji(emoji: String): EkoSymbol? = getAllSymbols().find { it.emoji == emoji }

    /** Categories for keyboard input (not response) */
    val inputCategories = listOf(
        EkoCategory.MARKER,
        EkoCategory.VALENCE,
        EkoCategory.INTENSITY,
        EkoCategory.SITUATION,
        EkoCategory.DIRECTION,
        EkoCategory.NEED,
        EkoCategory.STYLE,
        EkoCategory.SCOPE
    )
}
