import java.util.Scanner;


public class AdvancedCalculator {
    
    public static double sumar (double a, double b){
            return a + b;
   }
    public static double restar (double a, double b){
            return a - b;
   }
    public static double dividir (double a, double b){
        if (b == 0) {
            System.out.println("No se puede dividir por 0");
            return 0;
        }
        return a / b;
   }
    public static double multiplicar (double a, double b){
            return a * b;
   }
    public static double potencia (double base, double exponente){
            return Math.pow(base, exponente);
   }
    public static double raizCuadrada (double numero) {
            if (numero <0) {
                System.out.println("No se puede sacar raíz de un número negativo");
                return 0;
    }
            return Math.sqrt(numero);
   }
    public static double modulo(double a, double b) {
            if (b == 0) {
                System.out.println("No se puede dividir por 0");
                return 0;
    }
            return a % b;
    }
   


  public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do{
                System.out.println("=== ADVANCED CALCULATOR ===");

                System.out.print("Ingresa el primer número: ");
                double num1 = scanner.nextDouble();

                System.out.print("Ingresa el segundo número: ");
                double num2 = scanner.nextDouble();

                System.out.println("Elige una operación:");
                System.out.println("1. Sumar");
                System.out.println("2. Restar");
                System.out.println("3. Dividir");
                System.out.println("4. Multiplicar");
                System.out.println("5. Potencia");
                System.out.println("6. Raíz cuadrada");
                System.out.println("7. Módulo");
                System.out.println("0. Salir");

                opcion = scanner.nextInt();

        double resultado = 0;

        switch (opcion) {
                 case 1:
                        resultado = sumar(num1, num2);
                break;
                 case 2:
                        resultado = restar(num1, num2);
                break;
                case 3:
                        resultado = dividir(num1, num2);
                break;
                 case 4:
                        resultado = multiplicar(num1, num2);
                break;
                case 5:
                        resultado = potencia(num1, num2);
                break;
                 case 6:
                        resultado = raizCuadrada(num1);
                break;
                case 7:
                        resultado = modulo(num1, num2);
                break;
                default:
                System.out.println("Opción no válida");
                return;
      }

            if (opcion != 0) {
                System.out.println("Resultado: " + resultado);
            }

        } while (opcion != 0);

        scanner.close(); 
    }
}