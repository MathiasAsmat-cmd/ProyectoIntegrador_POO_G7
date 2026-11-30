package Proyecto;

public class Futbol11 extends Canchas {

    public Futbol11( int codigo, int capacidad, String nombre, String tipo, String estado) {
        super(codigo, capacidad, nombre, tipo, estado);
        this.tarifaBase = 120;
        this.tarifaTotal = tarifaBase;
    }

    @Override
    public void CalcularTarifa(int hora) {
        if (hora >= 18 && hora < 23) {
            tarifaTotal = tarifaBase * 1.20;
        } else {
            tarifaTotal = tarifaBase;
        }
    }
    
  
}
