package Unidad3;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int aprobados = 0, suspensos = 0, condicionados = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Nota del alumno número " + i);
            int nota = sc.nextInt();
            if (nota == 4) {
                condicionados++;
            }else if (nota >=5) {
                aprobados++;
            }else{
                suspensos++;
            }
        }
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Suspensos: " + suspensos);
        System.out.println("Condicionados: " + condicionados);
    }
}
