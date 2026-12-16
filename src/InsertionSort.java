import java.util.Arrays;

public class InsertionSort {

    // TODO 2: Implementar Insertion Sort sobre una copia de "original".
    // Toma clave = datos[i] y mientras j >= 0 compara si datos[j] > clave para desplazar a la derecha.
    // Cuenta comparaciones y desplazamientos y retorna MetricasOrdenamiento.
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        int comparaciones = 0;
        int desplazamientos = 0;

        for (int i = 1; i < copia.length; i++) {
            int clave = copia[i];
            int j = i - 1;

            while (j >= 0) {
                comparaciones++;
                if (copia[j] > clave) {
                    copia[j + 1] = copia[j];
                    desplazamientos++;
                    j--;
                } else {
                    break;
                }
            }

            copia[j + 1] = clave;
        }

        return new MetricasOrdenamiento(copia, comparaciones, desplazamientos);
    }
}
