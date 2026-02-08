import java.util.*;

/**
 * Tarea #1 - Unidad 4: Teoría de la Complejidad
 * Universidad Politécnica Salesiana
 * 
 * Actividad 1: Matriz, Búsquedas y Ordenamientos.
 * Actividad 2: Problema "Two Sum" (Fuerza Bruta vs Hash Set).
 */
public class TareaAlgoritmos {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        
        // --- MENÚ PRINCIPAL ---
        do {
            limpiarConsola();
            System.out.println("======================================================");
            System.out.println("        UNIVERSIDAD POLITÉCNICA SALESIANA             ");
            System.out.println("      Tarea #1 - Unidad 4: Teoría de la Complejidad   ");
            System.out.println("======================================================");
            System.out.println("  1.  Ir a Actividad 1: Matriz y Algoritmos (Sort/Search)");
            System.out.println("  2.  Ir a Actividad 2: Problema de Eficiencia (Two Sum)");
            System.out.println("  3.  Salir");
            System.out.println("======================================================");
            System.out.print("  >> Ingrese el número de la opción deseada: ");
            
            try {
                String input = scanner.nextLine();
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    ejecutarActividad1();
                    break;
                case 2:
                    ejecutarActividad2();
                    break;
                case 3:
                    System.out.println("\n  Cerrando aplicación... ¡Hasta luego!");
                    break;
                default:
                    System.out.println("\n  [!] Opción no válida. Intente nuevamente.");
                    pausa();
            }
        } while (opcion != 3);
    }

    // =========================================================================
    //                            ACTIVIDAD 1
    // =========================================================================
    public static void ejecutarActividad1() {
        limpiarConsola();
        System.out.println("======================================================");
        System.out.println("       ACTIVIDAD 1: MATRIZ Y ALGORITMOS");
        System.out.println("======================================================");
        
        System.out.println("\n[1.1] Generación de Datos");
        System.out.println("Generando matriz de 1000x1000 (1,000,000 elementos)...");
        
        int totalElementos = 1000 * 1000;
        int[] datos = new int[totalElementos];
        Random rand = new Random();

        // Llenado con números aleatorios (-1M a 1M)
        for (int i = 0; i < totalElementos; i++) {
            datos[i] = rand.nextInt(2000000) - 1000000;
        }
        System.out.println("-> Matriz generada exitosamente en memoria RAM.");

        // --- BÚSQUEDAS ---
        System.out.println("\n[1.2] Análisis de Búsquedas");
        System.out.print("Ingrese un número entero para buscar en la matriz: ");
        int x = 0;
        try { x = Integer.parseInt(scanner.nextLine()); } catch (Exception e) {}
        
        // Búsqueda Secuencial
        long inicio = System.nanoTime();
        int pos = busquedaSecuencial(datos, x);
        long fin = System.nanoTime();
        System.out.println("  A. Secuencial (O(n)):       " + (fin - inicio) + " ns. " + (pos != -1 ? "(Encontrado)" : "(No hallado)"));

        // Preparar datos ordenados
        System.out.println("  ...Ordenando copia para búsquedas optimizadas...");
        int[] datosOrdenados = Arrays.copyOf(datos, datos.length);
        Arrays.sort(datosOrdenados); 

        // Búsqueda Binaria
        inicio = System.nanoTime();
        pos = Arrays.binarySearch(datosOrdenados, x);
        fin = System.nanoTime();
        System.out.println("  B. Binaria (O(log n)):      " + (fin - inicio) + " ns.");

        // Búsqueda Interpolación
        inicio = System.nanoTime();
        pos = busquedaInterpolacion(datosOrdenados, x);
        fin = System.nanoTime();
        System.out.println("  C. Interpolación (O(log log n)): " + (fin - inicio) + " ns.");

        
        // --- ORDENAMIENTOS ---
        System.out.println("\n[1.3] Análisis de Ordenamiento");
        System.out.println("NOTA: Para algoritmos lentos (O(n^2)), usaremos una muestra de 10,000 datos.");
        System.out.println("      Para algoritmos rápidos (O(n log n)), usaremos el 1,000,000 completo.");
        
        System.out.println("Presione ENTER para ejecutar los ordenamientos...");
        scanner.nextLine();

        int[] muestraPequeña = Arrays.copyOf(datos, 10000); 
        int[] muestraGrande = Arrays.copyOf(datos, totalElementos);

        // Bubble Sort
        int[] copia = Arrays.copyOf(muestraPequeña, muestraPequeña.length);
        inicio = System.currentTimeMillis();
        bubbleSort(copia);
        fin = System.currentTimeMillis();
        System.out.println("  1. Bubble Sort (10k datos):    " + (fin - inicio) + " ms");

        // Insertion Sort
        copia = Arrays.copyOf(muestraPequeña, muestraPequeña.length);
        inicio = System.currentTimeMillis();
        insertionSort(copia);
        fin = System.currentTimeMillis();
        System.out.println("  2. Insertion Sort (10k datos): " + (fin - inicio) + " ms");

        // Shell Sort
        copia = Arrays.copyOf(muestraGrande, muestraGrande.length);
        inicio = System.currentTimeMillis();
        shellSort(copia);
        fin = System.currentTimeMillis();
        System.out.println("  3. Shell Sort (1M datos):      " + (fin - inicio) + " ms");

        // Merge Sort
        copia = Arrays.copyOf(muestraGrande, muestraGrande.length);
        inicio = System.currentTimeMillis();
        mergeSort(copia, copia.length);
        fin = System.currentTimeMillis();
        System.out.println("  4. Merge Sort (1M datos):      " + (fin - inicio) + " ms");
        
        // Radix Sort
        copia = Arrays.copyOf(muestraGrande, muestraGrande.length);
        inicio = System.currentTimeMillis();
        radixSort(copia);
        fin = System.currentTimeMillis();
        System.out.println("  5. Radix Sort (1M datos):      " + (fin - inicio) + " ms");

        System.out.println("\n------------------------------------------------------");
        System.out.println("Fin de Actividad 1.");
        pausa();
    }

    // =========================================================================
    //                            ACTIVIDAD 2
    // =========================================================================
    public static void ejecutarActividad2() {
        limpiarConsola();
        System.out.println("======================================================");
        System.out.println("       ACTIVIDAD 2: DEMOSTRACIÓN DE EFICIENCIA");
        System.out.println("======================================================");
        System.out.println("Problema: 'Two Sum' (Suma de dos números).");
        System.out.println("Descripción: Dado un arreglo grande y un valor objetivo,");
        System.out.println("encontrar si existen dos números que sumados den el objetivo.");
        
        // Configuración del experimento
        int tamano = 80000; // 80,000 datos es suficiente para notar la lentitud de O(n^2)
        int objetivo = 189563; // Un número aleatorio a buscar
        System.out.println("\n[Configuración]");
        System.out.println("- Tamaño del arreglo: " + tamano + " elementos.");
        System.out.println("- Valor Objetivo a sumar: " + objetivo);
        System.out.println("- Generando datos aleatorios...");

        int[] datos = new int[tamano];
        Random rand = new Random();
        for(int i=0; i<tamano; i++) {
            datos[i] = rand.nextInt(200000); // Números entre 0 y 200,000
        }
        
        System.out.println("\n--- INICIANDO COMPARACIÓN ---");

        // 1. SOLUCIÓN GENÉRICA (FUERZA BRUTA)
        System.out.println("\n1. Ejecutando Solución Genérica (Bucles Anidados)...");
        System.out.println("   Complejidad Teórica: O(n^2) - Cuadrática");
        long inicio = System.nanoTime();
        boolean res1 = twoSumFuerzaBruta(datos, objetivo);
        long fin = System.nanoTime();
        double tiempoGen = (fin - inicio) / 1_000_000_000.0; // a segundos
        
        System.out.println("   -> Resultado: " + (res1 ? "Encontrado" : "No encontrado"));
        System.out.println("   -> Tiempo: " + String.format("%.6f", tiempoGen) + " segundos.");

        // 2. SOLUCIÓN OPTIMIZADA (HASH SET)
        System.out.println("\n2. Ejecutando Solución Optimizada (Tabla Hash)...");
        System.out.println("   Complejidad Teórica: O(n) - Lineal");
        inicio = System.nanoTime();
        boolean res2 = twoSumOptimizado(datos, objetivo);
        fin = System.nanoTime();
        double tiempoOpt = (fin - inicio) / 1_000_000_000.0; // a segundos

        System.out.println("   -> Resultado: " + (res2 ? "Encontrado" : "No encontrado"));
        System.out.println("   -> Tiempo: " + String.format("%.9f", tiempoOpt) + " segundos.");

        // CONCLUSIÓN
        System.out.println("\n[Datos del Entorno]");
        System.out.println("- Procesadores lógicos: " + Runtime.getRuntime().availableProcessors());
        System.out.println("- Memoria JVM disponible: " + (Runtime.getRuntime().maxMemory() / (1024*1024)) + " MB");
        
        if (tiempoGen > 0 && tiempoOpt > 0) {
            double vecesMasRapido = tiempoGen / tiempoOpt;
            System.out.println("\n>>> CONCLUSIÓN: La solución optimizada fue aprox. " + (int)vecesMasRapido + " veces más rápida.");
        }

        System.out.println("\n------------------------------------------------------");
        System.out.println("Fin de Actividad 2.");
        pausa();
    }

    // -------------------------------------------------------------------------
    // MÉTODOS DE LÓGICA ACTIVIDAD 2 (TWO SUM)
    // -------------------------------------------------------------------------

    // Solución ineficiente O(n^2): Revisa cada par posible
    public static boolean twoSumFuerzaBruta(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return true; 
                }
            }
        }
        return false;
    }

    // Solución eficiente O(n): Usa memoria extra para buscar en O(1)
    public static boolean twoSumOptimizado(int[] arr, int target) {
        // HashSet permite búsquedas en O(1) promedio
        Set<Integer> complementos = new HashSet<>();
        for (int num : arr) {
            if (complementos.contains(num)) {
                return true; // Encontrado el par (target - num)
            }
            complementos.add(target - num);
        }
        return false;
    }

    // -------------------------------------------------------------------------
    // MÉTODOS DE LÓGICA ACTIVIDAD 1 (ORDENAMIENTO Y BÚSQUEDA)
    // -------------------------------------------------------------------------
    public static int busquedaSecuencial(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }
        return -1;
    }

    public static int busquedaInterpolacion(int[] arr, int x) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi && x >= arr[lo] && x <= arr[hi]) {
            if (lo == hi) return (arr[lo] == x) ? lo : -1;
            int pos = lo + (((hi - lo) / (arr[hi] - arr[lo])) * (x - arr[lo]));
            if (arr[pos] == x) return pos;
            if (arr[pos] < x) lo = pos + 1;
            else hi = pos - 1;
        }
        return -1;
    }
    
    // Algoritmos de ordenamiento (Mismos de la versión anterior)
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = temp;
                }
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j]; j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i += 1) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap)
                    arr[j] = arr[j - gap];
                arr[j] = temp;
            }
        }
    }

    public static void mergeSort(int[] a, int n) {
        if (n < 2) return;
        int mid = n / 2;
        int[] l = new int[mid]; int[] r = new int[n - mid];
        System.arraycopy(a, 0, l, 0, mid);
        System.arraycopy(a, mid, r, 0, n - mid);
        mergeSort(l, mid); mergeSort(r, n - mid);
        merge(a, l, r, mid, n - mid);
    }
    private static void merge(int[] a, int[] l, int[] r, int left, int right) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) { if (l[i] <= r[j]) a[k++] = l[i++]; else a[k++] = r[j++]; }
        while (i < left) a[k++] = l[i++];
        while (j < right) a[k++] = r[j++];
    }

    public static void radixSort(int[] arr) {
        if (arr.length == 0) return;
        int min = Arrays.stream(arr).min().getAsInt();
        if (min < 0) for (int i = 0; i < arr.length; i++) arr[i] -= min; // Shift para manejar negativos
        int max = Arrays.stream(arr).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) countSortForRadix(arr, arr.length, exp);
        if (min < 0) for (int i = 0; i < arr.length; i++) arr[i] += min; // Unshift
    }
    private static void countSortForRadix(int[] arr, int n, int exp) {
        int[] output = new int[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);
        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }

    // Utilidades
    public static void limpiarConsola() {
        try {
            if (System.getProperty("os.name").contains("Windows")) 
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            else 
                System.out.print("\033[H\033[2J"); System.out.flush();
        } catch (Exception e) { System.out.println("\n\n"); }
    }

    public static void pausa() {
        System.out.println("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }
}