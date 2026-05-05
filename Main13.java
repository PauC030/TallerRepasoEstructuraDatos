
interface Pagable {
    double calcularSalario();
}


class EmpleadoFijo implements Pagable {
    double salarioBase;

    EmpleadoFijo(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }
}


class EmpleadoPorHoras implements Pagable {
    double horas, tarifa;

    EmpleadoPorHoras(double horas, double tarifa) {
        this.horas = horas;
        this.tarifa = tarifa;
    }

    public double calcularSalario() {
        return horas * tarifa;
    }
}


class Consultor implements Pagable {
    double dias, tarifaDiaria;

    Consultor(double dias, double tarifaDiaria) {
        this.dias = dias;
        this.tarifaDiaria = tarifaDiaria;
    }

    public double calcularSalario() {
        return dias * tarifaDiaria;
    }
}


public class Main13 {
    public static void main(String[] args) {

        Pagable[] empleados = new Pagable[3];

        empleados[0] = new EmpleadoFijo(1000);
        empleados[1] = new EmpleadoPorHoras(40, 10);
        empleados[2] = new Consultor(5, 200);

        double totalNomina = 0;

        for (int i = 0; i < empleados.length; i++) {
            double salario = empleados[i].calcularSalario();
            System.out.println("salario: " + salario);
            totalNomina += salario;
        }

        System.out.println("nomina total: " + totalNomina);
    }
}
    

