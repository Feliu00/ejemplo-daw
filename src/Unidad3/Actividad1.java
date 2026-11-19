package Unidad3;

import java.util.Scanner;

public class Actividad1 {
    public static void main(String[] args) {
        int edad;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese las edades (-1 para finalizar): ");
        edad = sc.nextInt();
        if (edad == -1) {
            System.out.println("No se ha introducido ninguna edad");
        } else {
            int max = edad, min = edad;
            while (edad != -1) {

                if (edad > max) {
                    max = edad;
                }
                if (edad < min) {
                    min = edad;
                }
                System.out.println("Ingrese la edad (-1 para finalizar): ");
                edad = sc.nextInt();
            }
            System.out.println("Edad máxima: " + max);
            System.out.println("Edad mínima: " + min);
        }

    }
}
