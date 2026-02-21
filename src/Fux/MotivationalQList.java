package Fux;
import java.io.Serializable;

public class MotivationalQList implements Serializable {
    
    protected MotivationalQs[] ArrList;
    protected int nextFreeIndex;
    
    public MotivationalQList() {
        this.ArrList = new MotivationalQs[10];
        this.nextFreeIndex = 0;
    }

    public void AddToList(String a) {
        
        if (nextFreeIndex == (ArrList.length- 1)) {
            addSize();
        }
        
        MotivationalQs b = new MotivationalQs(a);
       ArrList[nextFreeIndex] = b;
       nextFreeIndex++;
       PrintList();
    }
    
    public void DeleteFromList(int auswahl) {
        MotivationalQs[] NewArray = new MotivationalQs[ArrList.length];
        for (int i = 0; i < auswahl; i++) {
            NewArray[i] = ArrList[i];
        }
        for (int i = auswahl+1; i <= nextFreeIndex-1; i++) {
            NewArray[i-1] = ArrList[i];
        }
        nextFreeIndex--;
        ArrList = NewArray;
    }
    
    private void addSize() {
        int newSize = (nextFreeIndex + 10);
        MotivationalQs [] NewArray = new MotivationalQs[newSize];
        
        for (int i = 0; i <= nextFreeIndex; i++) {
            NewArray[i] = ArrList[i];
            ArrList = NewArray;
        }
    }
    
    public void PrintList() {
        for ( int i = 0; i < ArrList.length; i++) {
            if (ArrList[i] != null) {
                System.out.println(ArrList[i].getEntry());
            }
        }
    }
    
    }
