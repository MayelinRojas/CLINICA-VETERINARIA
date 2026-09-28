public class Recordatorio {
    private String medioEnvio;
    private Fecha fechaEnvio;
    private String mensaje;
    public Recordatorio(String medioEnvio, Fecha fechaEnvio){
        this.medioEnvio = medioEnvio;
        this.fechaEnvio = fechaEnvio;
    }
    public void enviar(String cliente){
        System.out.println("ENVIANDO RECORDATORIO");
        System.out.println("Cliente: " + cliente);
        System.out.println("Medio: " + medioEnvio);
        System.out.println("Fecha: " + fechaEnvio.mostrarFecha());
        System.out.println("Mensaje: " + generarMensaje());
    }
    public String generarMensaje(){
        if(mensaje == null || mensaje.isEmpty()){
            mensaje = "Recordatorio programado para la fecha " + fechaEnvio;
        }
        return mensaje;
    }
    public String getMedioEnvio(){
        return medioEnvio;
    }
    public void setMedioEnvio(String medioEnvio){
        this.medioEnvio = medioEnvio;
    }
    public Fecha getFechaEnvio(){
        return fechaEnvio;
    }
    public void setFechaEnvio(Fecha fechaEnvio){
        this.fechaEnvio = fechaEnvio;
    }
    public String getMensaje(){
        return mensaje;
    }
    public void setMensaje(String mensaje){
        this.mensaje = mensaje;
    }
}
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
