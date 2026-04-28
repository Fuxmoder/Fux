package Fux;

import java.io.Serializable;

public class LernenObject implements Serializable {
    
    String titel;
    String FragenList[];
    String AntwortenList[];
    int nextFreeIndex;
    int Wert;  //variable gibt an wie oft diese Frage in der Lernenfunktion wiederholt werden soll. Höher entspricht weniger oft.
    
    
    public LernenObject(String titel) {
        this.titel = titel;
        this.FragenList = new String[10];
        this.AntwortenList = new String[10];
        this.nextFreeIndex = 0;
        this.Wert =0;
    }
    
    public void addQuestion(String frage, String antwort) {
        
        if (FragenList.length == nextFreeIndex + 1) {
            addSize();
        }
        
        FragenList[nextFreeIndex] = frage;
        AntwortenList[nextFreeIndex] = antwort;
        nextFreeIndex++;
    }
    
    public void deleteQuestion(int auswahl) {
        String [] NewArray1 = new String [FragenList.length];
        String [] NewArray2 = new String [AntwortenList.length];
        
        for (int i = 0; i < FragenList.length; i++) {
            if (i < auswahl) {
                NewArray1[i] = FragenList[i];
                NewArray2[i] = AntwortenList[i];
            }
            if (i == auswahl) {
                NewArray1[i] = FragenList[i+1];
                NewArray2[i] = AntwortenList[i+1];
            }
            if (i > auswahl) {
                NewArray1[i] = FragenList[i+1];
                NewArray2[i] = AntwortenList[i+1];
            }            
        }
        FragenList = NewArray1;
        AntwortenList = NewArray2;
    }
    
    
    private void addSize() {
        int newSize = (nextFreeIndex + 10);
        String [] NewArray1 = new String[newSize];
        String [] NewArray2 = new String[newSize];
        
        for (int i = 0; i <= nextFreeIndex; i++) {
            NewArray1[i] = FragenList[i];
            NewArray2[i] = AntwortenList[i];
            FragenList = NewArray1;
            AntwortenList = NewArray2;
        }
    }
}
