package run;

import Modelo.Cargo;
import Modelo.Empleado;
import dao.CargoDAO;
import dao.EmpleadoDAO;
import jakarta.persistence.*;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("empbd");
        EntityManager em = emf.createEntityManager();

        CargoDAO cargoDao = new CargoDAO(em);
        EmpleadoDAO empleadoDao = new EmpleadoDAO(em)
        Cargo ceo = new Cargo();
        ceo.setNombre("CEO");
        cargoDao.guardar(ceo);

        Cargo dev = new Cargo();
        dev.setNombre("Desarrollador");
        cargoDao.guardar(dev);

        Empleado e1 = new Empleado();
        e1.setNombre("Kevin");
        e1.setCargo(ceo);
        empleadoDao.guardar(e1);

        Empleado e2 = new Empleado();
        e2.setNombre("Luis");
        e2.setCargo(dev);
        empleadoDao.guardar(e2);

        System.out.println(" Creación de registros .\n");



        System.out.println(" Lista de empleados:");
        listarEmpleados(empleadoDao);


        e2.setNombre("Luis Fernando");
        empleadoDao.Actualizar(e2);

        dev.setNombre("Programador ");
        cargoDao.Actualizar(dev);

        System.out.println("\n Después de modificar:");
        listarEmpleados(empleadoDao);


        empleadoDao.eliminar(e1.getId());
        cargoDao.eliminar(ceo.getId());

        System.out.println("\n Después de eliminar:");
        listarEmpleados(empleadoDao);
        listarCargos(cargoDao);


        em.close();
        emf.close();
    }

    private static void listarEmpleados(EmpleadoDAO empleadoDao) {
        List<Empleado> empleados = empleadoDao.listar();
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
        } else {
            for (Empleado e : empleados) {
                String nombreCargo = (e.getCargo() != null) ? e.getCargo().getNombre() : "Sin cargo";
                System.out.println("- " + e.getNombre() + " (" + nombreCargo + ")");
            }
        }
    }

    private static void listarCargos(CargoDAO cargoDao) {
        List<Cargo> cargos = cargoDao.listar();
        if (cargos.isEmpty()) {
            System.out.println("No hay cargos registrados.");
        } else {
            System.out.println(" Lista de cargos:");
            for (Cargo c : cargos) {
                System.out.println("- " + c.getNombre());
            }
        }
    }
}
