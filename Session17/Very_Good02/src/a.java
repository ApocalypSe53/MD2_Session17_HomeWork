import java.sql.*;

public class OrderManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/shop_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Anhvu2005";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addProduct(Product product) {
        String query = "INSERT INTO products (name, price) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, product.getName());
            pstmt.setDouble(2, product.getPrice());
            pstmt.executeUpdate();
            System.out.println("-> Thêm sản phẩm thành công!");
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Lỗi: Sản phẩm mang tên '" + product.getName() + "' đã tồn tại!");
            } else {
                System.err.println("Lỗi khi thêm sản phẩm: " + e.getMessage());
            }
        }
    }

    public void updateCustomer(int customerId, Customer customer) {
        String query = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setInt(3, customerId);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("-> Cập nhật thông tin khách hàng thành công!");
            } else {
                System.out.println("Lỗi: Không tìm thấy khách hàng với ID = " + customerId);
            }
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Lỗi: Email '" + customer.getEmail() + "' đã được sử dụng bởi khách hàng khác!");
            } else {
                System.err.println("Lỗi khi cập nhật khách hàng: " + e.getMessage());
            }
        }
    }

    public double getProductPrice(int productId) {
        String query = "SELECT price FROM products WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, productId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("price");
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy giá sản phẩm: " + e.getMessage());
        }
        return -1;
    }

    public void createOrder(Order order) {
        String query = "INSERT INTO orders (customer_id, total_amount) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, order.getCustomerId());
            pstmt.setDouble(2, order.getTotalAmount());
            pstmt.executeUpdate();
            System.out.println("-> Tạo đơn hàng thành công!");
        } catch (SQLException e) {
            if (e.getSQLState().equals("23503")) {
                System.out.println("Lỗi: Khách hàng với ID " + order.getCustomerId() + " không tồn tại!");
            } else {
                System.err.println("Lỗi khi tạo đơn hàng: " + e.getMessage());
            }
        }
    }

    public void listAllOrders() {
        String query = "SELECT o.id, c.name AS customer_name, o.order_date, o.total_amount " +
                "FROM orders o JOIN customers c ON o.customer_id = c.id ORDER BY o.id";
        printOrders(query, -1);
    }

    public void getOrdersByCustomer(int customerId) {
        String query = "SELECT o.id, c.name AS customer_name, o.order_date, o.total_amount " +
                "FROM orders o JOIN customers c ON o.customer_id = c.id WHERE o.customer_id = ? ORDER BY o.id";
        printOrders(query, customerId);
    }

    private void printOrders(String query, int paramId) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            if (paramId != -1) {
                pstmt.setInt(1, paramId);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.printf("%-5s | %-25s | %-15s | %-15s%n", "ID", "Khách hàng", "Ngày đặt", "Tổng tiền");
                System.out.println("---------------------------------------------------------------------");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.printf("%-5d | %-25s | %-15s | %-15.2f%n",
                            rs.getInt("id"),
                            rs.getString("customer_name"),
                            rs.getDate("order_date"),
                            rs.getDouble("total_amount"));
                }
                if (!found) {
                    System.out.println("Không tìm thấy đơn hàng nào.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi truy vấn: " + e.getMessage());
        }
    }
}