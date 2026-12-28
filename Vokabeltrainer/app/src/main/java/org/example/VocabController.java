package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class VocabController {
    @FXML private TextField nameDownload;
    @FXML private TextField germanField;
    @FXML private TextField englishField;
    @FXML private TextField deleteField;

    @FXML private Button confirmButton1;
    @FXML private Button confirmButton2;
    @FXML private Button loadDictionary;
    @FXML private Button saveDictionary;

    @FXML private Label stateLabel1;
    @FXML private Label stateLabel2;
    @FXML private Label stateLabel3;
    @FXML private ListView<String> vocabularyList;

    @FXML private Label questionLabel;          // WORT Feld
    @FXML private Label directionLabel;         // "from German to English" Feld
    @FXML private TextField translationField;    // answer Eingabefeld
    @FXML private Label trainerResultLabel;     // "Correct/Incorrect"

    private final Dictionary dictionary = new Dictionary();

    private String currentCorrectAnswer = "";
    private boolean isDeutschNachEnglisch = true;
    private boolean naechsterKlickLaedtWort = false;

    @FXML
    private void initialize(){
        if (trainerResultLabel != null) trainerResultLabel.setText("");
        if (questionLabel != null) questionLabel.setText("Lade ein Wörterbuch!");
        aktualisieren();

    }

    @FXML
    private void onConfirmAdd() {
        String german = germanField.getText();
        String english = englishField.getText();

        if (german.isEmpty() || english.isEmpty()) {
            stateLabel1.setText("Bitte beide Felder ausfüllen!");
            return;
        }

        boolean added = dictionary.hinzufuegen(german, english);
        if (!added) {
            stateLabel1.setText("Vokabel existiert bereits!");
            stateLabel1.setTextFill(Color.RED);
        } else {
            stateLabel1.setText("Vokabel gespeichert!");
            stateLabel1.setTextFill(Color.GREEN);
            germanField.clear();
            englishField.clear();
            aktualisieren();

            if (currentCorrectAnswer.isEmpty()) {
                waehleNaechsteVokabel();
            }
        }
    }
    private void aktualisieren() {
        // Liste leeren und neu befüllen
        vocabularyList.getItems().clear();

        if (dictionary.getWoerter() != null) {
            for (String deutsch : dictionary.getWoerter().keySet()) {
                String eintrag = deutsch + " - " + dictionary.getWoerter().get(deutsch);
                vocabularyList.getItems().add(eintrag);
            }
        }
    }

    @FXML
    private void onDelete() {
        // Nutzen wir das dafür vorgesehene 'deleteField' oder das 'germanField'
        String wort = deleteField.getText().isEmpty() ? germanField.getText() : deleteField.getText();

        if (wort.isEmpty()) {
            stateLabel2.setText("Bitte Feld zum Löschen ausfüllen!");
            stateLabel2.setTextFill(Color.RED);
            return;
        }

        boolean geloescht = dictionary.loeschen(wort);

        if (geloescht) {
            stateLabel2.setText("Vokabel gelöscht!");
            stateLabel2.setTextFill(Color.GREEN);
            deleteField.clear();
            aktualisieren(); // Ansicht nach dem Löschen updaten
        } else {
            stateLabel2.setText("Vokabel nicht gefunden!");
            stateLabel2.setTextFill(Color.RED);
        }
    }

    @FXML
    private void onSave() {
        try {
            dictionary.speichern("woerterbuch.txt");
            stateLabel3.setText("Datei gespeichert!");
            stateLabel3.setTextFill(Color.GREEN);
        } catch (Exception e) {
            stateLabel3.setText("Fehler beim Speichern!");
            stateLabel3.setTextFill(Color.RED);
        }
    }

    @FXML
    private void onLoad() {
        try {
            dictionary.laden("woerterbuch.txt");
            stateLabel3.setText("Datei geladen!");
            stateLabel3.setTextFill(Color.GREEN);
            aktualisieren(); // Geladene Vokabeln in der Liste anzeigen
            waehleNaechsteVokabel();
        } catch (Exception e) {
            stateLabel3.setText("Fehler beim Laden!");
            stateLabel3.setTextFill(Color.RED);
        }
    }
    @FXML
    private void switchDirection() {
        if (isDeutschNachEnglisch) {
            isDeutschNachEnglisch = false;
            directionLabel.setText("from German to English");
        } else {
            isDeutschNachEnglisch = true;
            directionLabel.setText("from English to German");
        }
        
        naechsterKlickLaedtWort = false;
        waehleNaechsteVokabel();
    }

    /**
     * Hilfsmethode, um eine zufällige Vokabel zu bestimmen
     */
    private void waehleNaechsteVokabel() {
        trainerResultLabel.setText(""); 
        translationField.clear();       
        naechsterKlickLaedtWort = false;

        String deWort = dictionary.getRandomGermanWord();

        if (deWort == null) {
            questionLabel.setText("Keine Vokabeln vorhanden!");
            return;
        }

        if (isDeutschNachEnglisch) {
            questionLabel.setText(deWort);
            currentCorrectAnswer = dictionary.getUebersetzung(deWort, true);
        } else {
            String enWort = dictionary.getUebersetzung(deWort, true);
            questionLabel.setText(enWort);
            currentCorrectAnswer = deWort;
        }
    }

    @FXML
    private void onCheckTranslation() {
        
        if (naechsterKlickLaedtWort) {
            waehleNaechsteVokabel();
            return;
        }

        String userInput = translationField.getText().trim();

        if (currentCorrectAnswer.isEmpty()) {
            trainerResultLabel.setText("Bitte lade zuerst ein Wörterbuch!");
            trainerResultLabel.setTextFill(Color.ORANGE);
            return;
        }

        if (userInput.isEmpty()) {
            trainerResultLabel.setText("Bitte gib eine Übersetzung ein!");
            trainerResultLabel.setTextFill(Color.ORANGE);
            return;
        }

        // Überprüfung (Groß- und Kleinschreibung wird ignoriert)
        if (userInput.equalsIgnoreCase(currentCorrectAnswer)) {
            trainerResultLabel.setText("Richtig! (Nochmal Confirm drücken für nächstes Wort)");
            trainerResultLabel.setTextFill(Color.GREEN);
        } else {
            trainerResultLabel.setText("Falsch! Richtig: " + currentCorrectAnswer + " (Confirm drücken für neues Wort)");
            trainerResultLabel.setTextFill(Color.RED);
        }
        
        // Sagt dem Programm, dass beim nächsten Klick weitergeblättert werden soll
        naechsterKlickLaedtWort = true;
    }

}  
        


