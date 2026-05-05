public class Ejercicio5 {
    public static void main(String[] args) {

        int[] numeros = {7, 3, 9, 1, 5, 2, 8};

        int n = numeros.length;

        for (int i = 0; i < n - 1; i++) {

            
            for (int j = 0; j < n - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                   
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }

            
            System.out.print("pasada " + (i + 1) + ": ");
            for (int k = 0; k < n; k++) {
                System.out.print(numeros[k] + " ");
            }
            System.out.println();
        }
    }
}
