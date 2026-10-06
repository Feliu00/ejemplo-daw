package Semipresencial;

import java.util.Scanner;

public class Actividad_2_5 {
    public static void main(String[] args) {

        int aforo,entradas;
        double porcentaje,precio;
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce el aforo máximo");
        aforo=sc.nextInt();
        System.out.println("Introduce el precio por entrada");
        precio= sc.nextDouble();
        System.out.println("Introduce el número de entradas vendidas");
        entradas=sc.nextInt();
        porcentaje = (double) entradas/aforo * 100;
        if (porcentaje <= 20){
            System.out.println("Se cancela el concierto");
        }else if (porcentaje <= 50){
            System.out.println("Tienes una rebaja del 25%, el total es: " + entradas * precio * 0.75);
        }else{
            System.out.println("El total es: " + entradas * precio);
        }

    }
}
