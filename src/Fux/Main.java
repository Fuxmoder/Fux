package Fux;

import java.awt.*;


public class Main {

    protected static String Filepath = ".\\src\\data\\MotQdata.meow";
    protected static MotivationalQList MotQList;
    protected static Frame baseFrame;

    public static void main (String [] woof) throws MotQException {
        
        MotQList = MotQPersistence.loadMotQ(Filepath);
        System.out.println(MotQList.nextFreeIndex);
        MotQList.PrintList();

        baseFrame = new BaseFrame();  
    }

protected static void endProgramm() throws MotQException {
    MotQList.PrintList();
    try {
        MotQPersistence.saveMotQ(MotQList);
        System.out.println("Gespeichert!");
    } catch (MotQException e) {
        System.out.println("Speicherfehler!");
        e.printStackTrace();
    } finally {
        System.exit(0);
    }
}

}