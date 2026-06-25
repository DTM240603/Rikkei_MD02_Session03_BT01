import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên khách hàng: ");
        String name = sc.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        String productName = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        float price = sc.nextFloat();
        System.out.print("Nhập số lượng mua: ");
        int quantity = sc.nextInt();
        System.out.print("Khách có thẻ thành viên? (true/false): ");
        boolean card = sc.nextBoolean();

        float priceAmount = quantity * price;
        float discount = 0;
        if (card) {
            discount = priceAmount * 10 / 100;
        }
        float vat = priceAmount * 8 / 100;
        float total = priceAmount - discount + vat;

        System.out.println("=== HÓA ĐƠN ===");
        System.out.println("khách hàng: " + name);
        System.out.println("Sản phẩm: " + productName);
        System.out.println("Số lượng: " + quantity);
        System.out.printf("Đơn giá: %,.0f VNĐ\n", price);
        System.out.printf("Thành tiền: %,.0f VNĐ\n", priceAmount);
        System.out.printf("Giảm giá thành viên (10%%): %,.0f VNĐ\n", discount);
        System.out.printf("Tiền VAT (8%%): %,.0f VNĐ\n", vat);
        System.out.printf("Tổng thanh toán: %,.0f VNĐ", total);
    }
}