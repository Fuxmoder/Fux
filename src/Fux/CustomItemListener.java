package Fux;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class CustomItemListener implements ItemListener{
    
    public int selecteditem;
    public String selectedEntry;

    @Override
    public void itemStateChanged(ItemEvent e) {
        System.out.println("list item selected");
        Integer a = (Integer) e.getItem();
        MotivationalQs b = Main.MotQList.ArrList[a];
        System.out.println(b.getEntry());
        selecteditem = a;
        selectedEntry = b.getEntry();
        
    }
}
