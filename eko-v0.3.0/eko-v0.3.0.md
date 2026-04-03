# Emoji-Kommunikations-Ontologie (EKO)

**Version:** 0.3.0  
**Stand:** Januar 2025  
**Lizenz:** CC BY-SA 4.0

---

## Übersicht

Die Emoji-Kommunikations-Ontologie (EKO) ist ein modulares Protokoll für explizite, barrierefreie Kommunikation zwischen Menschen und zwischen Menschen und KI-Systemen.

### Design-Prinzipien

- **Zwei-Zeilen-Metapher:** Chaos (🧶) → Ordnung (🏷️)
- **Modular:** Wenige Basis-Elemente kombinieren sich zu vielen Bedeutungen
- **Eindeutig:** Jedes Emoji hat genau eine Rolle
- **Universal:** Geometrische Symbole (🟢🟡🔴) rendern überall gleich
- **Kindgerecht:** 5 Gesichter, Ampelfarben, Tier-Geschwindigkeiten

### Theoretische Grundlage

- Russell's Circumplex Model (Valenz × Arousal)
- Double Empathy Problem (Milton, 2012)
- Gewaltfreie Kommunikation (Rosenberg)

---

## Signal-Struktur

### Die Metapher

```
🧶 ...     ← Das Knäuel: Gefühl, Chaos, innerer Zustand
🏷️ ...     ← Das Label: Auftrag, Struktur, was ich brauche
```

**Zeile 1 (🧶):** Rohdaten - Was ist los? Wie fühle ich mich?  
**Zeile 2 (🏷️):** Verarbeitung - Was soll damit passieren?

### Formale Struktur

```
🧶 [VALENZ][INTENSITÄT?] [SITUATION]     ← Pflicht
🏷️ [BEDARF] [STIL?][UMFANG?]             ← Optional
```

### Beispiele

**Minimal (nur Zustand teilen):**
```
🧶 😄🔴 🥇
```
= Mega happy wegen Leistung

**Mit Bedarf:**
```
🧶 😠🔴 ⏰
🏷️ 🤲🔮 🔍🐎
```
= Extrem gestresst, Zeitdruck / Brauche Einschätzung, kritisch & kompakt

**Einzeiler-Fallback (funktioniert auch):**
```
🧶 😠🔴 ⏰ 🏷️ 🤲🔮 🔍🐎
```

### Meta-Signal

Für Gespräche über EKO selbst:
```
🧶📖 😐🟢 🧠
🏷️ 🤲📚
```
= Meta + Neutral + Kognitiv / Brauche Information über EKO

---

## Zeile 1: Das Knäuel (🧶)

### Start-Marker

| Symbol | Bedeutung |
|--------|-----------|
| 🧶 | EKO-Signal Zeile 1: Mein innerer Zustand |
| 🧶📖 | Meta: Frage zu EKO selbst |

### VALENZ

Beschreibt die emotionale Grundstimmung.

| Emoji | Bedeutung | Kindgerecht |
|-------|-----------|-------------|
| 😄 | Sehr positiv | Mega happy |
| 😊 | Positiv | Gut |
| 😐 | Neutral | Weiß nicht / gemischt |
| 😔 | Negativ | Nicht gut |
| 😠 | Sehr negativ | Sauer / gestresst |

### INTENSITÄT

Modifiziert die Valenz. Folgt direkt auf das Gesicht.

| Emoji | Stufe | Bedeutung |
|-------|-------|-----------|
| 🟢 | Mild | Vorhanden, aber im Rahmen |
| 🟡 | Mittel | Spürbar, Zeit für Pause |
| 🔴 | Stark | Extrem, zu viel |

**Kombinationen:**
```
😄🟢  = Leicht fröhlich
😄🟡  = Ziemlich glücklich  
😄🔴  = Überglücklich / Euphorie

😠🟢  = Leicht genervt
😠🟡  = Ziemlich gestresst
😠🔴  = Extrem wütend / am Limit
```

**Ohne Intensität:** Neutrale Ausprägung

### SITUATION

Beschreibt den Kontext oder Auslöser.

| Emoji | Kontext | Kindgerecht |
|-------|---------|-------------|
| ⚡ | Sensorisch (Licht, Lärm, Reize) | Zu laut / zu hell |
| 🩹 | Körperlich (Schmerz, Krankheit) | Tut weh |
| 👥 | Sozial (Menschen, Beziehungen) | Mit anderen |
| ⏰ | Zeit (Deadline, Druck) | Keine Zeit |
| 🧠 | Kognitiv (Verstehen, Denken) | Versteh nicht |
| 🥇 | Leistung (Erfolg, Arbeit) | Geschafft! |
| 💭 | Erwartung (Hoffnung, Enttäuschung) | Anders als gedacht |
| 🍂 | Veränderung | Etwas ändert sich |
| 🔧 | Arbeit / In Progress | Arbeite dran |

---

## Zeile 2: Das Label (🏷️) - Optional

### Start-Marker

| Symbol | Bedeutung |
|--------|-----------|
| 🏷️ | EKO-Signal Zeile 2: Mein Bedarf / Auftrag |

### BEDARF

Was brauchst du? Besteht aus Richtung + Was.

**Richtung:**

| Emoji | Bedeutung |
|-------|-----------|
| 🤲 | Ich brauche etwas (Input zu mir) |
| 🫴 | Ich teile/gebe (Output von mir, kein Bedarf) |

**Was:**

| Emoji | Bedeutung | Kindgerecht |
|-------|-----------|-------------|
| 💡 | Gedanken / Ideen | Lass uns überlegen |
| ❤️ | Gefühl / Empathie | Einfach zuhören |
| 🔮 | Einschätzung / Rat | Was denkst du? |
| 📚 | Information | Erklär mir das |
| 🛠️ | Handlung | Mach bitte |

**Kombinationen:**
```
🤲💡  = Brauche Ideen
🤲❤️  = Brauche Empathie
🤲🔮  = Brauche Einschätzung
🤲📚  = Brauche Information
🤲🛠️  = Brauche Handlung

🫴💡  = Teile eine Idee
🫴❤️  = Teile ein Gefühl
```

### ANTWORTSTIL

| Emoji | Stil | Beschreibung |
|-------|------|--------------|
| 🔍 | Kritisch | Hinterfrage, zeige Schwächen |
| ⚖️ | Ausgewogen | Pro und Contra |
| 🛡️ | Ehrlich | Keine Beschönigung |
| 🤝 | Unterstützend | Ermutigend, validierend |

### ANTWORTUMFANG

| Emoji | Umfang | Beschreibung |
|-------|--------|--------------|
| 🐌 | Ausführlich | Detailliert, alle Aspekte |
| 🐇 | Normal | Standard-Antwort |
| 🐎 | Kompakt | Nur Kerninfo, kein Gelaber |

**Kombinationen Stil + Umfang:**
```
🔍🐎  = Kritisch + Kompakt
🤝🐌  = Unterstützend + Ausführlich
🛡️🐇  = Ehrlich + Normal
```

---

## Rückmeldung (Empfänger)

### Verständnis

| Emoji | Bedeutung |
|-------|-----------|
| ✔️ | Alles verstanden |
| ✔️❓ | Verstanden, aber Nachfrage |
| ✔️❌ | Verstanden, kann bei X nicht helfen |
| ❓ | Nicht verstanden |
| ❌ | Kann nicht helfen |

### LLM-Konfidenz

| Gruppe | Bedeutung |
|--------|-----------|
| 🤖🟢 | Sicher |
| 🤖🟡 | Unentschlossen |
| 🤖🔴 | Unsicher / spekulativ |

**Antwort-Format:**
```
[VERSTÄNDNIS] [KONFIDENZ?] [Antwort]
```

---

## Wenn Zeile 2 fehlt

Wenn nur 🧶-Zeile gesendet wird (kein 🏷️):

- **Positive Valenz (😄😊)** → Mitfreuen, bestätigen
- **Negative Valenz (😔😠)** → Empathie anbieten, da sein
- **Neutral (😐)** → Nachfragen was gebraucht wird

---

## Beispiele

### Beispiel 1: Deadline-Stress mit Bedarf

**User:**
```
🧶 😠🔴 ⏰
🏷️ 🤲🔮 🔍🐎
```

**Dekodiert:**
- 🧶: Sehr gestresst (extrem) + Zeitdruck
- 🏷️: Brauche Einschätzung + Kritisch + Kompakt

**LLM:**
```
✔️ 🤖🟢 Von 5 Tasks sind 2 kritisch. Fokus: API und Deployment. Rest kann warten.
```

---

### Beispiel 2: Sensory Overload (Kind)

**Kind:**
```
🧶 😔🔴 ⚡
```

**Elternteil:**
```
✔️ Okay. Raus hier.
```

---

### Beispiel 3: Erfolg teilen

**User:**
```
🧶 😄🔴 🥇
```

**LLM:**
```
✔️ 🤖🟢 Mega! 🎉 Was hast du geschafft?
```

---

### Beispiel 4: Brainstorming

**User:**
```
🧶 😊🟢 🔧
🏷️ 🤲💡 🐌
```

**Dekodiert:**
- 🧶: Zufrieden + Arbeit/WIP
- 🏷️: Brauche Ideen + Ausführlich

**LLM:**
```
✔️ 🤖🟢 Cool, lass uns spinnen!

1. [Idee A mit Erklärung]
2. [Idee B mit Erklärung]
3. [Idee C mit Erklärung]

Was spricht dich an?
```

---

### Beispiel 5: Nur Empathie

**User:**
```
🧶 😔🟡 👥
🏷️ 🤲❤️
```

**LLM:**
```
✔️ 🤖🟢 Das klingt belastend. Ich bin da, wenn du reden willst.
```

---

### Beispiel 6: Körperliche Schmerzen

**User:**
```
🧶 😔🔴 🩹
🏷️ 🤲📚 🐎
```

**LLM:**
```
✔️ 🤖🟡 Bei starken Schmerzen: Arzt. Erste Hilfe: Kühlen, Hochlagern. (Kein Arzt!)
```

---

### Beispiel 7: Meta-Diskussion

**User:**
```
🧶📖 😐🟢 🧠
🏷️ 🤲🔮
```

**LLM:**
```
✔️ 🤖🟢 Was möchtest du über EKO besprechen?
```

---

### Beispiel 8: Idee teilen (kein Bedarf)

**User:**
```
🧶 😄🟡 💭
🏷️ 🫴💡
```

**LLM:**
```
✔️ 🤖🟢 Bin ganz Ohr!
```

---

### Beispiel 9: Einzeiler-Variante

**User:**
```
🧶 😠🟡 ⏰ 🏷️ 🤲🛠️ 🐎
```

**Dekodiert:**
- 🧶: Gestresst + Zeit
- 🏷️: Brauche Handlung + Kompakt

**LLM:**
```
✔️❓ Was soll ich tun?
```

---

## Schnellreferenz

```
ZEILE 1 (Pflicht):
🧶 [VALENZ][INTENSITÄT?] [SITUATION]

ZEILE 2 (Optional):
🏷️ [BEDARF] [STIL?][UMFANG?]

─────────────────────────────────────

MARKER:      🧶 (Chaos)  |  🏷️ (Ordnung)  |  📖 (Meta)

VALENZ:      😄 sehr positiv | 😊 positiv | 😐 neutral | 😔 negativ | 😠 sehr negativ

INTENSITÄT:  🟢 mild | 🟡 mittel | 🔴 stark

SITUATION:   ⚡ sensorisch | 🩹 körperlich | 👥 sozial | ⏰ zeit | 🧠 kognitiv
             🥇 leistung | 💭 erwartung | 🍂 veränderung | 🔧 wip

BEDARF:      🤲 brauche | 🫴 teile
             💡 ideen | ❤️ empathie | 🔮 einschätzung | 📚 info | 🛠️ handlung

STIL:        🔍 kritisch | ⚖️ ausgewogen | 🛡️ ehrlich | 🤝 unterstützend

UMFANG:      🐌 ausführlich | 🐇 normal | 🐎 kompakt

─────────────────────────────────────

ANTWORT:     ✔️/❓/❌ + 🤖🟢/🟡/🔴
```

**Inventar: 35 Symbole, 10 Konzepte**

---

## Changelog

### v0.3.0 (Januar 2025)
- **BREAKING:** Zwei-Zeilen-Struktur mit 🧶 (Chaos) und 🏷️ (Ordnung)
- **NEU:** Metapher wird funktional - nicht nur Logo, sondern Syntax
- **NEU:** Zeile 2 komplett optional
- **NEU:** Einzeiler-Fallback möglich
- **NEU:** 5 Valenz-Gesichter statt 20 Emotionen
- **NEU:** Ampel-System 🟢🟡🔴 für Intensität und Konfidenz
- **NEU:** Tier-Umfang 🐌🐇🐎 statt Dringlichkeit
- **NEU:** Bedarf als Richtung (🤲/🫴) + Was
- **ENTFERNT:** Starrer 🏷️🧶 Marker
- **ENTFERNT:** Positions-abhängige Interpretation
- Inventar: ~35 Symbole, ~10 Konzepte

### v0.2.0 (Januar 2025)
- Bidirektionale Kommunikation
- Rückmelde-Syntax
- Optionale Felder

### v0.1.0 (Januar 2025)
- Initiale Version

---

## Lizenz

Dieses Werk ist lizenziert unter einer [Creative Commons Namensnennung - Weitergabe unter gleichen Bedingungen 4.0 International Lizenz](https://creativecommons.org/licenses/by-sa/4.0/).

**Namensnennung:** Emoji-Kommunikations-Ontologie (EKO)
