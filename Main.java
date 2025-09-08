class Rectangle {
    private int x; // chiều dài
    private int y; // chiều rộng

    // Constructor
    public Rectangle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Tính chu vi
    public int getPerimeter() {
        return 2 * (x + y);
    }

    // Tính diện tích
    public int getArea() {
        return x * y;
    }
}

public class Main {
    public static void main(String[] args) {
        // Kiểm tra có nhập đủ 2 tham số không
        if (args.length != 2) {
            System.out.println("Vui lòng nhập 2 tham số: chiều dài và chiều rộng.");
            return;
        }

        try {
            int x = Integer.parseInt(args[0]);
            int y = Integer.parseInt(args[1]);

            // Kiểm tra x, y là số nguyên dương
            if (x <= 0 || y <= 0) {
                System.out.println("Chiều dài và chiều rộng phải là số nguyên dương.");
                return;
            }

            // Tạo đối tượng hình chữ nhật
            Rectangle rect = new Rectangle(x, y);

            // In kết quả
            System.out.println("Chu vi hình chữ nhật: " + rect.getPerimeter());
            System.out.println("Diện tích hình chữ nhật: " + rect.getArea());

        } catch (NumberFormatException e) {
            System.out.println("Tham số nhập vào phải là số nguyên.");
        }
    }
}
