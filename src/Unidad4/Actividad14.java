package Unidad4;

import java.util.Scanner;

public class Actividad14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dias, horas, minutos;
        System.out.println("Escribe la cantidad de dias:");
        dias = sc.nextInt();
        System.out.println("Escribe la cantidad de horas:");
        horas = sc.nextInt();
        System.out.println("Escribe la cantidad de minutos:");
        minutos = sc.nextInt();

        int resultado = calcularSegundos(dias, horas, minutos);

        System.out.println("El total en segundos es: " + resultado);
    }
    public static int calcularSegundos(int dias, int horas, int minutos) {

        int total = (dias * 86400) +  (horas * 3600) + (minutos * 60);

        return total;


    }
}
