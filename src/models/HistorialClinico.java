import java.util.List;
import java.util.ArrayList;
public class HistorialClinico {
    private String fechaApertura;
    private String observacionesGenerales;
    private List<Consulta> consultas;

    public HistorialClinico() {
        this.consultas = new ArrayList<>();
    }
    public HistorialClinico(String fechaApertura, String observacionesGenerales){
        this.fechaApertura = fechaApertura;
        this.observacionesGenerales = observacionesGenerales;
        this.consultas = new ArrayList<>();
    }
    public void agregarConsulta(Consulta consulta) {
        this.consultas.add(consulta);
    }
    public List<Consulta> obtenerConsultas() {
        return this.consultas;
    }
    public String getFechaApertura(){ 
        return fechaApertura; 
    }
    public void setFechaApertura(String fechaApertura){ 
        this.fechaApertura = fechaApertura; 
        }
    public String getObservacionesGenerales(){ 
        return observacionesGenerales; 
    }
    public void setObservacionesGenerales(String observacionesGenerales){ 
        this.observacionesGenerales = observacionesGenerales; 
    }
}