//Ejercicio 6
public class MiPila { 

private int[] datos;
    private int tope;

    // Constructor
    public MiPila(int capacidad) {
        datos = new int[capacidad];
        tope = -1;
    }

    
    public void push(int valor) {
        if (tope == datos.length - 1) {
            System.out.println("la pila esta llena");
        } else {
            tope++;
            datos[tope] = valor;
        }
    }

  
    public int pop() {
        if (isEmpty()) {
            System.out.println("la pila esta vacia");
            return -1;
        } else {
            int valor = datos[tope];
            tope--;
            return valor;
        }
    }

    
    public int peek() {
        if (isEmpty()) {
            System.out.println("la pila esta vacia");
            return -1;
        } else {
            return datos[tope];
        }
    }

   
    public boolean isEmpty() {
        return tope == -1;
    }

   
    public int size() {
        return tope + 1;
    }

    
    public static void main(String[] args) {

        MiPila pila = new MiPila(5);

        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);
        pila.push(50);

        System.out.println("peek: " + pila.peek()); 

        System.out.println("pop: " + pila.pop()); 
        System.out.println("pop: " + pila.pop()); 

        System.out.println("tamaño: " + pila.size()); 

        System.out.println("esta vacia?: " + pila.isEmpty());
    }
}
