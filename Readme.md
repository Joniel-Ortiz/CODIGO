# Tarea #1: Teoría de la Complejidad - Estructura de Datos

**Universidad Politécnica Salesiana**  
**Asignatura:** Estructura de Datos y Algoritmos  
**Unidad:** 4 (Teoría de la Complejidad)  
**Lenguaje:** Java

## Descripción del Proyecto

Este proyecto es una aplicación de consola en Java diseñada para demostrar empíricamente los conceptos de **Complejidad Algorítmica (Big O notation)**. El software permite visualizar la diferencia de rendimiento entre algoritmos eficientes e ineficientes mediante dos actividades principales:

1.  **Actividad 1:** Operaciones sobre una matriz masiva ($1,000,000$ de datos), incluyendo búsquedas (Secuencial, Binaria, Interpolación) y ordenamientos (Bubble, Shell, Merge, Radix, etc.).
2.  **Actividad 2:** Resolución del problema **"Two Sum"** (Suma de Dos), comparando una solución de fuerza bruta $O(n^2)$ contra una solución optimizada usando Hash Tables $O(n)$.

---

## Instrucciones de Ejecución

### Prerrequisitos
*   **Java Development Kit (JDK):** Versión 8 o superior.
*   **IDE sugerido:** NetBeans, IntelliJ IDEA, Eclipse o VS Code.

### Pasos para ejecutar
1.  Abra el archivo `TareaComplejidad.java` en su IDE.
2.  Compile y ejecute el archivo.
3.  Utilice el menú interactivo en la consola seleccionando el número de la opción deseada y presionando `Enter`.

---

## Detalles de la Implementación y Análisis de Código

A continuación, se explican los fragmentos de código más relevantes y su impacto en la complejidad temporal y espacial.

### 1. Actividad 1: Búsquedas y Ordenamientos

#### A. Generación de Datos
Se genera un arreglo de $10^6$ (un millón) de enteros aleatorios.
*   **Por qué un arreglo y no una matriz 2D:** En memoria, una matriz $1000 \times 1000$ ocupa lo mismo que un arreglo de $1,000,000$. Para algoritmos de ordenamiento, trabajar con una estructura lineal plana es mucho más eficiente y evita la sobrecarga de convertir índices 2D a 1D constantemente.

#### B. Algoritmos de Búsqueda

*   **Búsqueda Secuencial ($O(n)$):**
    ```java
    public static int busquedaSecuencial(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) { // Recorre uno por uno
            if (arr[i] == x) return i;
        }
        return -1;
    }
    ```
    *   *Análisis:* En el peor caso, debe recorrer el millón de datos. Es lento pero funciona en datos desordenados.

*   **Búsqueda Interpolación ($O(\log \log n)$):**
    ```java
    // Fórmula matemática para "adivinar" la posición
    int pos = lo + (((hi - lo) / (arr[hi] - arr[lo])) * (x - arr[lo]));
    ```
    *   *Análisis:* A diferencia de la binaria (que divide a la mitad), esta calcula la posición probable basándose en el valor, similar a buscar en un diccionario telefónico. Es extremadamente rápida en datos uniformes.

#### C. Algoritmos de Ordenamiento

El código divide las pruebas en dos grupos para evitar que el programa se congele:

1.  **Grupo Lento ($O(n^2)$):** *Bubble Sort, Insertion Sort*.
    *   Se ejecutan solo con **10,000 datos**.
    *   **Código Bubble Sort:**
        ```java
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++) // Bucles anidados
                if (arr[j] > arr[j + 1]) swap(arr, j, j+1);
        ```
    *   *Explicación:* Los dos bucles `for` anidados causan que el tiempo de ejecución aumente cuadráticamente.

2.  **Grupo Rápido ($O(n \log n)$ o lineal):** *Merge Sort, Shell Sort, Radix Sort*.
    *   Se ejecutan con **1,000,000 de datos**.
    *   **Radix Sort:** No usa comparaciones, sino que agrupa los números por sus dígitos (unidades, decenas, etc.). Esto permite una complejidad casi lineal $O(nk)$.

---

### 2. Actividad 2: Problema de Eficiencia "Two Sum"

El objetivo es encontrar si dos números dentro de un arreglo suman un valor `Objetivo`.

#### Solución 1: Genérica (Fuerza Bruta)
*   **Complejidad:** $O(n^2)$ (Cuadrática).
*   **Código:**
    ```java
    public static boolean twoSumFuerzaBruta(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) { // Segundo bucle anidado
                if (arr[i] + arr[j] == target) return true;
            }
        }
        return false;
    }
    ```
*   **Explicación:** Para cada número, recorre todo el resto del arreglo buscando su pareja. Si hay 80,000 datos, realiza aprox. $80,000 \times 80,000$ comparaciones ($6.4$ mil millones de operaciones en el peor caso). Esto tarda varios segundos.

#### Solución 2: Optimizada (Hash Set)
*   **Complejidad:** $O(n)$ (Lineal).
*   **Código:**
    ```java
    public static boolean twoSumOptimizado(int[] arr, int target) {
        Set<Integer> complementos = new HashSet<>(); // Estructura de acceso rápido
        for (int num : arr) {
            if (complementos.contains(num)) return true; // Búsqueda O(1)
            complementos.add(target - num);
        }
        return false;
    }
    ```
*   **Explicación:**
    1.  Utilizamos un `HashSet`, una estructura de datos que permite insertar y buscar elementos en tiempo constante $O(1)$ promedio.
    2.  Recorremos el arreglo **una sola vez**.
    3.  Calculamos qué número nos falta para llegar al objetivo (`target - num`).
    4.  Preguntamos al Set: "¿Ya tienes el número que me falta?".
    5.  Esta solución reduce el tiempo de segundos a **microsegundos**.

---

## Resultados Esperados

Al ejecutar el programa, observará resultados similares a estos (dependiendo de su PC):

*   **Búsquedas:** Interpolación será casi instantánea (nanosegundos) comparada con la Secuencial.
*   **Ordenamiento:** Bubble Sort tardará cientos de milisegundos para solo 10k datos, mientras que Merge Sort ordenará 1 millón de datos en tiempo similar.
*   **Actividad 2:**
    *   Solución Genérica: ~3.5 segundos.
    *   Solución Optimizada: ~0.008 segundos.
    *   **Conclusión:** La optimización algorítmica es crucial para el procesamiento de grandes volúmenes de datos.

---

## Autor

Desarrollado para la asignatura de Algoritmos y Estructura de Datos.
**Universidad Politécnica Salesiana**