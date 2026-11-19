package Unidad4;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Ingrese un número");
        num = sc.nextInt();

        muestraPares(num);
    }
    public static void muestraPares(int n) {
        for (int i = 1; i <= n; i++){
            System.out.println(i * 2);
        }
    }
}
