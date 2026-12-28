package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.fail;

public class DictionaryTest {
    private Dictionary dictionary;
    @BeforeEach
    void setup() {
        dictionary = new Dictionary();
    }

    @Test
    void testHinzufuegen() {
        boolean erfolg = dictionary.hinzufuegen("Apfel", "apple");
        assertTrue(erfolg, "Die Vokabel sollte hinzugefügt werden");
    }

    @Test
    void testHinzufuegenDoppelt() {
        dictionary.hinzufuegen("Apfel", "apple");
        boolean erfolgDoppelt = dictionary.hinzufuegen("Apfel", "apple");
        assertFalse(erfolgDoppelt, "Die Vokabel sollte nicht doppelt hinzugefügt werden");
    }

    @Test
    void testLoeschenDeutsch() {
        dictionary.hinzufuegen("Apfel", "apple");
        assertTrue(dictionary.loeschen("Apfel"), "Das Wort sollte gelöscht werden");
        assertFalse(dictionary.loeschen("Apfel"), "Das Wort sollte nicht da sein");
    }

    @Test
    void testLoeschenNichtVorhanden(){
        assertFalse(dictionary.loeschen("Apfel"), "Das Wort sollte nicht da sein");
    }

    @Test
    void testLoeschenEnglisch() {
        dictionary.hinzufuegen("Apfel", "apple");
        assertTrue(dictionary.loeschen("apple"), "Das Wort sollte gelöscht werden");
        assertFalse(dictionary.loeschen("apple"), "Das Wort sollte nicht da sein");
    }

    @Test
    void testGetWoerter() {
        //Weiß nicht wie das geht
    }

    @Test
    void testSpeichernLaden() {
        //Weiß nicht wie das geht
    }

    @Test
    void testSpeicherLadenLeereDatei() {
        //Weiß nicht wie das geht
    }

    @Test
    void testSpeicherLadenUngeultigeDatei() {
        //Weiß nicht wie das geht
    }

}