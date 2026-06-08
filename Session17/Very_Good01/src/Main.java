import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BookManager manager = new BookManager();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== QUẢN LÝ SÁCH THƯ VIỆN ===");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị tất cả sách");
            System.out.println("3. Tìm kiếm theo tác giả");
            System.out.println("4. Cập nhật thông tin sách");
            System.out.println("5. Xóa sách");
            System.out.println("0. Thoát");

            choice = getIntInput("Chọn chức năng (0-5): ");

            switch (choice) {
                case 1:
                    System.out.println("--- Thêm sách mới ---");
                    String title = getStringInput("Nhập tiêu đề sách: ");
                    String author = getStringInput("Nhập tên tác giả: ");
                    int year = getYearInput("Nhập năm xuất bản: ");
                    double price = getDoubleInput("Nhập giá sách: ");
                    manager.addBook(new Book(title, author, year, price));
                    break;
                case 2:
                    System.out.println("\n--- Danh sách toàn bộ sách ---");
                    manager.listAllBooks();
                    break;
                case 3:
                    String searchAuthor = getStringInput("Nhập tên tác giả cần tìm: ");
                    System.out.println("\n--- Kết quả tìm kiếm ---");
                    manager.findBooksByAuthor(searchAuthor);
                    break;
                case 4:
                    int updateId = getIntInput("Nhập ID sách cần cập nhật: ");
                    String newTitle = getStringInput("Nhập tiêu đề mới: ");
                    String newAuthor = getStringInput("Nhập tên tác giả mới: ");
                    int newYear = getYearInput("Nhập năm xuất bản mới: ");
                    double newPrice = getDoubleInput("Nhập giá mới: ");
                    manager.updateBook(updateId, new Book(newTitle, newAuthor, newYear, newPrice));
                    break;
                case 5:
                    int deleteId = getIntInput("Nhập ID sách cần xóa: ");
                    manager.deleteBook(deleteId);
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


    private static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Lỗi: Dữ liệu không được để trống. Vui lòng nhập lại.");
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Yêu cầu nhập một số nguyên. Vui lòng thử lại.");
            }
        }
    }

    private static int getYearInput(String prompt) {
        while (true) {
            int year = getIntInput(prompt);
            if (year > 0 && year <= 2100) {
                return year;
            }
            System.out.println("Lỗi: Năm xuất bản không hợp lệ. Vui lòng thử lại.");
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value >= 0) return value;
                System.out.println("Lỗi: Giá trị không được là số âm.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Yêu cầu nhập một số thực (Ví dụ: 150000 hoặc 150.5). Vui lòng thử lại.");
            }
        }
    }
}