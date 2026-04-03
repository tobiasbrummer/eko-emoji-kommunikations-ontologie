package com.eko.keyboard.core

/**
 * EKO Parser - Extracts EKO sequences from text
 */
object EkoParser {

    // Variation selectors that can appear after emojis
    private const val VARIATION_SELECTORS = "\uFE0E\uFE0F"

    // All EKO emojis for pattern matching (base forms without variation selectors)
    private val VALENCE_EMOJIS = "😄😊😐😔😠"
    private val INTENSITY_EMOJIS = "🟢🟡🔴"
    private val SITUATION_EMOJIS = "⚡🩹👥⏰🧠🥇💭🍂🔧"
    private val DIRECTION_EMOJIS = "🤲🫴"
    private val NEED_EMOJIS = "💡❤🔮📚🛠"  // Base forms without variation selectors
    private val STYLE_EMOJIS = "🔍⚖🛡🤝"    // Base forms
    private val SCOPE_EMOJIS = "🐌🐇🐎"

    /** Remove variation selectors to normalize emoji matching */
    private fun normalizeEmojis(text: String): String = 
        text.replace(Regex("[$VARIATION_SELECTORS]"), "")

    /**
     * Regex pattern for EKO v0.3.0 sequences
     * 
     * Structure:
     * 🧶[📖]? [VALENZ][INTENSITÄT?][SITUATION] (🏷 [RICHTUNG][NEED] [STIL?][UMFANG?])?
     * Note: Using base emoji forms without variation selectors since input is normalized
     */
    private val EKO_PATTERN = Regex(
        """🧶(📖)?""" +                                           // Marker + optional Meta
        """[\s]*""" +                                              // Optional whitespace/newlines
        """([$VALENCE_EMOJIS])""" +                               // Valence (required)
        """([$INTENSITY_EMOJIS])?""" +                            // Intensity (optional, directly after)
        """[\s]*""" +                                              // Optional whitespace
        """([$SITUATION_EMOJIS])""" +                             // Situation (required)
        """(?:""" +                                                // Optional Line 2 group
            """[\s]*🏷[\s]*""" +                                   // Label marker (base form) with whitespace around
            """([$DIRECTION_EMOJIS])""" +                         // Direction (required in L2)
            """([$NEED_EMOJIS])""" +                              // Need (required in L2)
            """[\s]*""" +                                          // Optional whitespace
            """([$STYLE_EMOJIS])?""" +                            // Style (optional)
            """[\s]*""" +                                          // Optional whitespace between style/scope
            """([$SCOPE_EMOJIS])?""" +                            // Scope (optional)
        """)?""",                                                  // End optional Line 2
        RegexOption.DOT_MATCHES_ALL                                // Allow . to match newlines
    )


    /**
     * Parsed EKO sequence data class
     */
    data class ParsedSequence(
        val raw: String,
        val isMeta: Boolean,
        val valence: EkoValence,
        val intensity: EkoIntensity?,
        val situation: EkoSituation,
        val direction: EkoDirection?,
        val need: EkoNeed?,
        val style: EkoStyle?,
        val scope: EkoScope?,
        val startIndex: Int,
        val endIndex: Int
    ) {
        val hasLine2: Boolean get() = direction != null && need != null
    }

    /**
     * Parse text and extract all EKO sequences
     */
    fun parse(text: String): List<ParsedSequence> {
        // Normalize text to remove variation selectors
        val normalized = normalizeEmojis(text)
        
        return EKO_PATTERN.findAll(normalized).mapNotNull { match ->
            try {
                val (meta, valence, intensity, situation, direction, need, style, scope) = match.destructured

                ParsedSequence(
                    raw = match.value,
                    isMeta = meta.isNotEmpty(),
                    valence = EkoValence.entries.first { normalizeEmojis(it.emoji) == valence },
                    intensity = intensity.takeIf { it.isNotEmpty() }?.let { e ->
                        EkoIntensity.entries.first { normalizeEmojis(it.emoji) == e }
                    },
                    situation = EkoSituation.entries.first { normalizeEmojis(it.emoji) == situation },
                    direction = direction.takeIf { it.isNotEmpty() }?.let { e ->
                        EkoDirection.entries.first { normalizeEmojis(it.emoji) == e }
                    },
                    need = need.takeIf { it.isNotEmpty() }?.let { e ->
                        EkoNeed.entries.first { normalizeEmojis(it.emoji) == e }
                    },
                    style = style.takeIf { it.isNotEmpty() }?.let { e ->
                        EkoStyle.entries.first { normalizeEmojis(it.emoji) == e }
                    },
                    scope = scope.takeIf { it.isNotEmpty() }?.let { e ->
                        EkoScope.entries.first { normalizeEmojis(it.emoji) == e }
                    },
                    startIndex = match.range.first,
                    endIndex = match.range.last + 1
                )
            } catch (e: Exception) {
                null // Skip malformed sequences
            }
        }.toList()
    }

    /**
     * Check if text contains any EKO sequence
     */
    fun containsEko(text: String): Boolean = EKO_PATTERN.containsMatchIn(text)

    /**
     * Extract first EKO sequence or null
     */
    fun parseFirst(text: String): ParsedSequence? = parse(text).firstOrNull()
}
