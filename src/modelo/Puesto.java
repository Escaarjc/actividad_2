/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author escar

 */
public class Puesto {
    Conexion cn;
    private int id;
    private String puesto;

    public Puesto() {
    }

    public Puesto(int id, String puesto) {
        this.id = id;
        this.puesto = puesto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    public DefaultComboBoxModel leer(){
        DefaultComboBoxModel combo = new DefaultComboBoxModel();
        try{
            cn = new Conexion();
            cn.abrir_conexion();
            String query = "select id_puesto as id,puesto from puestos;";
            ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
            combo.addElement("0) Elija Puesto");
            while(consulta.next()){
                combo.addElement(consulta.getString("id") +") " + consulta.getString("puesto"));
            }
            cn.cerrar_conexion();
        } catch(SQLException ex){
         System.out.println("Error: " + ex.getMessage());
        }
        return combo;
    
    }
}
