package Lernen;


//enhält die Antwort zur Frage und den Wert wie oft die Frage in folge richtig beantwortet wurde
public class LernenAntwort {
    public String antwort;
    public int wert;
    public LernenAntwort(String s) {
        this.antwort = s;
        this.wert = 0;
    }
    public void richtig() {
        wert++;
    }
    public void falsch() {
        wert = 0;
    }
    }
