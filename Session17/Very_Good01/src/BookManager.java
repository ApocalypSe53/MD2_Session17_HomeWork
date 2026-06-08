import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookManager {
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Anhvu2005"; // Thay bằng mật khẩu của bạn

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private boolean isDuplicate(String title, String author) {
        String query = "SELECT id FROM books WHERE title = ? AND author = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void addBook(Book book) {
        if (isDuplicate(book.getTitle(), book.getAuthor())) {
            System.out.println("Lỗi: Sách '" + book.getTitle() + "' của tác giả '" + book.getAuthor() + "' đã tồn tại!");
            return;
        }

        String query = "INSERT INTO books (title, author, published_year, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());
            pstmt.executeUpdate();
            System.out.println("-> Thêm sách thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm sách: " + e.getMessage());
        }
    }

    public void updateBook(int id, Book book) {
        String query = "UPDATE books SET title = ?, author = ?, published_year = ?, price = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());
            pstmt.setInt(5, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("-> Cập nhật sách thành công!");
            } else {
                System.out.println("Lỗi: Không tìm thấy sách với ID = " + id);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật sách: " + e.getMessage());
        }
    }

    public void deleteBook(int id) {
        String query = "DELETE FROM books WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("-> Xóa sách thành công!");
            } else {
                System.out.println("Lỗi: Không tìm thấy sách với ID = " + id);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa sách: " + e.getMessage());
        }
    }

    public void findBooksByAuthor(String author) {
        String query = "SELECT * FROM books WHERE author LIKE ?";
        boolean found = false;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, "%" + author + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                printHeader();
                while (rs.next()) {
                    found = true;
                    Book b = new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getInt("published_year"), rs.getDouble("price"));
                    System.out.println(b);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm sách: " + e.getMessage());
        }

        if (!found) {
            System.out.println("Không tìm thấy cuốn sách nào của tác giả: " + author);
        }
    }

    public void listAllBooks() {
        String query = "SELECT * FROM books ORDER BY id";
        boolean found = false;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {

            printHeader();
            while (rs.next()) {
                found = true;
                Book b = new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getInt("published_year"), rs.getDouble("price"));
                System.out.println(b);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi hiển thị sách: " + e.getMessage());
        }

        if (!found) {
            System.out.println("Thư viện hiện đang trống.");
        }
    }

    private void printHeader() {
        System.out.printf("%-5s | %-30s | %-20s | %-5s | %-10s%n", "ID", "Tiêu đề", "Tác giả", "Năm", "Giá");
        System.out.println("---------------------------------------------------------------------------------");
    }
}