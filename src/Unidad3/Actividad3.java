package Unidad3;

import java.util.Scanner;

public class Actividad3 {
    public static void main(String[] args) {
        int num, cifra;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número positivo: ");
        num = sc.nextInt();
        while (num > 0) {
            cifra = num % 10;
            System.out.println(cifra);
            num = num / 10;
        }
    }
}
