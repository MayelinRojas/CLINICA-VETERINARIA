public class Diagnostico {
    private String descripcion;
    private String observaciones;
    public Diagnostico(String descripcion, String observaciones) {
        this.descripcion = descripcion;
        this.observaciones = observaciones;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public String getObservaciones() {
        return observaciones;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
