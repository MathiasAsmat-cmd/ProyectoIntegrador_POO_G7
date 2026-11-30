package Proyecto;

public abstract class Jugadores extends Persona{
    protected int telefono,reservasFinalizadas;
    protected String correo,tipo;
    protected double descuento;

    public Jugadores(int telefono, String correo, String nombre, String apellido, int DNI) {
        super(nombre, apellido, DNI);
        this.telefono = telefono;
        this.correo = correo;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTipo() {
        return tipo;
    }

    public int getReservasFinalizadas() {
        return reservasFinalizadas;
    }

    public double getDescuento() {
        return descuento;
    }

    public void RegistrarReservaFinalizada() {
        reservasFinalizadas++;
        if (reservasFinalizadas >= 5) 
        {
            this.tipo = "Frecuente";
            this.descuento = 0.10;
        }
    }

    public void setReservasFinalizadas(int reservasFinalizadas) {
        if (reservasFinalizadas >= 0) {
            this.reservasFinalizadas = reservasFinalizadas;
        } else {
            System.out.println("Cantidad de reservas invalida");
        }
    }

    public abstract void CalcularDescuento();

    
}
