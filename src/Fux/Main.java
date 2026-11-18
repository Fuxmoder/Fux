package Fux;

import java.awt.Frame;


public class Main {

    protected static String Filepath = ".\\src\\data\\MotQdata.meow";
    protected static MotivationalQList MotQList;
    protected static String FilepathLernen = ".\\src\\data\\LernenData.woof";
    protected static LernenList lernenList;
    protected static Frame baseFrame;

    public static void main (String [] woof) throws MotQException, LernenException {
        
        MotQList = MotQPersistence.loadMotQ(Filepath);
        System.out.println(MotQList.nextFreeIndex);
        MotQList.PrintList();
        
        lernenList = LernenPersistence.loadLernen(FilepathLernen);
        System.out.println(lernenList.nextFreeIndex);
        lernenList.printList();

        baseFrame = new BaseFrame();  
    }

protected static void endProgramm() throws MotQException, LernenException {
    MotQList.PrintList();
    lernenList.printList();
    try {
        MotQPersistence.saveMotQ(MotQList);
        System.out.println("MotQ Gespeichert!");
        LernenPersistence.saveLernen(lernenList);
        System.out.println("Lernen Gespeichert!");
    } catch (MotQException e) {
        System.out.println("MotQ Speicherfehler!");
        e.printStackTrace();
    } catch (LernenException e) {
        System.out.println("Lernen Speicherfehler!");
        e.printStackTrace();
    } finally {
        System.exit(0);
    }
}

}