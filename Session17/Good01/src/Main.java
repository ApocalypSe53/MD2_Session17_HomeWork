import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final MovieManagement manager = new MovieManagement();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== CHƯƠNG TRÌNH QUẢN LÝ PHIM ===");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("0. Thoát");

            choice = getIntInput("Chọn chức năng (0-4): ");

            switch (choice) {
                case 1:
                    String title = getStringInput("Nhập tiêu đề phim: ");
                    String director = getStringInput("Nhập tên đạo diễn: ");
                    int year = getIntInput("Nhập năm phát hành: ");
                    manager.addMovie(title, director, year);
                    break;
                case 2:
                    manager.listMovies();
                    break;
                case 3:
                    int updateId = getIntInput("Nhập ID phim cần sửa: ");
                    String newTitle = getStringInput("Nhập tiêu đề mới: ");
                    String newDirector = getStringInput("Nhập tên đạo diễn mới: ");
                    int newYear = getIntInput("Nhập năm phát hành mới: ");
                    manager.updateMovie(updateId, newTitle, newDirector, newYear);
                    break;
                case 4:
                    int deleteId = getIntInput("Nhập ID phim cần xóa: ");
                    manager.deleteMovie(deleteId);
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại.");
            }
        } while (choice != 0);

        scanner.close();
    }

    // --- CÁC HÀM TIỆN ÍCH ĐỂ XỬ LÝ NGOẠI LỆ (TRY/CATCH) ---

    private static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Lỗi: Giá trị không được để trống. Vui lòng nhập lại!");
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Yêu cầu nhập một số nguyên hợp lệ (Ví dụ: 1, 2024). Vui lòng thử lại!");
            }
        }
    }
}