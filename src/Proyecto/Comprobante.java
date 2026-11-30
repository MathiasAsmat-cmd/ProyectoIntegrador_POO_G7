/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author dalbe
 */
public abstract class Comprobante 
{
    protected int numero;
    protected Reservas reserva;
    protected double subtotal;
    protected double descuento;
    protected double igv;
    protected double total;
    protected double saldo;

    public Comprobante(int numero, Reservas reserva) 
    {
        this.numero = numero;
        this.reserva = reserva;
        calcularTotal();
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Reservas getReserva() {
        return reserva;
    }

    public void setReserva(Reservas reserva) {
        this.reserva = reserva;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public double getIgv() {
        return igv;
    }

    public void setIgv(double igv) {
        this.igv = igv;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public void calcularTotal() 
    {
        double b = reserva.CalcularAlquiler() + reserva.getCargoIncidencias();

        for (int i = 0; i < reserva.getContadorServicios(); i++) 
        {
            b += reserva.getServicios()[i].obtenerPrecio() * reserva.getCantidadesServicios()[i];
        }
        for (int i = 0; i < reserva.getContadorPaquetes(); i++) 
        {
            b += reserva.getPaquetes()[i].obtenerPrecio() * reserva.getCantidadesPaquetes()[i];
        }

        reserva.getJugador().CalcularDescuento();
        descuento = b * reserva.getJugador().getDescuento();

        subtotal = b - descuento;
        igv = subtotal * 0.18;
        total = subtotal + igv;
        saldo = total - reserva.getAdelanto();
        
        if (saldo < 0) 
        {
            saldo = 0;    
        }
    }
 

    public abstract String imprimirComprobante();

}
