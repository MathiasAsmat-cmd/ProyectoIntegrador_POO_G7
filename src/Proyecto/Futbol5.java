package Proyecto;

public class Futbol5 extends Canchas {

    public Futbol5( int codigo, int capacidad, String nombre, String tipo, String estado) {
        super(codigo, capacidad, nombre, tipo, estado);
        this.tarifaBase = 50;
        this.tarifaTotal = tarifaBase;
    }

    @Override
    public void CalcularTarifa(int hora) {
        if (hora >= 18 && hora < 23) {
            tarifaTotal = tarifaBase * 1.10;
        } else {
            tarifaTotal = tarifaBase;
        }
    }


    
}
