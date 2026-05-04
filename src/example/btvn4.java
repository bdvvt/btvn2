package example;

import java.util.Scanner;

public class btvn4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float width, height, area, perimeter;

        System.out.print("Nhập chiều dài (width): ");
        width = sc.nextFloat();
        System.out.print("Nhập chiều cao (height): ");
        height = sc.nextFloat();

        area = width * height;
        perimeter = 2 * (width + height);

        System.out.printf("Diện tích : %.2f%n", area);
        System.out.printf("Chu vi : %.2f%n", perimeter);

        sc.close();
    }
}
