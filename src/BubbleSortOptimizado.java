import java.util.Arrays;

public class BubbleSortOptimizado {

    // TODO 1: Implementar Bubble Sort optimizado sobre una copia de "original".
    // Usa bandera boolean huboIntercambio para detener el ciclo externo si no hubo
    // intercambios.
    // Cuenta comparaciones e intercambios y retorna MetricasOrdenamiento.
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < copia.length - 1; i++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < copia.length - 1 - i; j++) {
                comparaciones++;
                if (copia[j] > copia[j + 1]) {
                    int temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                    intercambios++;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) {
                break;
            }
        }

        return new MetricasOrdenamiento(copia, comparaciones, intercambios);
    }
}
