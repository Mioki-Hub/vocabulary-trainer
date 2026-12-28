package org.example;

public class Vocabulary {
    private String german;
    private String english;

    public Vocabulary(String german, String english){
        this.german =german;
        this.english=english;
    }
    public String getGerman(){
        return german;
    }
    public String getEnglish(){
        return english;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vocabulary)) return false;
        Vocabulary other = (Vocabulary) o;
        return german.equals(other.german) && english.equals(other.english);
    }

    @Override
    public int hashCode() {
        int result = german.hashCode();
        result = 31 * result + english.hashCode();
        return result;
    }

    @Override
    public String toString(){
        return german +"-"+ english;
    }

}
