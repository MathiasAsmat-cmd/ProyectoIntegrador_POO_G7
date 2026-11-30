
package Proyecto;

import java.util.Scanner;

public class Gestion_Jugadores {
    private Jugadores[] ArregloJugadores;
    private int contadorJugadores;
    
    //Cambiar cantidad del arreglo

    public Gestion_Jugadores() {
        ArregloJugadores = new Jugadores[22];
        contadorJugadores = 0;
    }
    
    public Jugadores[] getArregloJugadores() 
    { 
        return ArregloJugadores; 
    }
    
    public int getContadorJugadores() {
        return contadorJugadores;
    }
    
    public void IngresarJugador(Jugadores a) {
        boolean encontrado = false;
        if (a != null) {
            if (contadorJugadores < ArregloJugadores.length) {

                for (int i = 0; i < contadorJugadores; i++) {
                    if (ArregloJugadores[i].getDNI() == a.getDNI()) {
                        encontrado = true;
                        break;
                    }
                }

                if (encontrado == false) {
                    ArregloJugadores[contadorJugadores] = a;
                    contadorJugadores++;
                    System.out.println("Se ingreso correctamente el jugador");
                } else {
                    System.out.println("El jugador ya existe");
                }

            } else {
                System.out.println("No hay espacio en la lista");
            }
        } else {
            System.out.println("Jugador invalido");
        }
    }
    
    
    public Jugadores BuscarJugador(int dni) {
        
        for (int i = 0; i < contadorJugadores; i++) {
            if (ArregloJugadores[i].getDNI() == dni) {
                System.out.println("Se encontro el Jugador");
                return ArregloJugadores[i];
            }
        }

        System.out.println("No se encontro el Jugador");
        return null;
    }

     
    public void EliminarJugador(int dni){
        boolean encontrado=false;
        for (int i = 0; i <contadorJugadores; i++) {
            if(ArregloJugadores[i].getDNI()== dni){
                encontrado=true;
                for (int j = i; j <contadorJugadores-1; j++) {
                    ArregloJugadores[j] = ArregloJugadores[j+1];
                }
                ArregloJugadores[contadorJugadores-1]=null;
                contadorJugadores--;
                break;
            }
        }
        if(encontrado){
            System.out.println("Se elimino correctamente el Jugador");
        }else{
            System.out.println("No se encontro el Jugador con ese DNI");
        }
    } 
     

    public void ModificarJugador(Jugadores a) {
        int opcion;
        int aux;
        String cambio;
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Ingrese Atributo a Modificar:");
            System.out.println("1)Nombre");
            System.out.println("2)Apellido");
            System.out.println("3)Correo");
            System.out.println("4)DNI");
            System.out.println("5)Telefono");
            System.out.println("0)Salir");

            opcion = s.nextInt();
            s.nextLine();

            if (opcion == 0) {
                break;

            } else if (opcion == 1) {
                System.out.println("Ingrese el nuevo nombre:");
                cambio = s.nextLine();
                a.setNombre(cambio);
                System.out.println("Nombre modificado");

            } else if (opcion == 2) {
                System.out.println("Ingrese el nuevo apellido:");
                cambio = s.nextLine();
                a.setApellido(cambio);
                System.out.println("Apellido modificado");

            } else if (opcion == 3) {
                System.out.println("Ingrese el nuevo correo:");
                cambio = s.nextLine();

                boolean tieneArroba = false;
                boolean tienePunto = false;

                for (int i = 0; i < cambio.length(); i++) {
                    char c = cambio.charAt(i);
                    if (c == '@' && i > 0) {
                        tieneArroba = true;
                    }
                    if (c == '.' && tieneArroba && i < cambio.length() - 1) {
                        tienePunto = true;
                    }
                }
                if (tieneArroba && tienePunto) {
                    a.setCorreo(cambio);
                    System.out.println("Correo modificado");
                } else {
                    System.out.println("Correo invalido");
                }

            } else if (opcion == 4) {
                System.out.println("Ingrese el nuevo DNI:");
                aux = s.nextInt();

                if (aux >= 10000000 && aux <= 99999999) {
                    Jugadores ref = BuscarJugador(aux);

                    if (ref == null || ref == a) {
                        a.setDNI(aux);
                        System.out.println("DNI modificado");
                    } else {
                        System.out.println("El DNI ya existe");
                    }
                } else {
                    System.out.println("DNI invalido");
                }

            } else if (opcion == 5) {
                System.out.println("Ingrese el nuevo telefono:");
                aux = s.nextInt();

                if (aux > 0) {
                    a.setTelefono(aux);
                    System.out.println("Telefono modificado");
                } else {
                    System.out.println("Telefono invalido");
                }

            } else {
                System.out.println("ERROR: Opcion invalida");
            }
        }
    }

    
    

    
}
