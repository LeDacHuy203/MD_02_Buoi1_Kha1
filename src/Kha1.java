import java.util.Scanner;

public class Kha1 {
    static void main() {
        // Kha 1
        final double PI = 3.1416F;
        Scanner scanner = new Scanner(System.in);
        System.out.print("bán kính: ");
        byte a = scanner.nextByte();
        double area = PI * a * a;

        System.out.printf("Diện tích: %.2f", area);
    }
}
