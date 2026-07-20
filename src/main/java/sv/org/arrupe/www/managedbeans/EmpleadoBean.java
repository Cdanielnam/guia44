package sv.org.arrupe.www.managedbeans;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * ManagedBean que gestiona la planilla de empleados.
 * @author ce449
 */
@Named
@ViewScoped
public class EmpleadoBean implements Serializable {

    private List<Empleado> empleados;
    private Empleado seleccionado;
    private Empleado original;
    private boolean editando;

    @PostConstruct
    public void init() {
        empleados = new ArrayList<>();
        empleados.add(new Empleado("Daniel Sosa", "001", "Desarrollo de Software", 2500.0));
        empleados.add(new Empleado("Jimena Castillo", "002", "Recursos Humanos", 2000.0));
        empleados.add(new Empleado("Celia Valle", "003", "Control de la calidad", 2000.0));
        empleados.add(new Empleado("Susana Castillo", "004", "IT", 2000.0));
        seleccionado = new Empleado();
        editando = false;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public Empleado getSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(Empleado seleccionado) {
        this.seleccionado = seleccionado;
    }

    public boolean isEditando() {
        return editando;
    }

    // Muestra el formulario emergente con una copia de los datos del empleado
    public void editar(Empleado empleado) {
        original = empleado;
        seleccionado = new Empleado(empleado.getNombre(), empleado.getCodigo(),
                empleado.getArea(), empleado.getSueldo());
        editando = true;
    }

    // Aplica los cambios del formulario al empleado de la planilla
    public void actualizar() {
        if (original != null) {
            original.setNombre(seleccionado.getNombre());
            original.setCodigo(seleccionado.getCodigo());
            original.setArea(seleccionado.getArea());
            original.setSueldo(seleccionado.getSueldo());
        }
        editando = false;
        original = null;
    }

    public void cancelar() {
        editando = false;
        original = null;
    }

    public void eliminar(Empleado empleado) {
        empleados.remove(empleado);
        if (empleado == original) {
            editando = false;
            original = null;
        }
    }
}
