package Proyecto;

public class Jugador_Regular extends Jugadores{

    public Jugador_Regular(int telefono, String correo, String nombre, String apellido, int DNI) {
        super(telefono, correo, nombre, apellido, DNI);
        this.tipo = "Regular";
        this.descuento = 0;
    }

    @Override
    public void CalcularDescuento() {
        descuento = 0;
    }
}
