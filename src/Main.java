import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Número aleatorio
        int numero = (int)(Math.random() * 10) + 1;

        int intento;
        int intentos = 3;

        System.out.println("Adivina el número (entre 1 y 10)");
        System.out.println("Tienes 3 intentos");

        for (int i = 1; i <= intentos; i++) {

            System.out.print("Intento " + i + ": ");
            intento = sc.nextInt();

            if (intento == numero) {
                System.out.println("¡epaa! Adivinaste el número");
                break;
            } else if (intento < numero) {
                System.out.println("El número es mayor");
            } else {
                System.out.println("El número es menor");
            }

            // Si ya es el último intento
            if (i == intentos) {
                System.out.println("Perdiste. El número era: " + numero);
            }
        }
    }
}

























