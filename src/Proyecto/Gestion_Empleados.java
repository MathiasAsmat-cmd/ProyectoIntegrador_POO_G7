package Proyecto;

import java.util.Scanner;

public class Gestion_Empleados {
    private int contadorEmpleados;
    private Empleados[] ArregloEmpleados;

    public Gestion_Empleados() {
        ArregloEmpleados = new Empleados[15];
        contadorEmpleados=0;
    }
    
    public Empleados[] getArregloEmpleados() 
    { 
        return ArregloEmpleados;
    }
    
    public int getContadorEmpleados() {
        return contadorEmpleados;
    }
    
    public void IngresarEmpleados(Empleados a) {
        boolean encontrado = false;

        if (a != null) {
            if (contadorEmpleados < ArregloEmpleados.length) {

                for (int i = 0; i < contadorEmpleados; i++) {
                    if (ArregloEmpleados[i].getUsuario().equals(a.getUsuario())
                            || ArregloEmpleados[i].getDNI() == a.getDNI()) {
                        encontrado = true;
                        break;
                    }
                }

                if (encontrado == false) {
                    ArregloEmpleados[contadorEmpleados] = a;
                    contadorEmpleados++;
                    System.out.println("Se ingreso correctamente el empleado");
                } else {
                    System.out.println("El DNI o usuario ya existe");
                }

            } else {
                System.out.println("No hay espacio en la lista");
            }
        } else {
            System.out.println("Empleado invalido");
        }
    }
    
    
    public Empleados BuscarEmpleadoDNI(int dni) {

        for (int i = 0; i < contadorEmpleados; i++) {
            if (ArregloEmpleados[i].getDNI() == dni) {
                System.out.println("Se encontro el Empleado");
                return ArregloEmpleados[i];
            }
        }

        System.out.println("No se encontro el Empleado");
        return null;
    }

    
    public Empleados BuscarEmpleadoUsuario(String usuario) {

        for (int i = 0; i < contadorEmpleados; i++) {
            if (ArregloEmpleados[i].getUsuario().equals(usuario)) {
                System.out.println("Se encontro el Empleado");
                return ArregloEmpleados[i];
            }
        }

        System.out.println("No se encontro el Empleado");
        return null;
    }

    
    
    public void EliminarEmpleados(int dni){
        boolean encontrado=false;
        for (int i = 0; i <contadorEmpleados; i++) {
            if(ArregloEmpleados[i].getDNI()== dni){
                encontrado=true;
                for (int j = i; j <contadorEmpleados-1; j++) {
                    ArregloEmpleados[j] = ArregloEmpleados[j+1];
                }
                ArregloEmpleados[contadorEmpleados-1]=null;
                contadorEmpleados--;
                break;
            }
        }
        if(encontrado){
            System.out.println("Se elimino correctamente el empleado");
        }else{
            System.out.println("No se encontro el empleado con ese DNI");
        }
    }
    
    public void ModificarEmpleados(Empleados a) {
        int opcion;
        int aux;
        String cambio;
        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Ingrese Atributo a Modificar:");
            System.out.println("1)Nombre");
            System.out.println("2)Apellido");
            System.out.println("3)Usuario");
            System.out.println("4)DNI");
            System.out.println("5)Contrasena");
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
                System.out.println("Ingrese el nuevo usuario:");
                cambio = s.nextLine();

                Empleados ref = BuscarEmpleadoUsuario(cambio);

                if (ref == null || ref == a) {
                    a.setUsuario(cambio);
                    System.out.println("Usuario modificado");
                } else {
                    System.out.println("El usuario ya existe");
                }

            } else if (opcion == 4) {
                System.out.println("Ingrese el nuevo DNI:");
                aux = s.nextInt();

                if (aux >= 10000000 && aux <= 99999999) {
                    Empleados ref = BuscarEmpleadoDNI(aux);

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
                System.out.println("Ingrese la nueva contrasena:");
                aux = s.nextInt();

                if (aux > 0) {
                    a.setContrasena(aux);
                    System.out.println("Contrasena modificada");
                } else {
                    System.out.println("Contrasena invalida");
                }

            } else {
                System.out.println("ERROR: Opcion invalida");
            }
        }
    }

    public void setContadorEmpleados(int contadorEmpleados) {
        this.contadorEmpleados = contadorEmpleados;
    }

    public void setArregloEmpleados(Empleados[] ArregloEmpleados) {
        this.ArregloEmpleados = ArregloEmpleados;
    }
    
    



    
}
