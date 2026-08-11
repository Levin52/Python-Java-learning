# --- FUTTER-RECHNER 2.0 (MIT KOSTEN & LOGIK) ---

# 1. Eingaben abfragen (Preise haben Kommastellen, daher float)
anzahl_tiere = int(input("Wie viele Tiere hast du? "))
futter_pro_tag_gramm = float(input("Wie viel Gramm frisst eins pro Tag? "))
preis_pro_kg = float(input("Wie viel kostet 1 kg Futter in Euro? "))

# 2. Verbrauch und Gesamtkosten berechnen
futter_monat_kg = (anzahl_tiere * futter_pro_tag_gramm * 30) / 1000
kosten_monat = futter_monat_kg * preis_pro_kg

# 3. Ausgaben anzeigen
print("\n---------------------------------------")
print(
    f"Deine {anzahl_tiere} Tiere verbrauchen im Monat ca."
    f" {futter_monat_kg:.2f} kg."
)
print(f"Das kostet dich im Monat ca. {kosten_monat:.2f} €.")

# 4. Die IF-Bedingung (Logik)
print("---------------------------------------")
if futter_monat_kg > 30:
  print("💡 TIPP: Bei über 30 kg Futter lohnt sich ein großer 25kg-Sack!")
else:
  print("✅ Dein Verbrauch ist überschaubar – normale Beutel reichen aus.")