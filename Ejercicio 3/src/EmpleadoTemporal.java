public class EmpleadoTemporal extends Empleado {

    private int horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoTemporal(String nombre, int horasTrabajadas, double pagoPorHora) {
        super(nombre);
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * pagoPorHora;
    }
}
