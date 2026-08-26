public class EmpleadoTiempoCompleto extends Empleado {

    private long bonificacion;

    // Constructor
    public EmpleadoTiempoCompleto(
            String nombre,
            long salario,
            long bonificacion) {

        super(nombre, salario);
        this.bonificacion = bonificacion;
    }

    // Sobreescritura
    @Override
    public long calcularSalario() {
        return salario + bonificacion;
    }

    public long getBonificacion() {
        return bonificacion;
    }
}