/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author dalbe
 */
public class SistemaComplejo 
{
    private Gestion_Empleados gestionEmpleados;
    private Gestion_Canchas gestionCanchas;
    private Gestion_Jugadores gestionJugadores;
    private Gestion_Servicios gestionServicios;
    private Gestion_Paquetes gestionPaquetes;
    private Gestion_Reservas gestionReservas;

    public SistemaComplejo() {
        gestionEmpleados = new Gestion_Empleados();
        gestionCanchas = new Gestion_Canchas();
        gestionJugadores = new Gestion_Jugadores();
        gestionServicios = new Gestion_Servicios();
        gestionPaquetes = new Gestion_Paquetes();
        gestionReservas = new Gestion_Reservas();

        Empleados adminInicial = new Administrador(1234, "Administrador", "admin", "Admin", "Principal", 11111111);
        gestionEmpleados.IngresarEmpleados(adminInicial);
    }

    public Gestion_Empleados getGestionEmpleados() {
        return gestionEmpleados;
    }

    public Gestion_Canchas getGestionCanchas() {
        return gestionCanchas;
    }

    public Gestion_Jugadores getGestionJugadores() {
        return gestionJugadores;
    }

    public Gestion_Servicios getGestionServicios() {
        return gestionServicios;
    }

    public Gestion_Paquetes getGestionPaquetes() {
        return gestionPaquetes;
    }

    public Gestion_Reservas getGestionReservas() {
        return gestionReservas;
    }
}
