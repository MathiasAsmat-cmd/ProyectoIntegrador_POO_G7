
package Proyecto;

public class Reservas {

    private int numeroReserva;
    private Jugadores JugadorTitular;
    private Canchas cancha;

    private String fecha;
    private int horaInicio;
    private int duracion;
    private String estado;
    private int cantidadParticipantes;

    private Jugadores[] participantes;
    private int contadorParticipantes;

    private Servicios[] servicios;
    private int[] cantidadesServicios;
    private int contadorServicios;

    private Paquetes_Promocionales[] paquetes;
    private int[] cantidadesPaquetes;
    private int contadorPaquetes;

    private double adelanto;
    private double cargoIncidencias;
    private String[] historialEstados;
    private int contadorHistorial;

    public Reservas(int numeroReserva, Jugadores jugador,Canchas cancha, String fecha, int horaInicio,int duracion) {

        this.numeroReserva = numeroReserva;
        this.JugadorTitular = jugador;
        this.cancha = cancha;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;

        this.estado = "Pendiente";
        this.adelanto = 0;

        participantes = new Jugadores[22];
        contadorParticipantes = 0;
        cantidadParticipantes = 0;

        servicios = new Servicios[8];
        cantidadesServicios = new int[8];
        contadorServicios = 0;

        paquetes = new Paquetes_Promocionales[10];
        cantidadesPaquetes = new int[10];
        contadorPaquetes = 0;
        
        historialEstados = new String[10];
        contadorHistorial = 0;
        RegistrarHistorial("Pendiente");
    }
    
    private void RegistrarHistorial(String nuevoEstado) 
    {
        if (contadorHistorial < historialEstados.length) {
            historialEstados[contadorHistorial] = nuevoEstado;
            contadorHistorial++;
        }
    }

    public int getNumeroReserva() {
        return numeroReserva;
    }

    public Jugadores getJugador() {
        return JugadorTitular;
    }

    public Canchas getCancha() {
        return cancha;
    }

    public String getFecha() {
        return fecha;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getHoraFin() {
        return horaInicio + duracion;
    }

    public String getEstado() {
        return estado;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public int getCantidadParticipantes() {
        return cantidadParticipantes;
    }

    public int getContadorServicios() {
        return contadorServicios;
    }

    public int getContadorPaquetes() {
        return contadorPaquetes;
    }
    
    public Servicios[] getServicios() {
        return servicios;
    }

    public int[] getCantidadesServicios() {
        return cantidadesServicios;
    }

    public Paquetes_Promocionales[] getPaquetes() {
        return paquetes;
    }

    public int[] getCantidadesPaquetes() {
        return cantidadesPaquetes;
    }

    public String[] getHistorialEstados() {
        return historialEstados;
    }

    public int getContadorHistorial() {
        return contadorHistorial;
    }

    public Jugadores getJugadorTitular() {
        return JugadorTitular;
    }

    public void setJugadorTitular(Jugadores JugadorTitular) {
        this.JugadorTitular = JugadorTitular;
    }

    public Jugadores[] getParticipantes() {
        return participantes;
    }

    public void setParticipantes(Jugadores[] participantes) {
        this.participantes = participantes;
    }

    public int getContadorParticipantes() {
        return contadorParticipantes;
    }

    public void setContadorParticipantes(int contadorParticipantes) {
        this.contadorParticipantes = contadorParticipantes;
    }

    public double getCargoIncidencias() {
        return cargoIncidencias;
    }

    public void setCargoIncidencias(double cargoIncidencias) {
        this.cargoIncidencias = cargoIncidencias;
    }
    
    
    
    public double CalcularAlquiler() {
        double totalAlquiler = 0;
        for (int i = 0; i < duracion; i++) 
        {
            cancha.CalcularTarifa(horaInicio + i);
            totalAlquiler += cancha.getTarifaTotal();
        }
        return totalAlquiler;
    }

    public boolean AgregarParticipante(Jugadores participante) {

        if (participante == null) 
        {
            System.out.println("Jugador invalido");
            return false;
        }

        if (estado.equals("Cancelada") || estado.equals("Finalizada")) 
        {
            System.out.println("No se puede modificar esta reserva");
            return false;
        }

        if (contadorParticipantes >= participantes.length) 
        {
            System.out.println("No hay espacio para mas participantes");
            return false;
        }

        if (cancha == null) 
        {
            System.out.println("La reserva no tiene cancha asignada");
            return false;
        }

        if (contadorParticipantes >= cancha.getCapacidad()) 
        {
            System.out.println("Se alcanzo la capacidad maxima de la cancha");
            return false;
        }

        for (int i = 0; i < contadorParticipantes; i++) 
        {
            if (participantes[i].getDNI() == participante.getDNI()) 
            {
                System.out.println("El jugador ya esta registrado");
                return false;
            }
        }

        participantes[contadorParticipantes] = participante;
        contadorParticipantes++;
        cantidadParticipantes++;

        System.out.println("Participante agregado correctamente");
        return true;
    }

    public boolean AgregarServicio(Servicios servicio,int cantidad)
    {

        if (servicio == null || cantidad <= 0) 
        {
            return false;
        }

        for (int i = 0; i < contadorServicios; i++) 
        {
            if (servicios[i] == servicio) 
            {
                cantidadesServicios[i] += cantidad;
                return true;
            }
        }

        if (contadorServicios >= servicios.length) 
        {
            return false;
        }

        servicios[contadorServicios] = servicio;
        cantidadesServicios[contadorServicios] = cantidad;
        contadorServicios++;

        return true;
    }

    public boolean AgregarPaquete(Paquetes_Promocionales paquete, int cantidad) 
    {
        if (paquete == null || cantidad <= 0) 
        {
            return false;
        }

        for (int i = 0; i < contadorPaquetes; i++) 
        {
            if (paquetes[i] == paquete) 
            {
                cantidadesPaquetes[i] += cantidad;
                return true;
            }
        }

        if (contadorPaquetes >= paquetes.length) 
        {
            return false;
        }

        paquetes[contadorPaquetes] = paquete;
        cantidadesPaquetes[contadorPaquetes] = cantidad;
        contadorPaquetes++;

        return true;
    }
    
    public boolean Confirmar() 
    {
        if (estado.equals("Pendiente")) 
        {
            this.adelanto = CalcularAlquiler() * 0.50;
            this.estado = "Confirmada";
            RegistrarHistorial("Confirmada");
            System.out.println("Reserva confirmada. Adelanto 50%: S/ " + adelanto);
            return true;
        }
        System.out.println("Solo se pueden confirmar reservas Pendientes");
        return false;
    }

    public boolean IniciarPartido() 
    {
        if (estado.equals("Confirmada")) 
        {
            this.estado = "En Juego";
            this.cancha.setEstado("Ocupada");
            RegistrarHistorial("En Juego");
            System.out.println("Partido iniciado. Cancha Ocupada");
            return true;
        }
        System.out.println("La reserva debe estar Confirmada para iniciar");
        return false;
    }

    public boolean FinalizarPartido(double incidencias) 
    {
        if (estado.equals("En Juego"))
        {
            this.cargoIncidencias = incidencias;
            this.estado = "Finalizada";
            this.cancha.setEstado("Disponible");
            this.JugadorTitular.RegistrarReservaFinalizada();
            RegistrarHistorial("Finalizada");
            System.out.println("Partido finalizado. Cancha Disponible");
            return true;
        }
        System.out.println("La reserva debe estar En Juego para finalizar");
        return false;
    }

    public boolean Cancelar(int horasAnticipacion) 
    {
        if (estado.equals("Finalizada") || estado.equals("Cancelada")) {
            System.out.println("No se puede modificar una reserva Finalizada o Cancelada");
            return false;
        }
        this.estado = "Cancelada";
        this.cancha.setEstado("Disponible");
        if (horasAnticipacion >= 24) {
            this.adelanto = 0;
            RegistrarHistorial("Cancelada (Adelanto devuelto)");
            System.out.println("Reserva cancelada. Se devolvio el adelanto");
        } else {
            RegistrarHistorial("Cancelada (Adelanto retenido)");
            System.out.println("Reserva cancelada. El adelanto queda retenido");
        }
        return true;
    }

    public String VerInfo() 
    {
        return "Reserva: " + numeroReserva + "\nJugador titular: " + JugadorTitular.getNombre() + " " + JugadorTitular.getApellido() + "\nCancha: " + cancha.getNombre() + "\nFecha: " + fecha + "\nHora inicio: " + horaInicio + ":00" + "\nHora fin: " + getHoraFin() + ":00" + "\nDuracion: " + duracion + " horas" + "\nEstado: " + estado + "\nParticipantes: " + cantidadParticipantes + "\nServicios diferentes: " + contadorServicios + "\nPaquetes diferentes: " + contadorPaquetes + "\nAdelanto: S/ " + adelanto;
    }
}

