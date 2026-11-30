/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author dalbe
 */
public class Factura extends Comprobante
{
    private String ruc;
    private String razonSocial;

    public Factura(String ruc, String razonSocial, int numero, Reservas reserva) {
        super(numero, reserva);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    @Override
    public String imprimirComprobante() 
    {
        return "=== FACTURA ELECTRONICA N° " + numero + " ===\n"
             + "Razon Social: " + razonSocial + "\n"
             + "RUC: " + ruc + "\n"
             + "Cancha: " + reserva.getCancha().getNombre() + " (" + reserva.getFecha() + ")\n"
             + "Descuento aplicado: S/ " + String.format("%.2f", descuento) + "\n"
             + "Subtotal: S/ " + String.format("%.2f", subtotal) + "\n"
             + "IGV (18%): S/ " + String.format("%.2f", igv) + "\n"
             + "TOTAL: S/ " + String.format("%.2f", total) + "\n"
             + "Adelanto pagado: S/ " + String.format("%.2f", reserva.getAdelanto()) + "\n"
             + "SALDO A PAGAR: S/ " + String.format("%.2f", saldo);
    }
    
    
}
