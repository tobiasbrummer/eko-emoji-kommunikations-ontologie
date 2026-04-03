package com.eko.keyboard.core

/**
 * EKO Decoder - Converts parsed sequences to human-readable descriptions
 */
object EkoDecoder {

    /**
     * Decoded EKO sequence with human-readable text
     */
    data class DecodedSequence(
        val parsed: EkoParser.ParsedSequence,
        val line1Description: String,
        val line2Description: String?,
        val fullDescription: String,
        val childFriendlyDescription: String
    )

    /**
     * Decode a parsed sequence into human-readable format
     */
    fun decode(parsed: EkoParser.ParsedSequence): DecodedSequence {
        // Line 1: Valence + Intensity + Situation
        val valenceText = parsed.valence.meaning
        val intensityText = parsed.intensity?.let { " (${it.meaning})" } ?: ""
        val situationText = parsed.situation.meaning
        
        val line1 = if (parsed.isMeta) {
            "Meta-Frage: $valenceText$intensityText, $situationText"
        } else {
            "$valenceText$intensityText + $situationText"
        }

        // Line 2: Direction + Need + Style + Scope
        val line2 = if (parsed.hasLine2) {
            buildString {
                append(parsed.direction!!.meaning)
                append(": ")
                append(parsed.need!!.meaning)
                parsed.style?.let { append(", ${it.meaning}") }
                parsed.scope?.let { append(", ${it.meaning}") }
            }
        } else null

        // Full description
        val full = if (line2 != null) {
            "🧶 $line1\n🏷️ $line2"
        } else {
            "🧶 $line1"
        }

        // Child-friendly version
        val childLine1 = buildString {
            append(parsed.valence.meaningChild)
            parsed.intensity?.let { append(" (${it.meaningChild})") }
            append(" wegen: ")
            append(parsed.situation.meaningChild)
        }
        
        val childLine2 = if (parsed.hasLine2) {
            buildString {
                append(parsed.direction!!.meaningChild)
                append(": ")
                append(parsed.need!!.meaningChild)
            }
        } else null

        val childFull = if (childLine2 != null) {
            "$childLine1 / $childLine2"
        } else {
            childLine1
        }

        return DecodedSequence(
            parsed = parsed,
            line1Description = line1,
            line2Description = line2,
            fullDescription = full,
            childFriendlyDescription = childFull
        )
    }

    /**
     * Decode text containing EKO and return all decoded sequences
     */
    fun decodeText(text: String): List<DecodedSequence> {
        return EkoParser.parse(text).map { decode(it) }
    }

    /**
     * Decode first EKO sequence in text
     */
    fun decodeFirst(text: String): DecodedSequence? {
        return EkoParser.parseFirst(text)?.let { decode(it) }
    }

    /**
     * Generate suggested response based on EKO signal
     */
    fun suggestResponse(parsed: EkoParser.ParsedSequence): String {
        return when {
            // Has explicit need
            parsed.hasLine2 -> when (parsed.need) {
                EkoNeed.IDEAS -> "Brainstorme, biete Ideen an"
                EkoNeed.EMPATHY -> "Zuhören und validieren, keine Lösungen"
                EkoNeed.ASSESSMENT -> "Klare Einschätzung geben"
                EkoNeed.INFORMATION -> "Erklären, informieren"
                EkoNeed.ACTION -> "Konkrete Handlung ausführen"
                null -> "Auf Bedarf eingehen"
            }
            // Only Line 1 - infer from valence
            parsed.valence == EkoValence.VERY_POSITIVE || 
            parsed.valence == EkoValence.POSITIVE -> "Mitfreuen, bestätigen"
            
            parsed.valence == EkoValence.NEGATIVE || 
            parsed.valence == EkoValence.VERY_NEGATIVE -> "Empathie anbieten, da sein"
            
            else -> "Nachfragen, was gebraucht wird"
        }
    }
}
