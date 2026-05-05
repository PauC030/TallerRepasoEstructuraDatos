public class Ejercicio10 {
    public static void main(String[] args) {

    
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] B = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        int[][] resultado = new int[3][3];

    
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                resultado[i][j] = 0;
                for (int k = 0; k < 3; k++) {
                    resultado[i][j] += A[i][k] * B[k][j];
                }
            }
        }

    
        System.out.println("matriz A:");
        imprimirMatriz(A);

        System.out.println("matriz B:");
        imprimirMatriz(B);

        System.out.println("resultado (A x B):");
        imprimirMatriz(resultado);
    }

    
    public static void imprimirMatriz(int[][] m) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

