
package Proyecto;

public class Gestion_Reservas {

    private Reservas[] ArregloReservas;
    private int contadorReservas;
    private int numReservas;
    
    public Gestion_Reservas() {
        ArregloReservas = new Reservas[100];
        contadorReservas = 0;
        numReservas = 1;
    }
    
    public int getContador() {
        return contadorReservas;
    }

    public int getNumReservas() {
        return numReservas;
    }

    public Reservas[] getArregloReservas() {
        return ArregloReservas;
    }
    
    public boolean VerificarDisponibilidad(Canchas cancha,String fecha, int horaInicio, int duracion) 
    {
        if (cancha == null) 
        {
            return false;
        }
        if (cancha.getEstado().equalsIgnoreCase("En Mantenimiento")) 
        {
            return false;
        }
        int horaFinNueva = horaInicio + duracion;

        for (int i = 0; i < contadorReservas; i++) 
        {
            Reservas r = ArregloReservas[i];

            if (!r.getEstado().equalsIgnoreCase("Cancelada")) 
            {
                if (r.getCancha().getCodigo() == cancha.getCodigo() && r.getFecha().equalsIgnoreCase(fecha)) 
                {
                    int horaInicioExistente = r.getHoraInicio();
                    int horaFinExistente = r.getHoraFin();

                    if (horaInicio < horaFinExistente && horaFinNueva > horaInicioExistente) 
                    {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    
    public boolean IngresarReserva(Reservas r) 
    {
        if (r == null) 
        {
            System.out.println("Reserva invalida");
            return false;
        }
        if (contadorReservas >= ArregloReservas.length) {
            System.out.println("No hay espacio para mas reservas");
            return false;
        }
        if (r.getCancha() == null || r.getJugador() == null) 
        {
            System.out.println("Cancha o jugador invalido");
            return false;
        }
        if (BuscarReserva(r.getNumeroReserva()) != null) 
        {
            System.out.println("Ya existe una reserva con ese numero");
            return false;
        }
        if (r.getDuracion() < 1 || r.getDuracion() > 3) 
        {
            System.out.println("La duracion debe estar entre 1 y 3 horas");
            return false;
        }
        if (r.getHoraInicio() < 8 || r.getHoraInicio() > 23 || r.getHoraFin() > 24) 
        {
            System.out.println("Horario fuera del rango permitido (8:00 a 23:00)");
            return false;
        }
        if (!VerificarDisponibilidad(r.getCancha(), r.getFecha(), r.getHoraInicio(), r.getDuracion())) 
        {
            System.out.println("La cancha no esta disponible en ese horario o esta en mantenimiento");
            return false;
        }

        ArregloReservas[contadorReservas] = r;
        contadorReservas++;
        numReservas++;
        System.out.println("Reserva creada correctamente");
        return true;
    }
    


    public Reservas BuscarReserva(int numero) 
    {

        for (int i = 0; i < contadorReservas; i++) {

            if (ArregloReservas[i].getNumeroReserva() == numero) 
            {
                return ArregloReservas[i];
            }
        }

        return null;
    }
    
    public boolean confirmar(Reservas r) {
        if (r != null) {
            return r.Confirmar();
        }
        return false;
    }

    public boolean iniciar(Reservas r) 
    {
        if (r != null) 
        {
            return r.IniciarPartido();
        }
        return false;
    }

    public boolean finalizar(Reservas r, double incidencias) 
    {
        if (r != null) 
        {
            return r.FinalizarPartido(incidencias);
        }
        return false;
    }

    public boolean cancelar(Reservas r, int horasAnticipacion) 
    {
        if (r != null) 
        {
            return r.Cancelar(horasAnticipacion);
        }
        return false;
    }
    

    public void MostrarReservas() {

        if (contadorReservas == 0) {
            System.out.println("No hay reservas registradas");
            return;
        }

        for (int i = 0; i < contadorReservas; i++) {
            System.out.println(ArregloReservas[i].VerInfo()+"\n");
        }
    }

    public int getContadorReservas() {
        return contadorReservas;
    }
}
