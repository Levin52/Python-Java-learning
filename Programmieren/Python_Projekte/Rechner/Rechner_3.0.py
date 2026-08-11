# --- FUTTER-RECHNER 3.0 (MIT WHILE-SCHLEIFE) ---

weitermachen = "ja"

# Solange in 'weitermachen' das Wort "ja" steht, wiederholt sich alles eingerückte
while weitermachen.lower() == "ja":
  print("\n=======================================")
  print("🐾 NEUE BERECHNUNG")
  print("=======================================")

  # 1. Eingaben
  anzahl_tiere = int(input("Wie viele Tiere hast du? "))
  futter_pro_tag_gramm = float(input("Wie viel Gramm frisst eins pro Tag? "))
  preis_pro_kg = float(input("Wie viel kostet 1 kg Futter in Euro? "))

  # 2. Berechnung
  futter_monat_kg = (anzahl_tiere * futter_pro_tag_gramm * 30) / 1000
  kosten_monat = futter_monat_kg * preis_pro_kg

  # 3. Ausgaben & Logik
  print("\n---------------------------------------")
  print(
      f"Deine {anzahl_tiere} Tiere verbrauchen im Monat ca."
      f" {futter_monat_kg:.2f} kg."
  )
  print(f"Das kostet dich im Monat ca. {kosten_monat:.2f} €.")

  if futter_monat_kg > 30:
    print("💡 TIPP: Bei über 30 kg Futter lohnt sich ein großer 25kg-Sack!")

  # 4. Abfrage am Ende jedes Durchlaufs
  print("---------------------------------------")
  weitermachen = input("Möchtest du noch ein Tier berechnen? (ja/nein): ")

# Dieser Code steht AUßERHALB der Schleife (nicht eingerückt) und kommt erst am Ende
print("\n👋 Danke fürs Nutzen! Bis zum nächsten Mal.")