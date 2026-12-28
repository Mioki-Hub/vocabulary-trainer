package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
//import java.util.ArrayList;
import java.util.HashMap;


public class Dictionary {
    private HashMap<String, String> woerter = new HashMap<>();
    public boolean hinzufuegen(String deutsch, String englisch) {

        if (woerter.containsKey(deutsch)) {    // Exeption fehlt
            return false;
        }

        woerter.put(deutsch, englisch);
        return true;
    }

    public boolean loeschen(String wort) {

        if (woerter.containsKey(wort)) {
            woerter.remove(wort);
            return true;
        }

        String gefunden = null;

        for (String deutsch : woerter.keySet()) {            // Was ist das1?

            if (woerter.get(deutsch).equals(wort)) {
                gefunden = deutsch;
                break;
            }
        }

        if (gefunden != null) {                   
            woerter.remove(gefunden);
            return true;
        }
                                            
        return false;
    }
    public HashMap<String, String> getWoerter() {
        return woerter;
    }

    public void speichern(String datei) throws IOException {

        PrintWriter writer = new PrintWriter(datei);

        for (String deutsch : woerter.keySet()) {
            writer.println(deutsch + ";" + woerter.get(deutsch));
        }

        writer.close();
    }

    public void laden(String datei) throws IOException {

        woerter.clear();

        BufferedReader reader =
                new BufferedReader(new FileReader(datei));

        String zeile;

        while ((zeile = reader.readLine()) != null) {

            String[] teile = zeile.split(";");

            if (teile.length == 2) {
                woerter.put(teile[0], teile[1]);
            }
        }

        reader.close();
    }

    public String getRandomGermanWord() {
        
        // Falls das Wörterbuch leer ist, können wir kein Wort zurückgeben
        if (woerter.isEmpty()) {
            return null;
        }
        
        // Wir machen aus den deutschen Wörtern (den Keys) eine Liste...
        java.util.List<String> keys = new java.util.ArrayList<>(woerter.keySet());
        
        // ...und ziehen mit einem Zufallsgenerator einen zufälligen Index heraus
        int randomIndex = new java.util.Random().nextInt(keys.size());
        
        // Gibt das zufällige deutsche Wort zurück
        return keys.get(randomIndex);
    }

    //finden der Übersetzungsrichtung
    public String getUebersetzung(String wort, boolean vonDeutschNachEnglisch) {
        if (vonDeutschNachEnglisch) {
            // Deutsch -> Englisch
            // Wir können das englische Wort einfach direkt aus der Map laden
            return woerter.get(wort);
        } else {
            // Richtung: Englisch -> Deutsch
            // Da Englisch der Wert (Value) ist, müssen wir alle Einträge durchsuchen
            for (String deutsch : woerter.keySet()) {
                if (woerter.get(deutsch).equalsIgnoreCase(wort)) {
                    return deutsch; // Deutsches Wort gefunden!
                }
            }
        }
        return null; // Nichts gefunden
    }
    
}
