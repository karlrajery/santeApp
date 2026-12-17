package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class UtilDb {
    public static Connection getConn() throws Exception{
        Class.forName("org.mariadb.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mariadb://localhost:3306/medical","root","");
    }
}
