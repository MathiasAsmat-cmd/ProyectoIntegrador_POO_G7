package Proyecto;

import java.util.Scanner;

public class Gestion_Paquetes {

    private Paquetes_Promocionales[] ArregloPaquetes;
    private int contadorPaquetes;

    public Gestion_Paquetes() {
        ArregloPaquetes = new Paquetes_Promocionales[10];
        contadorPaquetes = 0;
    }
    
    public Paquetes_Promocionales[] getArregloPaquetes() 
    { 
        return ArregloPaquetes; 
    }

    public int getContadorPaquetes() {
        return contadorPaquetes;
    }

    public void IngresarPaquete(Paquetes_Promocionales a) {
        boolean encontrado = false;

        if (contadorPaquetes < ArregloPaquetes.length) {
            for (int i = 0; i < contadorPaquetes; i++) {
                if (ArregloPaquetes[i].getNombre().equals(a.getNombre())) {
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                System.out.println("El paquete ya existe");
            } else {
                ArregloPaquetes[contadorPaquetes] = a;
                contadorPaquetes++;
                System.out.println("Paquete ingresado correctamente");
            }

        } else {
            System.out.println("No hay espacio para mas paquetes");
        }
    }

    public Paquetes_Promocionales BuscarPaquete(String nombre) {
        for (int i = 0; i < contadorPaquetes; i++) {
            if (ArregloPaquetes[i].getNombre().equals(nombre)) {
                System.out.println("Se encontro el paquete");
                return ArregloPaquetes[i];
            }
        }

        System.out.println("No se encontro el paquete");
        return null;
    }

    public void EliminarPaquete(String nombre) {
        boolean encontrado = false;

        for (int i = 0; i < contadorPaquetes; i++) {
            if (ArregloPaquetes[i].getNombre().equals(nombre)) {
                encontrado = true;

                for (int j = i; j < contadorPaquetes - 1; j++) {
                    ArregloPaquetes[j] = ArregloPaquetes[j + 1];
                }

                ArregloPaquetes[contadorPaquetes - 1] = null;
                contadorPaquetes--;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Paquete eliminado correctamente");
        } else {
            System.out.println("No se encontro el paquete");
        }
    }

    public void ModificarPaquete(Paquetes_Promocionales a) {
        int opcion;
        double precio;
        String cambio;
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Ingrese Atributo a Modificar:");
            System.out.println("1)Nombre");
            System.out.println("2)Precio");
            System.out.println("0)Salir");

            opcion = s.nextInt();
            s.nextLine();

            if (opcion == 0) {
                break;

            } else if (opcion == 1) {
                System.out.println("Ingrese el nuevo nombre:");
                cambio = s.nextLine();

                Paquetes_Promocionales ref = BuscarPaquete(cambio);

                if (ref == null || ref == a) {
                    a.setNombre(cambio);
                    System.out.println("Nombre modificado");
                } else {
                    System.out.println("El nombre ya existe");
                }

            } else if (opcion == 2) {
                System.out.println("Ingrese el nuevo precio:");
                precio = s.nextDouble();

                if (precio >= 0) {
                    a.setPrecio(precio);
                    System.out.println("Precio modificado");
                } else {
                    System.out.println("Precio invalido");
                }

            } else {
                System.out.println("ERROR: Opcion invalida");
            }
        }
    }
    
    public String VerInfo() {
        String cad = "";
        System.out.println("\nArreglo de paquetes:");
        for (int i = 0; i < contadorPaquetes; i++) {
            cad = cad + "\n" + ArregloPaquetes[i].VerInfo() + "\n";
        }
        return cad;
    }

}
