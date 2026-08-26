public class EmpleadoPorHoras extends Empleado {

    private int horasTrabajadas;
    private long valorHora;

    // Constructor
    public EmpleadoPorHoras(
            String nombre,
            int horasTrabajadas,
            long valorHora) {

        super(nombre, 0);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    // Sobreescritura
    @Override
    public long calcularSalario() {
        return horasTrabajadas * valorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public long getValorHora() {
        return valorHora;
    }
}