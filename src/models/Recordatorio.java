import java.util.scanner;

public class Recordatorio {
    private String medioEnvio;
    private Fecha fechaEnvio;
    private String mensaje;
    private String estado;

    public void enviar(String cliente ) {
        System.out.println("=================================");
        System.out.println("📩 Enviando recordatorio al cliente: " + cliente);
        System.out.println("Medio: " + medioEnvio);
        System.out.println("Fecha: " + fechaEnvio.mostrarFecha());
        System.out.println("Mensaje: " + mensaje);
        System.out.println("=================================");
        estado = "Enviado"; 
    }

    public String generarMensaje() {
       if (mensaje == null || mensaje.isEmpty()) {
            mensaje = "Recordatorio programado para la fecha " + fechaEnvio;
        }
       return mensaje;
    }


    public String getMedioEnvio() { 
        return medioEnvio; 
    }
    
    public void setMedioEnvio(String medioEnvio) {
        this.medioEnvio = medioEnvio;
    }
    
    public Fecha getFechaEnvio() {
        return fechaEnvio; 
    }
    
    public void setFechaEnvio(Fecha fechaEnvio) { 
        this.fechaEnvio = fechaEnvio;
    }
    
    public String getMensaje() {
        return mensaje; 
    }
    
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje; 
    }
    
    public String getEstado() { 
        return estado; 
    }
    
    public void setEstado(String estado) { 
        this.estado = estado; 
    }
}
