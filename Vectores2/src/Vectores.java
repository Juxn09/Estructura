import java.util.Random;

public class Vectores {
    public int [] leervectores(int x){
        Random random=new Random();
        int[] datos= new int[x];
        for (int i = 0; i < x ; i++) {
            datos[i]=random.nextInt(100);
            System.out.println("el numero en la pocision: " + i + " es: " + datos[i] + " ");
        }
        return datos;
    }// fin del metodo leer vector

    // Hallar el promedio de un vector

    public float hallarPromedio(int [] datos){
        float prom,acumElementos=0;
        for (int i = 0; i < datos.length ; i++) {
            acumElementos+=datos[i];

        }
        prom=acumElementos/datos.length;
        return prom;
    }

    // Crear un tercer vector con los elementos pares que estan en las posiciones impares del primer vector

    public int [] tercerVector(int []datos,int x ){
        int pos=-1;
        for (int i = 0; i < x; i++) {
            if (datos[i]%2==0 && i%2 != 0){
                pos++;
            }
        }

    }

}
