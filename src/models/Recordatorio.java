import java.util.Date;

public class Recordatorio {
    private String medioEnvio;
    private String fechaEnvio;
    private String mensaje;
    private String estado;

    public void enviar() {
    }

    public String generarMensaje() {
        return "";
    }

    // Getters y Setters
    public String getMedioEnvio() { return medioEnvio; }
    public void setMedioEnvio(String medioEnvio) { this.medioEnvio = medioEnvio; }
    public Date getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(String fechaEnvio) { this.fechaEnvio = fechaEnvio; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
