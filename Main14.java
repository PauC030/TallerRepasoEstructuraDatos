
import java.util.Stack;

class EditorTexto {

    String texto = "";

    Stack<String> historial = new Stack<>();
    Stack<String> rehacer = new Stack<>();

    
    void escribir(String nuevoTexto) {
        historial.push(texto); 
        texto = texto + " " + nuevoTexto;
        rehacer.clear(); 
    }


    void borrarUltimaPalabra() {
        historial.push(texto);

        String[] palabras = texto.trim().split(" ");
        if (palabras.length > 0) {
            texto = "";
            for (int i = 0; i < palabras.length - 1; i++) {
                texto += palabras[i] + " ";
            }
            texto = texto.trim();
        }

        rehacer.clear();
    }

    // Deshacer
    void deshacer() {
        if (!historial.isEmpty()) {
            rehacer.push(texto);
            texto = historial.pop();
        }
    }

    // Rehacer
    void rehacer() {
        if (!rehacer.isEmpty()) {
            historial.push(texto);
            texto = rehacer.pop();
        }
    }

    void mostrar() {
        System.out.println("texto actual: " + texto);
    }
}


public class Main14 {
    public static void main(String[] args) {

        EditorTexto editor = new EditorTexto();

        editor.escribir("BUENOS");
        editor.escribir("DIAS");
        editor.mostrar();

        editor.borrarUltimaPalabra();
        editor.mostrar();

        editor.deshacer();
        editor.mostrar();

        editor.rehacer();
        editor.mostrar();
    }
}
    

