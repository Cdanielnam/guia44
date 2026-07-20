package sv.org.arrupe.www.managedbeans;

import java.io.Serializable;

/**
 * Clase que define la gestion de un empleado de la planilla.
 * @author ce449
 */
public class Empleado implements Serializable {

    private String nombre;
    private String codigo;
    private String area;
    private double sueldo;

    public Empleado() {
    }

    public Empleado(String nombre, String codigo, String area, double sueldo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.area = area;
        this.sueldo = sueldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}
