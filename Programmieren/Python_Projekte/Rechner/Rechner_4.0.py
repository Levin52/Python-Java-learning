# --- FUTTER-RECHNER 4.0 (MIT GESAMTSUMME) ---

weitermachen = "ja"

# WICHTIG: Die Gesamtsumme muss AUßERHALB der Schleife starten (auf 0 €)
gesamtkosten_alle_tiere = 0.0

while weitermachen.lower() == "ja":
  print("\n=======================================")
  print("🐾 NEUE BERECHNUNG")
  print("=======================================")

  # 1. Eingaben
  anzahl_tiere = int(input("Wie viele Tiere hast du? "))
  futter_pro_tag_gramm = float(input("Wie viel Gramm frisst eins pro Tag? "))
  preis_pro_kg = float(input("Wie viel kostet 1 kg Futter in Euro? "))

  # 2. Berechnung für diesen Durchlauf
  futter_monat_kg = (anzahl_tiere * futter_pro_tag_gramm * 30) / 1000
  kosten_monat = futter_monat_kg * preis_pro_kg

  # 3. DIE MAGISCHE ZEILE: Wir addieren die neuen Kosten zur Gesamtsumme
  gesamtkosten_alle_tiere = gesamtkosten_alle_tiere + kosten_monat

  # 4. Ausgaben für dieses spezifische Tier
  print("\n---------------------------------------")
  print(
      f"Diese {anzahl_tiere} Tiere verbrauchen im Monat ca."
      f" {futter_monat_kg:.2f} kg."
  )
  print(f"Das kostet dich im Monat ca. {kosten_monat:.2f} €.")

  if futter_monat_kg > 30:
    print("💡 TIPP: Bei über 30 kg Futter lohnt sich ein großer 25kg-Sack!")

  # 5. Schleifen-Abfrage
  print("---------------------------------------")
  weitermachen = input("Möchtest du noch ein Tier berechnen? (ja/nein): ")

# Dieser Teil kommt erst, wenn die Schleife BEENDET ist (ganz links eingerückt)
print("\n=======================================")
print(
    f"💰 GESAMTSUMME ALLER TIERE: {gesamtkosten_alle_tiere:.2f} € pro Monat"
)
print("=======================================")
print("👋 Danke fürs Nutzen! Dein Programm ist fertig.")