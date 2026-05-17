import java.util.Random;

public class Documento implements Comparable<Documento> {

    private String nombre;
    private String documento;

    public Documento(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }

    @Override
    public int compareTo(Documento otro) {

        return this.nombre.compareToIgnoreCase(otro.nombre);
    }


    public static Documento[] generarDatos(int cantidad) {

        String[] nombres = {
            "Carlos", "Ana", "Luis", "Maria", "Jorge",
            "Camila", "Andres", "Valentina", "Pedro", "Sofia"
        };

        Random r = new Random();

        Documento[] datos = new Documento[cantidad];

        for (int i = 0; i < cantidad; i++) {

            String nombre = nombres[r.nextInt(nombres.length)] + " " + i;

            String doc = String.valueOf(
                100000 + r.nextInt(900000)
            );

            datos[i] = new Documento(nombre, doc);
        }

        return datos;
    }


    public static Documento[] copiar(Documento[] original) {

        Documento[] copia = new Documento[original.length];

        for (int i = 0; i < original.length; i++) {

            copia[i] = original[i];
        }

        return copia;
    }


    public static void burbuja(Documento[] datos) {

        for (int i = 0; i < datos.length - 1; i++) {

            for (int j = 0; j < datos.length - 1 - i; j++) {

                if (datos[j].compareTo(datos[j + 1]) > 0) {

                    Documento aux = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = aux;
                }
            }
        }
    }


    public static void insercion(Documento[] datos) {

        for (int i = 1; i < datos.length; i++) {

            Documento actual = datos[i];

            int j = i - 1;

            while (j >= 0 && datos[j].compareTo(actual) > 0) {

                datos[j + 1] = datos[j];

                j--;
            }

            datos[j + 1] = actual;
        }
    }


    public static void seleccion(Documento[] datos) {

        for (int i = 0; i < datos.length - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < datos.length; j++) {

                if (datos[j].compareTo(datos[menor]) < 0) {

                    menor = j;
                }
            }

            Documento aux = datos[i];
            datos[i] = datos[menor];
            datos[menor] = aux;
        }
    }


    public static void mezcla(Documento[] datos, int inicio, int fin) {

        if (inicio < fin) {

            int medio = (inicio + fin) / 2;

            mezcla(datos, inicio, medio);

            mezcla(datos, medio + 1, fin);

            merge(datos, inicio, medio, fin);
        }
    }

    private static void merge(
        Documento[] datos,
        int inicio,
        int medio,
        int fin
    ) {

        int n1 = medio - inicio + 1;
        int n2 = fin - medio;

        Documento[] izq = new Documento[n1];
        Documento[] der = new Documento[n2];

        for (int i = 0; i < n1; i++) {
            izq[i] = datos[inicio + i];
        }

        for (int j = 0; j < n2; j++) {
            der[j] = datos[medio + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = inicio;

        while (i < n1 && j < n2) {

            if (izq[i].compareTo(der[j]) <= 0) {

                datos[k] = izq[i];
                i++;

            } else {

                datos[k] = der[j];
                j++;
            }

            k++;
        }

        while (i < n1) {

            datos[k] = izq[i];
            i++;
            k++;
        }

        while (j < n2) {

            datos[k] = der[j];
            j++;
            k++;
        }
    }


    public static void quickSort(
        Documento[] datos,
        int inicio,
        int fin
    ) {

        if (inicio < fin) {

            int pivote = particion(datos, inicio, fin);

            quickSort(datos, inicio, pivote - 1);

            quickSort(datos, pivote + 1, fin);
        }
    }

    private static int particion(
        Documento[] datos,
        int inicio,
        int fin
    ) {

        Documento pivote = datos[fin];

        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            if (datos[j].compareTo(pivote) < 0) {

                i++;

                Documento aux = datos[i];
                datos[i] = datos[j];
                datos[j] = aux;
            }
        }

        Documento aux = datos[i + 1];
        datos[i + 1] = datos[fin];
        datos[fin] = aux;

        return i + 1;
    }
}