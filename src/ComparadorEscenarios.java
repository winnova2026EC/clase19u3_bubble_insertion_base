public class ComparadorEscenarios {

    // TODO 3: Ejecutar bubble.ordenar(datos) e insertion.ordenar(datos) e imprimir en dos lineas
    // nombre, resultado, comparaciones y movimientos de cada algoritmo.
    public void comparar(String nombreEscenario, int[] datos, BubbleSortOptimizado bubble, InsertionSort insertion) {
        MetricasOrdenamiento metricasBubble = bubble.ordenar(datos);
        MetricasOrdenamiento metricasInsertion = insertion.ordenar(datos);

        System.out.println("Escenario " + nombreEscenario + " | Bubble Opt. | " + metricasBubble.resumenDatos()
                + " | comp=" + metricasBubble.getComparaciones()
                + ", intercambios=" + metricasBubble.getMovimientos());
        System.out.println("Escenario " + nombreEscenario + " | Insertion   | " + metricasInsertion.resumenDatos()
                + " | comp=" + metricasInsertion.getComparaciones()
                + ", desplazamientos=" + metricasInsertion.getMovimientos());
    }
}
