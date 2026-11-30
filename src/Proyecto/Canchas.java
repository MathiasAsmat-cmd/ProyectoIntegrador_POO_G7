package Proyecto;

public abstract class Canchas {
    protected int codigo,capacidad;
    protected String nombre,tipo,estado;
    protected double tarifaTotal,tarifaBase;

    public Canchas(int codigo, int capacidad, String nombre, String tipo, String estado) {
        this.codigo = codigo;
        this.capacidad = capacidad;
        this.nombre = nombre;
        this.tipo = tipo;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTarifaTotal() {
        return tarifaTotal;
    }

    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase > 0) {
            this.tarifaBase = tarifaBase;
        } else {
            System.out.println("Tarifa base invalida");
        }
    }

    public double getTarifaBase() {
        return tarifaBase;
    }
    

    //Cada tipo de cancha calcula su tarifa de manera distinta: en horario nocturno(desde las 18:00) se aplica un recargo por iluminación cuyo porcentaje depende del tipo de cancha.
    public abstract void CalcularTarifa(int hora);

    
}
