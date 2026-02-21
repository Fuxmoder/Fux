package Fux;

import java.io.*;

public class MotQPersistence implements Serializable {
    
    
    public static MotivationalQList loadMotQ(String Filepath) throws MotQException {
        ObjectInputStream ois = null;
        MotivationalQList list;
        File MotQFile = new File(Filepath);
        
        if (MotQFile.exists()) {
        System.out.println("MotQ Datei gefunden, lade.");
        
        try {
            ois = new ObjectInputStream(new FileInputStream(Filepath));
            return (MotivationalQList) ois.readObject();
        } catch (IOException e) {
            throw new MotQException(e);
        } catch (ClassNotFoundException e) {
            throw new MotQException(e);
        } finally {
            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        } else {
        System.out.println(
        "MotQ Datei nicht gefunden, erstelle.");
        list = new MotivationalQList();
        return list;
        }
    }
    
    public static void saveMotQ(MotivationalQList list) throws MotQException {
        
        ObjectOutputStream oos = null;
        
        try {
            oos = new ObjectOutputStream(new FileOutputStream(Main.Filepath));
            oos.writeObject(list);
            System.out.println("Liste Gespeichert");
        } catch (IOException e) {
            throw new MotQException(e);
        } finally {
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        
    }
}

























