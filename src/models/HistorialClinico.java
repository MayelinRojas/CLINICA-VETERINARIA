import java.util.List;
import java.util.ArrayList;
public class HistorialClinico {
    private Fecha fechaApertura;
    private String observacionesGenerales;
    
    private List<Consulta> consultas;
    private List<Vacuna> vacunas;
    private Mascota mascota;
    public HistorialClinico(Fecha fechaApertura, String observacionesGenerales, Mascota mascota){
        this.fechaApertura = fechaApertura;
        this.observacionesGenerales = observacionesGenerales;
        this.mascota = mascota;
        
        consultas = new ArrayList<>();
        vacunas = new ArrayList<>();
    }
    public void agregarVacuna(Vacuna vacuna){
        if(vacuna == null){
            System.out.println("No se pudo agregar la vacuna.");
        }else{
            vacunas.add(vacuna);
            observacionesGenerales = "Aplicación de vacuna: " + vacuna.getNombreVacuna();
            System.out.println("Vacuna registrada correctamente.");
        }
    }
    public List<Vacuna> obtenerVacunas(){
        return vacunas;
    }
    public void agregarConsulta(Consulta consulta) {
        if (consulta == null) {
            System.out.println("No se pudo agregar la consulta.");
        } else {
            boolean existe = false;
            for (int i = 0; i < consultas.size(); i++) {
                if (consultas.get(i) == consulta) {
                    existe = true;
                }
            }
            if (existe == true) {
                System.out.println("La consulta ya está registrada.");
            } else {
                consultas.add(consulta); 
                System.out.println("Consulta agregada correctamente.");
            }
        }
    }
    public void eliminarConsulta(Consulta consulta) {
        boolean encontrada = false;
        for (int i = 0; i < consultas.size(); i++) {
            if (consultas.get(i) == consulta) {
                consultas.remove(i);
                encontrada = true;
                break;
            }
        }
        if (encontrada == true) {
            System.out.println("Consulta eliminada correctamente.");
        } else {
            System.out.println("No se encontró la consulta.");
        }
    }
    public int cantidadConsultas() {
        return consultas.size();
    }
    public List<Consulta> obtenerConsultas() {
        return consultas;
    }
    public Fecha getFechaApertura(){ 
        return fechaApertura; 
    }
    public void setFechaApertura(Fecha fechaApertura){ 
        this.fechaApertura = fechaApertura;
        System.out.println("Fecha de apertura actualizada.");
    }    
    public String getObservacionesGenerales(){ 
        return observacionesGenerales; 
    }
    public void setObservacionesGenerales(String observacionesGenerales){ 
        this.observacionesGenerales = observacionesGenerales; 
        System.out.println("Observaciones actualizadas.");
    }
    public Mascota getMascota() {
        return mascota;
    }
    public void setMascota(Mascota mascota) {
        if (mascota != null) {
            this.mascota = mascota;
            System.out.println("Mascota del historial actualizada.");
        }
    }
}
