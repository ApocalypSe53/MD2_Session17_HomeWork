import java.sql.*;

public class MovieManagement {
    // Thay đổi thông tin kết nối cho phù hợp với CSDL của bạn
    private static final String URL = "jdbc:postgresql://localhost:5432/your_database_name";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Anhvu2005";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addMovie(String title, String director, int year) {
        String query = "{call add_movie(?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query)) {

            stmt.setString(1, title);
            stmt.setString(2, director);
            stmt.setInt(3, year);
            stmt.execute();
            System.out.println("-> Thêm phim thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm phim: " + e.getMessage());
        }
    }

    public void listMovies() {
        // Gọi function list_movies() trong PostgreSQL
        String query = "{call list_movies()}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("=== DANH SÁCH PHIM ===");
            System.out.printf("%-5s | %-30s | %-20s | %-5s%n", "ID", "Tiêu đề", "Đạo diễn", "Năm");
            System.out.println("----------------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-5d | %-30s | %-20s | %-5d%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("director"),
                        rs.getInt("release_year"));
            }
            if (!hasData) {
                System.out.println("Chưa có bộ phim nào trong cơ sở dữ liệu.");
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách phim: " + e.getMessage());
        }
    }

    public void updateMovie(int id, String title, String director, int year) {
        String query = "{call update_movie(?, ?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query)) {

            stmt.setInt(1, id);
            stmt.setString(2, title);
            stmt.setString(3, director);
            stmt.setInt(4, year);
            stmt.execute();
            System.out.println("-> Cập nhật phim thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật phim: " + e.getMessage());
        }
    }

    public void deleteMovie(int id) {
        String query = "{call delete_movie(?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query)) {

            stmt.setInt(1, id);
            stmt.execute();
            System.out.println("-> Xóa phim thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa phim: " + e.getMessage());
        }
    }
}