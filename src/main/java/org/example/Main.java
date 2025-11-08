package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        CalcularArea figura = null;

        System.out.println("=== CALCULADORA DE ÁREAS ===");
        System.out.println("1. Círculo");
        System.out.println("2. Rectángulo");
        System.out.println("3. Triángulo");
        System.out.print("Elige una opción: ");
        int opcion = entrada.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Ingresa el radio del círculo: ");
                double radio = entrada.nextDouble();
                figura = new Circulo(radio);
                break;

            case 2:
                System.out.print("Ingresa la base del rectángulo: ");
                double baseR = entrada.nextDouble();
                System.out.print("Ingresa la altura del rectángulo: ");
                double alturaR = entrada.nextDouble();
                figura = new Rectangulo(baseR, alturaR);
                break;

            case 3:
                System.out.print("Ingresa la base del triángulo: ");
                double baseT = entrada.nextDouble();
                System.out.print("Ingresa la altura del triángulo: ");
                double alturaT = entrada.nextDouble();
                figura = new Triangulo(baseT, alturaT);
                break;

            default:
                System.out.println("Opción no válida");
                return;
        }

        System.out.println("\nEl área es: " + figura.calcularArea());
    }
}
