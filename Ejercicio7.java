import java.util.LinkedList;
import java.util.Queue;

public class Ejercicio7 {
      public static void main(String[] args) {

        Queue<String> fila = new LinkedList<>();
        
        fila.offer("cliente 1");
        fila.offer("cliente 2");
        fila.offer("cliente 3");
        fila.offer("cliente 4");
        fila.offer("cliente 5");
        fila.offer("cliente 6");

        int turno = 1;

        while (!fila.isEmpty()) {

            System.out.println("turno " + turno);
           
            String atendido = fila.poll();
            System.out.println("atendiendo a: " + atendido);

           
            if (turno % 2 == 0) {
                String nuevo = "cliente nuevo " + turno;
                fila.offer(nuevo);
                System.out.println("llega: " + nuevo);
            }

            System.out.println("fila actual: " + fila);
            turno++;
        }

        System.out.println("no hay más clientes en la fila");
    }
}
