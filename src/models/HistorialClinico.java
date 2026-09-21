import java.util.List;
import java.util.ArrayList;
public class HistorialClinico {
    private String fechaApertura;
    private String observacionesGenerales;
    private List<Consulta> consultas;
    private Mascota mascota;

    public HistorialClinico(String fechaApertura, String observacionesGenerales, Mascota mascota){
        this.fechaApertura = fechaApertura;
        this.observacionesGenerales = observacionesGenerales;
        this.mascota = mascota;
        this.consultas = new ArrayList<>();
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

    public void actualizarObservaciones(String observaciones) {
        if (observaciones != null) {
            this.observacionesGenerales = observaciones;
            System.out.println("Observaciones actualizadas correctamente.");
        } else {
            System.out.println("No se pudieron actualizar las observaciones.");
        }
    }

    public int cantidadConsultas() {
        return consultas.size();
    }

    public List<Consulta> obtenerConsultas() {
        return this.consultas;
    }
    public String getFechaApertura(){ 
        return fechaApertura; 
    }
    public void setFechaApertura(String fechaApertura){ 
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