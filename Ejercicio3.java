public class Ejercicio3 {
     public static void main(String[] args) {
        
        String[] colores = {"tojo", "azul", "verde", "amarillo", "negro", "blanco"};
        
        
        System.out.println("arreglo original:");
        for (int i = 0; i < colores.length; i++) {
            System.out.print(colores[i] + " ");
        }
        
       
        String[] invertido = new String[colores.length];
        
        int j = 0;
        for (int i = colores.length - 1; i >= 0; i--) {
            invertido[j] = colores[i];
            j++;
        }
        
        
        System.out.println("arreglo invertido:");
        for (int i = 0; i < invertido.length; i++) {
            System.out.print(invertido[i] + " ");
        }
    }
}
