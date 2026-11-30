package Proyecto;

public class Futbol7 extends Canchas {
    
    public Futbol7( int codigo, int capacidad, String nombre, String tipo, String estado) {
        super(codigo, capacidad, nombre, tipo, estado);
        this.tarifaBase = 80;
        this.tarifaTotal = tarifaBase;
    }

    @Override
    public void CalcularTarifa(int hora) {
        if (hora >= 18 && hora < 23) {
            tarifaTotal = tarifaBase * 1.15;
        } else {
            tarifaTotal = tarifaBase;
        }
    }
    


}
