import java.util.Scanner;

public class Kha1 {

    public static void main(String[] args) {

        // Kha 1
        final double PI = 3.1416;

        Scanner scanner = new Scanner(System.in);

        System.out.print("bán kính: ");

        byte a = scanner.nextByte();

        double area = PI * a * a;

        System.out.printf("Diện tích: %.2f", area);
    }
}