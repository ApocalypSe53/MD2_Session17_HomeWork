import com.sun.jdi.connect.spi.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectionDb {
    // Khai báo thông tin về các biến chứa DRIVER, URL, USER, PASS
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/";
    public static final String USER = "root";
    public static final String PASSWORD = "root";

    // 1 phương thức mở kết nối
    public static Connection getConnection() {
        Connection conn = null;

        try {
            Class.forName(DRIVER);

            conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e){
            throw new RuntimeException(e);
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return conn;
    }

    // 1 phương thức đóng kết nối
}
