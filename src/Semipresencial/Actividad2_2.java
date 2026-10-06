package Semipresencial;

import java.util.Scanner;

public class Actividad2_2 {
    public static void main(String[] args) {

        int num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un número entero: ");
        num = sc.nextInt();
         if (num < 0){
             System.out.println("True");
         }else{
             System.out.println("False");
         }
    }
}
