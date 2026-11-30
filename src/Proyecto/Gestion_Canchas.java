package Proyecto;

import java.util.Scanner;

public class Gestion_Canchas {
    private int contadorCanchas;
    private Canchas[] ArregloCanchas;

    public Gestion_Canchas() {
        ArregloCanchas = new Canchas[5];
        contadorCanchas=0;
    }
    
    public Canchas[] getArregloCanchas() 
    {
        return ArregloCanchas; 
    }

    public int getContadorCanchas() {
        return contadorCanchas;
    }
    
    public void IngresarCancha(Canchas a) {
        boolean encontrado = false;
        if (a != null) {
            if (contadorCanchas < ArregloCanchas.length) {

                for (int i = 0; i < contadorCanchas; i++) {
                    if (ArregloCanchas[i].getCodigo() == a.getCodigo()) {
                        encontrado = true;
                        break;
                    }
                }
                if (encontrado == false) {
                    ArregloCanchas[contadorCanchas] = a;
                    contadorCanchas++;
                    System.out.println("Se ingreso correctamente la cancha");
                } else {
                    System.out.println("La cancha ya existe");
                }

            } else {
                System.out.println("No hay espacio en la lista");
            }
        } else {
            System.out.println("Cancha invalida");
        }
    }
    
    
    public Canchas BuscarCancha(int codigo) {

        for (int i = 0; i < contadorCanchas; i++) {
            if (ArregloCanchas[i].getCodigo() == codigo) {
                System.out.println("Se encontro la Cancha");
                return ArregloCanchas[i];
            }
        }

        System.out.println("No se encontro la Cancha");
        return null;
    }

    
    public void EliminarCancha(int codigo){
        boolean encontrado=false;
        for (int i = 0; i <contadorCanchas; i++) {
            if(ArregloCanchas[i].getCodigo()== codigo){
                encontrado=true;
                for (int j = i; j <contadorCanchas-1; j++) {
                    ArregloCanchas[j] = ArregloCanchas[j+1];
                }
                ArregloCanchas[contadorCanchas-1]=null;
                contadorCanchas--;
                break;
            }
        }
        if(encontrado){
            System.out.println("Se elimino correctamente la cancha");
        }else{
            System.out.println("No se encontro la cancha con ese codigo");
        }
    }
      
    
    public void ModificarCancha(Canchas a) {
        int opcion;
        int aux;
        String cambio;
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Ingrese Atributo a Modificar:");
            System.out.println("1)Nombre");
            System.out.println("2)Estado");
            System.out.println("3)Codigo");
            System.out.println("4)Capacidad");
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
                System.out.println("Ingrese el nuevo estado:");
                cambio = s.nextLine();
                a.setEstado(cambio);
                System.out.println("Estado modificado");

            } else if (opcion == 3) {
                System.out.println("Ingrese el nuevo codigo:");
                aux = s.nextInt();

                if (aux > 0) {
                    Canchas ref = BuscarCancha(aux);

                    if (ref == null || ref == a) {
                        a.setCodigo(aux);
                        System.out.println("Codigo modificado");
                    } else {
                        System.out.println("El codigo ya existe");
                    }
                } else {
                    System.out.println("Codigo invalido");
                }

            } else if (opcion == 4) {
                System.out.println("Ingrese la nueva capacidad:");
                aux = s.nextInt();

                if (aux > 0) {
                    a.setCapacidad(aux);
                    System.out.println("Capacidad modificada");
                } else {
                    System.out.println("Capacidad invalida");
                }

            } else {
                System.out.println("ERROR: Opcion invalida");
            }
        }
    }

    
}
