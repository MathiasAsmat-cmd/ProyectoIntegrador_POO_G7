/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author dalbe
 */
public class Boleta extends Comprobante
{

    public Boleta(int numero, Reservas reserva) {
        super(numero, reserva);
    }

    @Override
    public String imprimirComprobante()
    {
        return "=== BOLETA DE VENTA N° " + numero + " ===\n"
             + "Cliente: " + reserva.getJugador().getNombre() + " " + reserva.getJugador().getApellido() + "\n"
             + "DNI: " + reserva.getJugador().getDNI() + "\n"
             + "Cancha: " + reserva.getCancha().getNombre() + " (" + reserva.getFecha() + ")\n"
             + "Descuento aplicado: S/ " + String.format("%.2f", descuento) + "\n"
             + "Subtotal: S/ " + String.format("%.2f", subtotal) + "\n"
             + "IGV (18%): S/ " + String.format("%.2f", igv) + "\n"
             + "TOTAL: S/ " + String.format("%.2f", total) + "\n"
             + "Adelanto pagado: S/ " + String.format("%.2f", reserva.getAdelanto()) + "\n"
             + "SALDO A PAGAR: S/ " + String.format("%.2f", saldo);
    }
    
    
    
}
