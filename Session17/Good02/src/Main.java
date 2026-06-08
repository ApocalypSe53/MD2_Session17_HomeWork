import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManagement manager = new TaskManagement();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ TO-DO LIST ===");
            System.out.println("1. Thêm công việc");
            System.out.println("2. Liệt kê công việc");
            System.out.println("3. Cập nhật trạng thái");
            System.out.println("4. Xóa công việc");
            System.out.println("5. Tìm kiếm công việc");
            System.out.println("6. Thống kê công việc");
            System.out.println("0. Thoát");

            choice = getIntInput("Chọn chức năng (0-6): ");

            switch (choice) {
                case 1:
                    String taskName = getStringInput("Nhập tên công việc: ");
                    String status = getStatusInput();
                    manager.addTask(taskName, status);
                    break;
                case 2:
                    System.out.println("\n=== DANH SÁCH CÔNG VIỆC ===");
                    manager.listTasks();
                    break;
                case 3:
                    int updateId = getIntInput("Nhập ID công việc cần cập nhật: ");
                    String newStatus = getStatusInput();
                    manager.updateTaskStatus(updateId, newStatus);
                    break;
                case 4:
                    int deleteId = getIntInput("Nhập ID công việc cần xóa: ");
                    manager.deleteTask(deleteId);
                    break;
                case 5:
                    String keyword = getStringInput("Nhập từ khóa tìm kiếm: ");
                    manager.searchTaskByName(keyword);
                    break;
                case 6:
                    manager.taskStatistics();
                    break;
                case 0:
                    System.out.println("Đã thoát ứng dụng.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        } while (choice != 0);

        scanner.close();
    }

    // --- CÁC HÀM XỬ LÝ NHẬP LIỆU (TRY/CATCH VÀ RÀNG BUỘC) ---

    private static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Lỗi: Dữ liệu không được để trống. Vui lòng nhập lại!");
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Yêu cầu nhập một số nguyên. Vui lòng thử lại!");
            }
        }
    }

    private static String getStatusInput() {
        while (true) {
            System.out.print("Nhập trạng thái (1: Chưa hoàn thành, 2: Đã hoàn thành): ");
            String input = scanner.nextLine().trim();
            if (input.equals("1")) {
                return "Chưa hoàn thành";
            } else if (input.equals("2")) {
                return "Đã hoàn thành";
            } else {
                System.out.println("Lỗi: Chỉ được nhập 1 hoặc 2. Vui lòng nhập lại!");
            }
        }
    }
}