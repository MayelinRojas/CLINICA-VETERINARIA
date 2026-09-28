public class Tratamiento {
    private String medicamentos;
    private String dosis;
    private String duracion;
    private String indicaciones;
    public Tratamiento(String medicamentos,String dosis,String duracion,String indicaciones) {
        this.medicamentos = medicamentos;
        this.dosis = dosis;
        this.duracion = duracion;
        this.indicaciones = indicaciones;
    }
    public String getMedicamentos() {
        return medicamentos;
    }
    public String getDosis() {
        return dosis;
    }
    public String getDuracion() {
        return duracion;
    }
    public String getIndicaciones() {
        return indicaciones;
    }
    public void setMedicamentos(String medicamentos) {
        this.medicamentos = medicamentos;
    }
    public void setDosis(String dosis) {
        this.dosis = dosis;
    }
    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }
    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }
}
