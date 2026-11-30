package Proyecto;

public class Empleados extends Persona {
    private int contrasena;
    private String rol,usuario;

    public Empleados(int contrasena, String rol, String usuario, String nombre, String apellido, int DNI) {
        super(nombre, apellido, DNI);
        this.contrasena = contrasena;
        this.rol = rol;
        this.usuario = usuario;
    }

    public int getContrasena() {
        return contrasena;
    }

    public void setContrasena(int contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    
    @Override
    public String VerInfo() {
        return  super.VerInfo()+ "\nRol:" + rol + "\nUsuario:" + usuario ;
    }


}
