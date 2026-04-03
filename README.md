# EKO -- Emoji-Kommunikations-Ontologie

+doc:readme +project:eko

Modular protocol for explicit, accessible communication between humans and between humans and AI systems. Based on Russell's Circumplex Model, the Double Empathy Problem, and Nonviolent Communication principles.

## Contents

### `eko-v0.3.0/`

The EKO specification (v0.3.0):

- `eko-v0.3.0.md` -- Full ontology: signal structure, emoji roles, combination rules
- `eko-v0.3.0-systemprompt.md` -- System prompt for AI systems to understand and produce EKO

### `eko-keyboard-android/`

Android keyboard app for composing EKO sequences:

- Custom emoji keyboard with live preview
- Share target for decoding EKO from text
- Built with Kotlin/Gradle, runs in distrobox for development

## Design Principles

- **Two-line metaphor:** Chaos -> Order
- **Modular:** Few base elements combine into many meanings
- **Unambiguous:** Each emoji has exactly one role
- **Universal:** Geometric symbols render identically everywhere
- **Child-friendly:** 5 faces, traffic light colors, animal speeds

## License

CC BY-SA 4.0
