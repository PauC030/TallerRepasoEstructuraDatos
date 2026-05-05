public class Ejercicio11 {
    
    static int N = 4;

    public static void main(String[] args) {

        int[][] matriz = {
            {0, 0, 1, 0},
            {1, 0, 1, 0},
            {0, 0, 0, 0},
            {1, 1, 1, 0}
        };

        int[][] solucion = new int[N][N];

        if (encontrarCamino(matriz, 0, 0, solucion)) {
            System.out.println("camino encontrado:");
            imprimir(solucion);
        } else {
            System.out.println("no existe camino");
        }
    }

    
    public static boolean encontrarCamino(int[][] m, int i, int j, int[][] sol) {

        
        if (i == N - 1 && j == N - 1 && m[i][j] == 0) {
            sol[i][j] = 1;
            return true;
        }

        
        if (esValido(m, i, j)) {

            sol[i][j] = 1;

    
            if (encontrarCamino(m, i, j + 1, sol)) {
                return true;
            }

            
            if (encontrarCamino(m, i + 1, j, sol)) {
                return true;
            }

          
            sol[i][j] = 0;
            return false;
        }

        return false;
    }


    public static boolean esValido(int[][] m, int i, int j) {
        return (i >= 0 && i < N && j >= 0 && j < N && m[i][j] == 0);
    }

    
    public static void imprimir(int[][] m) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}
    

