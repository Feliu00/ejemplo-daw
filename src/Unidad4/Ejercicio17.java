package Unidad4;

import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        System.out.println("Introduce el primer número positivo:");
        a = sc.nextInt();
        while (a <= 0) {
            System.out.println("Debe ser positivo. Inténtalo otra vez:");
            a = sc.nextInt();
        }
        System.out.println("Introduce el segundo número positivo:");
        b = sc.nextInt();
        while (b <= 0) {
            System.out.println("Debe ser positivo. Inténtalo otra vez:");
            b = sc.nextInt();
        }
        if (sonAmigos(a, b)) {
            System.out.println("Los números son amigos");
        } else {
            System.out.println("Los números no son amigos");
        }
    }
    public static boolean sonAmigos(int a, int b) {
        int sumaA = 0;
        int sumaB = 0;
        for (int i = 1; i < a; i++) {
            if (a % i == 0) {
                sumaA += i;
            }
        }
        for (int i = 1; i < b; i++) {
            if (b % i == 0) {
                sumaB += i;
            }
        }
        return sumaA == b && sumaB == a;
    }
}

