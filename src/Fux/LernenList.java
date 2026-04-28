package Fux;

import java.io.Serializable;

// Arraylist of the LernenObjects to display in LernenWindow to choose the theme from

public class LernenList implements Serializable {
    
    public LernenObject lernenListArray[];
    public int nextFreeIndex;
    
    public LernenList() {
        this.lernenListArray = new LernenObject[10];
        this.nextFreeIndex = 0;
    }
    
    public int AddToList(LernenObject o) {
            if (nextFreeIndex == (lernenListArray.length- 1)) {
                addSize();
            }
           int position = nextFreeIndex;
           lernenListArray[nextFreeIndex] = o;
           nextFreeIndex++;
           return position;
        }
    
    public LernenObject getObject(int auswahl) {
        LernenObject takenObject = this.lernenListArray[auswahl];
        return takenObject;
        
    }
    
    private void addSize() {
        int newSize = (nextFreeIndex + 10);
        LernenObject [] NewArray = new LernenObject[newSize];
        
        for (int i = 0; i <= nextFreeIndex; i++) {
            NewArray[i] = lernenListArray[i];
            lernenListArray = NewArray;
        }
    }
    
    public void printList() {
        for (int i = 0; i > nextFreeIndex; i ++) {
            System.out.println(getObject(i).titel);
        }
    }
    
}
