package Kha01;

import java.util.Scanner;
import java.util.InputMismatchException;

public class KiemTraSoNguyenTo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập một số nguyên từ bàn phím: ");
            int number = scanner.nextInt();

            if (number <= 0) {
                System.out.println("Lỗi: Số nhập vào không hợp lệ để kiểm tra số nguyên tố (phải là số nguyên dương).");
            } else {

                if (isPrime(number)) {
                    System.out.println(number + " là số nguyên tố.");
                } else {
                    System.out.println(number + " không phải là số nguyên tố.");
                }
            }

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Bạn đã nhập không phải là số nguyên. Vui lòng nhập lại!");
        } finally {
            scanner.close();
        }
    }

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
