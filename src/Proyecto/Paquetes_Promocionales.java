
package Proyecto;

public class Paquetes_Promocionales implements cobro
{

    private String nombre;
    private Servicios[] listaServicios;
    private int contadorServicios;
    private double precio;

    public Paquetes_Promocionales(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        listaServicios = new Servicios[5];
        contadorServicios = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getContadorServicios() {
        return contadorServicios;
    }

    public void AgregarServicio(Servicios a) {
        boolean encontrado = false;
        if (contadorServicios < listaServicios.length) {
            for (int i = 0; i < contadorServicios; i++) {
                if (listaServicios[i].getCodigo() == a.getCodigo()) {
                    encontrado = true;
                    break;
                }
            }
            if (encontrado) {
                System.out.println("El servicio ya pertenece al paquete");
            }else {
                listaServicios[contadorServicios] = a;
                contadorServicios++;
                System.out.println("Servicio agregado al paquete");
            }
        } else{
            System.out.println("No hay espacio para mas servicios");
        }

    }

    public Servicios BuscarServicioPaquete(int codigo) {
        for (int i = 0; i < contadorServicios; i++) {
            if (listaServicios[i].getCodigo() == codigo) {
                System.out.println("Servicio encontrado");
                return listaServicios[i];
            }
        }

        System.out.println("Servicio no encontrado");
        return null;
    }

    public void EliminarServicioPaquete(int codigo) {
        boolean encontrado = false;

        for (int i = 0; i < contadorServicios; i++) {
            if (listaServicios[i].getCodigo() == codigo) {
                encontrado = true;

                for (int j = i; j < contadorServicios - 1; j++) {
                    listaServicios[j] = listaServicios[j + 1];
                }

                listaServicios[contadorServicios - 1] = null;
                contadorServicios--;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Servicio eliminado del paquete");
        } else {
            System.out.println("Servicio no encontrado");
        }
    }
    
    public String VerInfo() {
    String cad = "Nombre del paquete: " + nombre + "\nPrecio: S/ " + precio+ "\nServicios incluidos:";
    for (int i = 0; i < contadorServicios; i++) {
        cad = cad + "\n" + listaServicios[i].VerInfo();
    }

    return cad;
}

    @Override
    public double obtenerPrecio()
    {
        return this.precio;
    }
    
    

}
