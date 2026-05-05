public class Ejercicio9 {
    public static void main(String[] args) {

    
        int[][] matriz = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int sumaTotal = 0;
        int sumaDiagonal = 0;

        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                sumaTotal += matriz[i][j];

                if (i == j) {
                    sumaDiagonal += matriz[i][j];
                }
            }
        }


        int mayorSuma = 0;
        int filaMayor = 0;

        for (int i = 0; i < 4; i++) {
            int sumaFila = 0;

            for (int j = 0; j < 4; j++) {
                sumaFila += matriz[i][j];
            }

            if (i == 0 || sumaFila > mayorSuma) {
                mayorSuma = sumaFila;
                filaMayor = i;
            }
        }

        
        int[][] transpuesta = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                transpuesta[j][i] = matriz[i][j];
            }
        }

        
        System.out.println("matriz original:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        
        System.out.println("suma total: " + sumaTotal);
        System.out.println("suma diagonal principal: " + sumaDiagonal);
        System.out.println("fila con mayor suma: " + filaMayor + " (suma: " + mayorSuma + ")");

        
        System.out.println("matriz transpuesta:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(transpuesta[i][j] + "\t");
            }
            System.out.println();
        }
    }
}