
package modelo;

import javax.swing.JOptionPane;

public class Medicamento extends Producto{
    private String via;

    public Medicamento(String via, String nombre, String porciones) {
        super(nombre, porciones);
        this.via = via;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }
    
    public void imprimirDatosMedicamento(){
        JOptionPane.showMessageDialog(null, "Datos Medicamento \n"
                + "\n Nombre : "+getNombre()
                + "\n Via de Toma : "+ getVia()
                + "\nPorciones disponibles : "+getPorciones()
                );
    }
}
