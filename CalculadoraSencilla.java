
package calculadorasencilla;

import java.util.Scanner;

public class CalculadoraSencilla {

    public static void main(String[] args) {
        
        Scanner leer = new Scanner(System.in);

        int num1;
        int num2;
        int resultado;
        int operacion;

        // Pedir los números primero
        System.out.println("Escribe el primer número:");
        num1 = leer.nextInt();

        System.out.println("Escribe el segundo número:");
        num2 = leer.nextInt();

        // Menú de operaciones
        System.out.println("Elige la operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        operacion = leer.nextInt();

        // Switch para decidir qué hacer
        switch (operacion) {
            case 1: // Suma
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 2: // Resta
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 3: // Multiplicación
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 4: // División
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("Error: no se puede dividir por cero.");
                }
                break;
            default: // Si no elige una opción válida
                System.out.println("Opción no válida.");
                break;
        }

        leer.close();
    }
}

             
        
        
 