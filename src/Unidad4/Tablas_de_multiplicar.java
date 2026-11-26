package Unidad4;

import java.util.Scanner;

public class Tablas_de_multiplicar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Introduce un número positivo:");
        num = sc.nextInt();
        while (num <= 0) {
            System.out.println("El número debe ser positivo. Inténtalo otra vez:");
            num = sc.nextInt();
        }
        mostrarTabla(num);
    }
    public static void mostrarTabla(int n) {
        for (int i = 1; i <= 10; i += 2) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
}
