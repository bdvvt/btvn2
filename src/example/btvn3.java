package example;

import java.util.Scanner;

public class btvn3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Nhập tử số a: ");
        int a = sc.nextInt();
        System.out.print("Nhập mẫu số b: ");
        int b = sc.nextInt();
        System.out.print("Nhập tử số c: ");
        int c = sc.nextInt();
        System.out.print("Nhập mẫu số d: ");
        int d = sc.nextInt();

        int tu = a * d + b * c;
        int mau = b * d;

        System.out.println("Tổng = " + tu + "/" + mau);

        sc.close();
    }
}
