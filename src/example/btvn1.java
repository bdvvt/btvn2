package example;

import java.util.Scanner;

public class btvn1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập bán kính
        System.out.print("Nhập bán kính hình tròn: ");
        double bankinh = sc.nextDouble();

        double dientich = Math.PI * bankinh * bankinh;

        System.out.printf("Diện tích hình tròn là: %.2f", dientich);

        sc.close();
    }
}
