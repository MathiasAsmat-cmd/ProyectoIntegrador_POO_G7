package Proyecto;

import java.util.Scanner;

public class Gestion_Servicios {
    private Servicios[] ArregloServicios;
    private int contadorServicios;
    
    //Cambiar cantidad del arreglo
    public Gestion_Servicios() {
        ArregloServicios= new Servicios[8];
        contadorServicios=0;
    }
    
    public Servicios[] getArregloServicios() 
    { 
        return ArregloServicios;
    }

    public int getContadorServicios() {
        return contadorServicios;
    }

    public void IngresarServicio(Servicios a) {
        boolean encontrado = false;

        if (a != null) {
            if (contadorServicios < ArregloServicios.length) {

                for (int i = 0; i < contadorServicios; i++) {
                    if (ArregloServicios[i].getCodigo() == a.getCodigo()) {
                        encontrado = true;
                        break;
                    }
                }

                if (encontrado == false) {
                    ArregloServicios[contadorServicios] = a;
                    contadorServicios++;
                    System.out.println("Se ingreso correctamente el servicio");
                } else {
                    System.out.println("El servicio ya existe");
                }

            } else {
                System.out.println("No hay espacio en la lista");
            }
        } else {
            System.out.println("Servicio invalido");
        }
    }
    
    
    public Servicios BuscarServicio(int codigo) {

        for (int i = 0; i < contadorServicios; i++) {
            if (ArregloServicios[i].getCodigo() == codigo) {
                System.out.println("Se encontro el Servicio");
                return ArregloServicios[i];
            }
        }

        System.out.println("No se encontro el Servicio");
        return null;
    }

    
    public void EliminarServicio(int codigo){
        boolean encontrado=false;
        for (int i = 0; i <contadorServicios; i++) {
            if(ArregloServicios[i].getCodigo()== codigo){
                encontrado=true;
                for (int j = i; j <contadorServicios-1; j++) {
                    ArregloServicios[j] = ArregloServicios[j+1];
                }
                ArregloServicios[contadorServicios-1]=null;
                contadorServicios--;
                break;
            }
        }
        if(encontrado){
            System.out.println("Se elimino correctamente el servicio");
        }else{
            System.out.println("No se encontro algun servicio con ese codigo");
        }
    }
    
   
    public void ModificarServicio(Servicios a) {
        int opcion;
        int aux;
        double precio;
        String cambio;
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Ingrese Atributo a Modificar:");
            System.out.println("1)Nombre");
            System.out.println("2)Codigo");
            System.out.println("3)Precio Unitario");
            System.out.println("4)Stock Disponible");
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
                System.out.println("Ingrese el nuevo codigo:");
                aux = s.nextInt();

                if (aux > 0) {
                    Servicios ref = BuscarServicio(aux);

                    if (ref == null || ref == a) {
                        a.setCodigo(aux);
                        System.out.println("Codigo modificado");
                    } else {
                        System.out.println("El codigo ya existe");
                    }
                } else {
                    System.out.println("Codigo invalido");
                }

            } else if (opcion == 3) {
                System.out.println("Ingrese el nuevo precio unitario:");
                precio = s.nextDouble();

                if (precio>0) {
                    a.setPrecioUnitario(precio);
                    System.out.println("Precio modificado");
                } else {
                    System.out.println("Precio invalido");
                }

            } else if (opcion == 4) {
                System.out.println("Ingrese el nuevo stock disponible:");
                aux = s.nextInt();

                if (aux >= 0) {
                    a.setStockDisponible(aux);
                    System.out.println("Stock modificado");
                } else {
                    System.out.println("Stock invalido");
                }

            } else {
                System.out.println("ERROR: Opcion invalida");
            }
        }
    }

}
    
    
 
