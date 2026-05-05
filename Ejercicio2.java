public class Ejercicio2 {
     public static void main(String[] args) {
        
        int[] numeros = {12, 5, 8, 20, 3, 15, 7, 10};
        
        int suma = 0;
        int mayor = numeros[0];
        int menor = numeros[0];
        
        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
            
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        
        double promedio = (double) suma / numeros.length;
        
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
    }
}
