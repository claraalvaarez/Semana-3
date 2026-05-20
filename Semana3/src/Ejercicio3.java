import java.util.Random;

public class Ejercicio3 {

    public void ordenarBurbuja(int[] arr) {
        for(int j = 0; j < arr.length - 1; j++) {
            for (int i = 0; i < arr.length - j - 1; i++) {
                if (arr[i] > arr[i + 1]) {

                    int valor = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = valor;
                }
            }
        }
    }


    public int[] generarArrayAleatorio(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(n * 10);
        }
        return arr;
    }


    public void ordenarSeleccion(int[] arr) {
        for(int j = 0; j < arr.length ; j++) {
            int mayor = j;
            for (int i = j; i < arr.length ; i++) {
                if (arr[i] > arr[mayor]) {
                    mayor = i;

                }
            }

            int valor = arr[j];
            arr[j] = arr[mayor];
            arr[mayor] = valor;
        };
    }





    public void analizar(int[] tamanos) {
        System.out.printf("%-10s | %-15s | %-15s | %-25s%n", "N", "Burbuja (ms)", "Seleccion (ms)", "Comparaciones Teoricas");
        System.out.println("-------------------------------------------------------------------------");

        for (int n : tamanos) {
            int[] original = generarArrayAleatorio(n);

            // Clonamos para ordenar exactamente los mismos elementos en cada algoritmo
            int[] copiaBurbuja = original.clone();
            int[] copiaSeleccion = original.clone();

            // Medir Burbuja
            long inicioBurbuja = System.currentTimeMillis();
            ordenarBurbuja(copiaBurbuja);
            long tiempoBurbuja = System.currentTimeMillis() - inicioBurbuja;
            // Medir Selección
            long inicioSeleccion = System.currentTimeMillis();
            ordenarSeleccion(copiaSeleccion);
            long tiempoSeleccion = System.currentTimeMillis() - inicioSeleccion;
            System.out.printf("%-10d | %-15d | %-15d | %-25d%n", n, tiempoBurbuja, tiempoSeleccion, null);
        }
    }
}
