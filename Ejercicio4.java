public class Ejercicio4 {
     public static int busquedaBinaria(int[] arr, int objetivo) {
        int inicio = 0;
        int fin = arr.length - 1;
        
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arr[medio] == objetivo) {
                return medio;
            } else if (arr[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] numeros = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20}; 
        int objetivo = 10;

        int resultado = busquedaBinaria(numeros, objetivo);

        if (resultado != -1) {
            System.out.println("el numero esta en el indice: " + resultado);
        } else {
            System.out.println("no se encontro el numero");
        }
    }
}

