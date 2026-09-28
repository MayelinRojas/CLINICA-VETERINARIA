public class Vacuna {
    private String nombreVacuna;
    private Fecha fechaAplicacion;
    private Fecha fechaProxAplicacion;
    private EstadoAlerta estado;
    public Vacuna(String nombreVacuna, Fecha fechaAplicacion, Fecha fechaProxAplicacion) {
        this.nombreVacuna = nombreVacuna;
        this.fechaAplicacion = fechaAplicacion;
        this.fechaProxAplicacion = fechaProxAplicacion;
        this.estado = EstadoAlerta.AL_DIA;
    }
    public void verificarEstado() {
        if(fechaProxAplicacion.igualOtraFecha(fechaAplicacion)){
            estado = EstadoAlerta.PENDIENTE;
        }else{
            estado = EstadoAlerta.AL_DIA;
        }
    }
    public String getNombreVacuna() {
        return nombreVacuna;
    }
    public void setNombreVacuna(String nombreVacuna) {
        this.nombreVacuna = nombreVacuna;
    }
    public Fecha getFechaAplicacion() {
        return fechaAplicacion;
    }
    public void setFechaAplicacion(Fecha fechaAplicacion) {
        this.fechaAplicacion = fechaAplicacion;
    }
    public Fecha getProxAplicacion() {
        return fechaProxAplicacion;
    }
    public void setProxAplicacion(Fecha fechaProxAplicacion) {
        this.fechaProxAplicacion = fechaProxAplicacion;
    }
    public EstadoAlerta getEstado() {
        return estado;
    }
    public void setEstado(EstadoAlerta estado) {
        this.estado = estado;
    }
}
