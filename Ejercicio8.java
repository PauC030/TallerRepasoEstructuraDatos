import java.util.ArrayDeque;

public class Ejercicio8 {
    public static boolean esPalindromo(String palabra) {
        ArrayDeque<Character> deque = new ArrayDeque<>();

        
        for (int i = 0; i < palabra.length(); i++) {
            deque.addLast(palabra.charAt(i));
        }

        
        while (deque.size() > 1) {
            char primero = deque.removeFirst();
            char ultimo = deque.removeLast();

            if (primero != ultimo) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String palabra = "reconocer";

        if (esPalindromo(palabra)) {
            System.out.println("Es palindromo");
        } else {
            System.out.println("No es palindromo");
        }
    }
}
