package Lernen;

//LernenObject but DB compatible
public class LernenObjectDB {
    
    protected String titel;
    protected LernenFrage FragenList[];
    protected LernenAntwort AntwortenList[];
    protected int nextFreeIndex;
    
        LernenObjectDB(String titel) {
            this.titel = titel;
            this.FragenList = new LernenFrage[10];
            this.AntwortenList = new LernenAntwort[10];
            this.nextFreeIndex = 0;
    }
        
        LernenObjectDB(String titel, int nextFreeIndex) {
            this.titel = titel;
            this.FragenList = new LernenFrage[nextFreeIndex + 2];
            this.AntwortenList = new LernenAntwort[nextFreeIndex + 2];
            this.nextFreeIndex = nextFreeIndex;
        }
}