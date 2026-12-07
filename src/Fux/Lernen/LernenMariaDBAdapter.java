package Lernen;
import java.sql.*;
import java.util.LinkedList;

public class LernenMariaDBAdapter {
    
    //Database connection parameter
    protected Connection conn;
    public LernenMariaDBAdapter() throws SQLException {
        
        if (LernenPersistenceSettings.getCreds()[0] == null) {
            //to-do call function to make a file to save creds
           //to-do prompt for creds and add to file
        } else {
            
            String[] creds = LernenPersistenceSettings.getCreds();
        try {
            
            conn = DriverManager.getConnection(creds[0], creds[1], creds[2]);
        } catch (SQLException se) {
            se.printStackTrace();
        }
        conn.setAutoCommit(true);
        }
    }
    
    public void putQuestionsAndAnswersIntoDB(LernenObjectDB s) throws SQLException {
        for ( int i = 0; i > s.nextFreeIndex; i++) {
        StringBuilder sql = new StringBuilder("INSERT INTO '?' (Frage, FrageWert, Antwort, AntwortWert, nextFreeIndex) VALUES (?, ?, ?, ?, ?)");
        try (PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            pstmt.setString(1, s.titel);
            pstmt.setString(2, s.FragenList[i].frage);
            pstmt.setLong(3, s.FragenList[i].wert);
            pstmt.setString(4, s.AntwortenList[i].antwort);
            pstmt.setLong(5, s.AntwortenList[i].wert);
            pstmt.setLong(6, s.nextFreeIndex);
            pstmt.executeUpdate();
        }
        }
    }
    
    public LernenObjectDB getQuestionsAndAnswersIntoDB(String title) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM ");
        sql.append(title);
        ResultSet rs;
        try (PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            rs = pstmt.executeQuery();
        }
        try {
        LernenObjectDB lodb = new LernenObjectDB(title, rs.getInt("nextFreeIndex"));
        for (int i = 0; i < rs.getInt("nextFreeIndex"); i++) {
        lodb.FragenList[i].frage = rs.getString("Frage");
        lodb.FragenList[i].wert = rs.getInt("FrageWert");
        lodb.AntwortenList[i].antwort = rs.getString("Antwort");
        lodb.AntwortenList[i].wert = rs.getInt("AntwortWert");
        rs.next();
        }
        lodb.nextFreeIndex = rs.getInt("nextFreeIndex");
        return lodb;
        } catch ( SQLException e ) {
            e.printStackTrace();
            System.out.println("SQLException, most likely this table is empty, fill it first, before you try to use it!");
            return null;
        }
    }
    
    public LinkedList<String> getLernenTitles() throws SQLException {
        LinkedList<String> value = new LinkedList<String>();
        try {
            DatabaseMetaData dbmd = conn.getMetaData();
            String[] types = {"TABLE"};
            ResultSet rs = dbmd.getTables("lernkarten", null, null, types);
            while (rs.next()) {
                value.add(rs.getString("TABLE_NAME"));
            }
        } catch (SQLException e) {
                e.printStackTrace();
            }
        return value;
    }
    
    public void newTable(String name) throws SQLException {
        StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXIST '?' (");
        sql.append("`Frage` VARCHAR(500) NULL DEFAULT NULL," + 
                "    `FrageWert` BIGINT NULL," + 
                "    `Antwort` VARCHAR(500) NULL DEFAULT NULL," + 
                "    `AntwortWert` BIGINT NULL DEFAULT NULL," + 
                "`nextFreeIndex` BIGINT NULL DEFAULT NULL" +
                ")" + 
                "COLLATE='utf8mb4_uca1400_ai_ci'" + 
                ";)");
        try (PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            pstmt.setString(1, name);
            pstmt.executeQuery();
        };
    }
}
