abstract class Figura {
    abstract double area();
    abstract double perimetro();
}

class Circulo extends Figura {
    double radio;

    Circulo(double r) {
        radio = r;
    }

    double area() {
        return 3.14 * radio * radio;
    }

    double perimetro() {
        return 2 * 3.14 * radio;
    }
}

class Rectangulo extends Figura {
    double base, altura;

    Rectangulo(double b, double a) {
        base = b;
        altura = a;
    }

    double area() {
        return base * altura;
    }

    double perimetro() {
        return 2 * (base + altura);
    }
}

class Triangulo extends Figura {
    double a, b, c;

    Triangulo(double x, double y, double z) {
        a = x;
        b = y;
        c = z;
    }

    double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    double perimetro() {
        return a + b + c;
    }
}

public class Main12 {
    public static void main(String[] args) {

        Figura[] figuras = new Figura[3];

        figuras[0] = new Circulo(2);
        figuras[1] = new Rectangulo(3, 4);
        figuras[2] = new Triangulo(3, 4, 5);

        double total = 0;

        for (int i = 0; i < figuras.length; i++) {
            System.out.println("area: " + figuras[i].area());
            System.out.println("perimetro: " + figuras[i].perimetro());
            total += figuras[i].area();
        }

        System.out.println("area total: " + total);
    }
}