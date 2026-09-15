import java.math.BigDecimal;

public class Servicio {
    private String nombre;
    private String descripcion;
    private BigDecimal costoBase;

    public void registrar() {
    }

    public void actualizar() {
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getCostoBase() { return costoBase; }
    public void setCostoBase(BigDecimal costoBase) { this.costoBase = costoBase; }
}
