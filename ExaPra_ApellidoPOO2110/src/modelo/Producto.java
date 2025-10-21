
package modelo;

public class Producto {
    private String nombre;
    private String porciones;

    public Producto(String nombre, String porciones) {
        this.nombre = nombre;
        this.porciones = porciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPorciones() {
        return porciones;
    }

    public void setPorciones(String porciones) {
        this.porciones = porciones;
    }
    
    
    
    
}
