import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Vectores vectores = new Vectores();
        float prom;
        int n,m;
        //Leer el tamaño de los vectores
        System.out.println("Cuantos elementos tiene el vector 1: ");
        n= s.nextInt();
        System.out.println("Cuantos elementos tiene el vector 2: ");
        m= s.nextInt();
        int [] v1 = new int[n];
        int [] v2 = new int[m];
        System.out.println("\n\t Elementos vector 1");
        v1 = vectores.leervectores(n);
        System.out.println("\n\t Elementos vector 2");
        v2 = vectores.leervectores(m);
        // Hallar e imprimir los promedios

        prom= vectores.hallarPromedio(v1);
        System.out.println("\n El promedio de los elementos  Vector uno es: " + prom);
        prom= vectores.hallarPromedio(v2);
        System.out.println("\n El promedio de los elementos  Vector dos es: " + prom);

    }
}