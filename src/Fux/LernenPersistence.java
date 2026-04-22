package Fux;
import java.io.*;

public class LernenPersistence implements Serializable{
    
    public static LernenList loadLernen(String Filepath) throws LernenException {
        ObjectInputStream ois = null;
        LernenList list;
        File LernenFile = new File(Filepath);
        
        if (LernenFile.exists()) {
        System.out.println("Lernen Datei gefunden, lade.");
        
        try {
            ois = new ObjectInputStream(new FileInputStream(Filepath));
            return (LernenList) ois.readObject();
        } catch (IOException e) {
            throw new LernenException(e);
        } catch (ClassNotFoundException e) {
            throw new LernenException(e);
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
        "Lernen Datei nicht gefunden, erstelle.");
        list = new LernenList();
        return list;
        }
    }
    
    public static void saveLernen(LernenList list) throws LernenException {
        
        ObjectOutputStream oos = null;
        
        try {
            oos = new ObjectOutputStream(new FileOutputStream(Main.FilepathLernen));
            oos.writeObject(list);
            System.out.println("Lernen Liste Gespeichert");
        } catch (IOException e) {
            throw new LernenException(e);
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
