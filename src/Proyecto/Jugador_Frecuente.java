package Proyecto;

public class Jugador_Frecuente extends Jugadores {

    public Jugador_Frecuente(int telefono, String correo, String nombre, String apellido, int DNI) {
        super(telefono, correo, nombre, apellido, DNI);
        this.tipo = "Frecuente";
        this.descuento = 0.10;
    }
    
    @Override
    public void CalcularDescuento() {
        descuento = 0.10;
    }
}
