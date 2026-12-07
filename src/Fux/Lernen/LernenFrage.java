package Lernen;


//enhält die Antwort zur Frage und den Wert wie oft die Frage in folge richtig beantwortet wurde
public class LernenFrage {
    public String frage;
    public int wert;
    public LernenFrage(String s) {
        this.frage = s;
        this.wert = 0;
    }
    public void richtig() {
        wert++;
    }
    public void falsch() {
        wert = 0;
    }
    }
