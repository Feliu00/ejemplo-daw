package Semipresencial;

import java.util.Scanner;

public class Actividad_2_3 {
    public static void main(String[] args) {

        int num1,num2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer número entero");
        num1 = sc.nextInt();
        System.out.println("Introduce el segundo número entero");
        num2 = sc.nextInt();
        if(num1 != num2 || num1 == 0 || num2 == 0){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
}
