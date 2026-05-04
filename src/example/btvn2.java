package example;

import java.util.Scanner;

public class btvn2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số thứ nhất : ");
        int firstNumber = sc.nextInt();
        System.out.print("Nhập số thứ hai : ");
        int secondNumber = sc.nextInt();

        int tong = firstNumber + secondNumber;
        int hieu = firstNumber - secondNumber;
        int tich = firstNumber * secondNumber;
        double thuong = (double) firstNumber / secondNumber;
        int phanDu = firstNumber % secondNumber;


        System.out.println("firstNumber = " + firstNumber);
        System.out.println("secondNumber = " + secondNumber);
        System.out.println("Tổng = " + tong);
        System.out.println("Hiệu = " + hieu);
        System.out.println("Tích = " + tich);
        System.out.printf("Thương = %.2f\n", thuong);
        System.out.println("Phần dư = " + phanDu);

        sc.close();
    }
}
