# --- DEIN ERSTER FUTTER-RECHNER ---

# 1. Wir fragen nach der Anzahl und dem Tagesbedarf
anzahl_tiere = int(input("Wie viele Tiere hast du? "))
futter_pro_tag_gramm = float(input("Wie viel Gramm frisst eins pro Tag? "))

# 2. Wir rechnen das für 30 Tage aus und wandeln Gramm in Kilo um (geteilt durch 1000)
futter_monat_kg = (anzahl_tiere * futter_pro_tag_gramm * 30) / 1000

# 3. Wir geben das Ergebnis aus!
print("---------------------------------------")
print(f"Deine {anzahl_tiere} Tiere verbrauchen im Monat ca. {futter_monat_kg:.2f} kg Futter!")