import java.util.List;
import java.util.ArrayList;
public class Veterinario
{
    private String nombre;
    private String especialidad;
    private boolean registrado; 
    private List<HistorialClinico> historiales;
    public Veterinario(String nombre, String especialidad)
    {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.historiales = new ArrayList<>();
    }
    public void crearHistorial(HistorialClinico historial){
        if(historial == null){
            System.out.println("No se pudo crear el historial.");
        }else{
            historiales.add(historial);
            System.out.println("Historial clínico creado correctamente.");
        }
    }
    public void actualizarHistorial(HistorialClinico historial){
        if(historiales.contains(historial)){
            System.out.println("Historial actualizado correctamente.");
        }else{
            System.out.println("El historial no pertenece al veterinario.");
        }
    }
    public List<HistorialClinico> obtenerHistoriales(){
        return historiales;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getEspecialidad(){
        return especialidad;
    }
    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }
}
