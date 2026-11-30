package Proyecto;

public class Autenticacion {
    
    public Empleados iniciarSesion(SistemaComplejo sistema, String usuario, int clave) {
        Empleados emp = sistema.getGestionEmpleados().BuscarEmpleadoUsuario(usuario);
        if (emp != null && emp.getContrasena() == clave) {
            return emp;
        }
        return null;
    }

    public boolean tienePermiso(Empleados emp, int opcionMenu) {
        if (emp == null) {
            return false;
        }
        if (emp instanceof Administrador) {
            return true;
        }
        if (emp instanceof Recepcionista && (opcionMenu == 1 || opcionMenu == 2)) {
            return true;
        }
        if (emp instanceof Encargado_Cancha && opcionMenu == 3) {
            return true;
        }
        return false;
    } 
}
