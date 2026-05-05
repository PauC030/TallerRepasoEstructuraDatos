
import java.util.LinkedList;
import java.util.Queue;

class Posicion {
    int fila, col;

    Posicion(int f, int c) {
        fila = f;
        col = c;
    }
}

public class Main15 {

    static final int N = 10;

    public static void main(String[] args) throws InterruptedException {

        Queue<Posicion> serpiente = new LinkedList<>();

        
        serpiente.add(new Posicion(5, 5));

        
        Posicion manzana = new Posicion(5, 8);

        
        String[] movimientos = {"D", "D", "D", "S", "S", "A", "A", "W"};

        for (int paso = 0; paso < movimientos.length; paso++) {

            Posicion cabeza = ((LinkedList<Posicion>) serpiente).getLast();
            int nuevaFila = cabeza.fila;
            int nuevaCol = cabeza.col;

            
            if (movimientos[paso].equals("W")) nuevaFila--;
            if (movimientos[paso].equals("S")) nuevaFila++;
            if (movimientos[paso].equals("A")) nuevaCol--;
            if (movimientos[paso].equals("D")) nuevaCol++;

            
            Posicion nuevaCabeza = new Posicion(nuevaFila, nuevaCol);
            serpiente.add(nuevaCabeza);

            
            if (nuevaFila == manzana.fila && nuevaCol == manzana.col) {
                System.out.println("comio manzana");
                
            } else {
                serpiente.poll(); 
            }

            
            imprimirTablero(serpiente, manzana);

            Thread.sleep(500); 
        }
    }


    public static void imprimirTablero(Queue<Posicion> serpiente, Posicion manzana) {

        char[][] tablero = new char[N][N];

        
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                tablero[i][j] = '.';
            }
        }

        
        for (Posicion p : serpiente) {
            tablero[p.fila][p.col] = 'S';
        }

        
        tablero[manzana.fila][manzana.col] = 'A';


        System.out.println();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
}
    

