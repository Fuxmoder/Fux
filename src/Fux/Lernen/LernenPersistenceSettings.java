package Lernen;

abstract class LernenPersistenceSettings {

protected static String[] getCreds() {
    String[] c = new String[3];
    c[0] = "jdbc:mariadb://localhost:3506/lernkarten";
    c[1] = "root";
    c[2] = "w";
    // to-do try open persistent safe file
    return c;
    }
}