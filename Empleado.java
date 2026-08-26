public class Empleado {

    protected String nombre;
    protected long salario;

    // Constructor
    public Empleado(String nombre, long salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    // Método para calcular salario
    public long calcularSalario() {
        return salario;
    }

    public String getNombre() {
        return nombre;
    }

    public long getSalario() {
        return salario;
    }
}