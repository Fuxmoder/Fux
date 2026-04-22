package Fux;

// Arraylist of the LernenObjects to display in LernenWindow to choose the theme from

public class LernenList {
    
    public LernenObject lernenListArray[];
    private int nextFreeIndex;
    
    public LernenList() {
        lernenListArray = new LernenObject[10];
        nextFreeIndex = 0;
    }
    
    public void AddToList(LernenObject o) {
            if (nextFreeIndex == (lernenListArray.length- 1)) {
                addSize();
            }
            
           lernenListArray[nextFreeIndex] = o;
           nextFreeIndex++;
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
    
    
}
