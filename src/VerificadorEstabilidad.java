import java.util.Arrays;

public class VerificadorEstabilidad {

    // TODO 4: Ordenar copia de "original" por nota ascendente usando Insertion Sort ESTABLE.
    // Usa condicion estricta (datos[j].getNota() > clave.getNota()) para conservar orden en empates.
    public RegistroNota[] ordenarPorNotaEstable(RegistroNota[] original) {
        RegistroNota[] datos = Arrays.copyOf(original, original.length);

        for (int i = 1; i < datos.length; i++) {
            RegistroNota clave = datos[i];
            int j = i - 1;

            while (j >= 0 && datos[j].getNota() > clave.getNota()) {
                datos[j + 1] = datos[j];
                j--;
            }

            datos[j + 1] = clave;
        }

        return datos;
    }
}
