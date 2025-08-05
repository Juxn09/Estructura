import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int suma = 0;
        System.out.println("Ingrese el tamaño del vector:");
        int tamaño = s.nextInt();

        int[] vector = new int[tamaño];

        for (int i = 0; i < tamaño; i++) {
            System.out.print("Ingrese un numero: ");
            int num = s.nextInt();
            vector[i] = num;
            suma += num;
        }

        for (int i = 0; i < tamaño; i++) {
            System.out.println("El numero en la posicion " + i + " es " + vector[i]);
        }
        float prom = (float) suma/tamaño;

        System.out.println("La suma de los numeros es: " + suma);
        System.out.println("el promedio de los numeros ingresados es: " + prom);
    }
}