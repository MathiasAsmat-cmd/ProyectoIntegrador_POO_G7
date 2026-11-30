package Proyecto;

public class Servicios implements cobro
{
    private String nombre;
    private int codigo,stockDisponible;
    private double precioUnitario;

    public Servicios(String nombre, int codigo, int stockDisponible, double precioUnitario) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.stockDisponible = stockDisponible;
        this.precioUnitario = precioUnitario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(int stockDisponible) {
         if (stockDisponible >= 0){
             this.stockDisponible = stockDisponible;
         }
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
    
 
    
    public String VerInfo() {
        return "Codigo: " + codigo+ "\nNombre: " + nombre+ "\nStock disponible: " + stockDisponible+ "\nPrecio unitario: S/ " + precioUnitario;
    }

    @Override
    public double obtenerPrecio() 
    {
        return this.precioUnitario;
    }
}
