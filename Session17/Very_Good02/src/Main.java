import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final OrderManager manager = new OrderManager();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ ĐƠN HÀNG ===");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Cập nhật thông tin khách hàng");
            System.out.println("3. Tạo đơn hàng mới");
            System.out.println("4. Hiển thị tất cả đơn hàng");
            System.out.println("5. Tìm kiếm đơn hàng theo ID Khách hàng");
            System.out.println("0. Thoát");

            choice = getIntInput("Chọn chức năng (0-5): ");

            switch (choice) {
                case 1:
                    String pName = getStringInput("Nhập tên sản phẩm: ");
                    double pPrice = getDoubleInput("Nhập giá sản phẩm: ");
                    manager.addProduct(new Product(pName, pPrice));
                    break;
                case 2:
                    int cId = getIntInput("Nhập ID khách hàng cần cập nhật: ");
                    String cName = getStringInput("Nhập tên khách hàng mới: ");
                    String cEmail = getStringInput("Nhập email mới: ");
                    manager.updateCustomer(cId, new Customer(cName, cEmail));
                    break;
                case 3:
                    int orderCustomerId = getIntInput("Nhập ID khách hàng: ");
                    int productId = getIntInput("Nhập ID sản phẩm muốn mua: ");

                    double price = manager.getProductPrice(productId);
                    if (price == -1) {
                        System.out.println("Lỗi: Không tìm thấy sản phẩm với ID = " + productId);
                        break;
                    }

                    int quantity = getIntInput("Nhập số lượng: ");
                    if (quantity <= 0) {
                        System.out.println("Lỗi: Số lượng phải lớn hơn 0.");
                        break;
                    }

                    double totalAmount = price * quantity;
                    manager.createOrder(new Order(orderCustomerId, totalAmount));
                    break;
                case 4:
                    manager.listAllOrders();
                    break;
                case 5:
                    int searchCustomerId = getIntInput("Nhập ID khách hàng cần xem đơn: ");
                    manager.getOrdersByCustomer(searchCustomerId);
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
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
            System.out.println("Lỗi: Không được để trống. Vui lòng nhập lại.");
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Yêu cầu nhập số nguyên. Vui lòng thử lại.");
            }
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
                System.out.println("Lỗi: Yêu cầu nhập số thực hợp lệ. Vui lòng thử lại.");
            }
        }
    }
}