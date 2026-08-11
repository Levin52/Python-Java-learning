# --- DEIN PERSONAL GYM- & OVERLOAD-RECHNER ---

print("=======================================")
print("🏋️ FIT-CHECKER: PROGRESSIVE OVERLOAD")
print("=======================================\n")

# 1. Eingaben für das Hanteltraining
uebung = input("Welche Übung hast du gemacht? (z.B. Kurzhantel Curls): ")
gewicht = float(input("Mit wie viel Kilo pro Hantel? (z.B. 15.0 oder 20.0): "))
saetze = int(input("Wie viele Sätze hast du absolviert?: "))
wiederholungen = int(input("Wie viele Wiederholungen im LETSZTEN Satz?: "))
ziel_wiederholungen = int(
    input("Was ist dein Wiederholungs-Ziel? (z.B. 12): ")
)

# 2. Gesamtes Bewegtes Volumen berechnen (Gewicht x Wiederholungen x Sätze)
gesamt_volumen = gewicht * wiederholungen * saetze

print("\n---------------------------------------")
print(f"📊 AUSWERTUNG FÜR: {uebung.upper()}")
print(f"Gesamt bewegtes Gewicht (Volumen): {gesamt_volumen:.1f} kg")
print("---------------------------------------")

# 3. Progressive Overload Logik mit `elif` (mehrere Stufen)
if wiederholungen >= ziel_wiederholungen:
  print("🔥 STARKE LEISTUNG! Ziel-Wiederholungen geknackt.")
  print("👉 TIPP: Zeit für Progressive Overload! Leg beim nächsten Mal")
  print("   1–2 kg mehr auf die Hantel oder mache einen Satz mehr.")

elif wiederholungen >= (ziel_wiederholungen - 2):
  print("💪 FAST DA! Du bist kurz vor der Zielgrenze.")
  print("👉 TIPP: Gewicht beibehalten. Nächstes Mal packst du die letzten")
  print("   Wiederholungen auch noch!")

else:
  print("⚙️ SOLIDE BASSIS. Muskelreiz gesetzt.")
  print("👉 TIPP: Behalte dieses Gewicht definitiv bei, bis die Technik")
  print("   und die Wiederholungszahl sauber sitzen.")