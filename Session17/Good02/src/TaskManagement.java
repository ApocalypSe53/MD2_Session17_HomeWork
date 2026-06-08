import java.sql.*;

public class TaskManagement {
    private static final String URL = "jdbc:postgresql://localhost:5432/todo_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Anhvu2005";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addTask(String taskName, String status) {
        String query = "{call add_task(?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query)) {

            stmt.setString(1, taskName);
            stmt.setString(2, status);
            stmt.execute();
            System.out.println("-> Thêm công việc thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm công việc: " + e.getMessage());
        }
    }

    public void listTasks() {
        String query = "{call list_tasks()}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query);
             ResultSet rs = stmt.executeQuery()) {

            printTaskTable(rs);

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách: " + e.getMessage());
        }
    }

    public void updateTaskStatus(int taskId, String status) {
        String query = "{call update_task_status(?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query)) {

            stmt.setInt(1, taskId);
            stmt.setString(2, status);
            stmt.execute();
            System.out.println("-> Cập nhật trạng thái thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật trạng thái: " + e.getMessage());
        }
    }

    public void deleteTask(int taskId) {
        String query = "{call delete_task(?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query)) {

            stmt.setInt(1, taskId);
            stmt.execute();
            System.out.println("-> Xóa công việc thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa công việc: " + e.getMessage());
        }
    }

    public void searchTaskByName(String keyword) {
        String query = "{call search_task_by_name(?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query)) {

            stmt.setString(1, keyword);
            try (ResultSet rs = stmt.executeQuery()) {
                System.out.println("=== KẾT QUẢ TÌM KIẾM ===");
                printTaskTable(rs);
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm công việc: " + e.getMessage());
        }
    }

    public void taskStatistics() {
        String query = "{call task_statistics()}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(query);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("=== THỐNG KÊ CÔNG VIỆC ===");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("- %s: %d công việc%n",
                        rs.getString("status"),
                        rs.getInt("total"));
            }
            if (!hasData) {
                System.out.println("Chưa có dữ liệu để thống kê.");
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy thống kê: " + e.getMessage());
        }
    }

    private void printTaskTable(ResultSet rs) throws SQLException {
        System.out.printf("%-5s | %-40s | %-20s%n", "ID", "Tên công việc", "Trạng thái");
        System.out.println("-----------------------------------------------------------------------");
        boolean hasData = false;
        while (rs.next()) {
            hasData = true;
            System.out.printf("%-5d | %-40s | %-20s%n",
                    rs.getInt("id"),
                    rs.getString("task_name"),
                    rs.getString("status"));
        }
        if (!hasData) {
            System.out.println("Không tìm thấy công việc nào.");
        }
    }
}