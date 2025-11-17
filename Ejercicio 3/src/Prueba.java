import java.util.ArrayList;

public class Prueba {
    public static void main(String[] args) {

        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("Juan", 250000));
        empleados.add(new EmpleadoTemporal("Maria", 120, 1500));
        empleados.add(new EmpleadoPlanta("Carlos", 300000));

        for (Empleado e : empleados) {
            System.out.println("Empleado: " + e.getNombre());
            System.out.println("Sueldo: " + e.calcularSueldo());

            if (e instanceof EmpleadoPlanta) {
                System.out.println("Tipo: Planta Permanente");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("Tipo: Temporal");
            }

            System.out.println("-----------------------");
        }
    }
}
