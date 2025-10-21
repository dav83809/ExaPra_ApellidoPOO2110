
package modelo;

import javax.swing.JOptionPane;


public class Suero extends Producto{
    private String modelo;

    public Suero(String modelo, String nombre, String porciones) {
        super(nombre, porciones);
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public void imprimirDatosSuero(){
        JOptionPane.showMessageDialog(null, "Datos Suero : \n"
                + "\n Nombre : "+getNombre()
                + "\n Modelo : "+getModelo()
                + "\n Porciones disponibles : "+getPorciones()
        );
    }
    
    
    
}
