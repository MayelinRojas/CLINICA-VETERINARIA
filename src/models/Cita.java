package models;

public class Cita{
    private String fecha;
    private String hora;
    private String motivo;
    private EstadoCita estado;
    
    public Cita(String fecha, String hora, String motivo){
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = EstadoCita.PROGRAMADA;
    }
    public void programar(){
        this.estado = EstadoCita.PROGRAMADA;
        System.out.println("Cita programada exitosamente para el "+fecha+ "a las "+hora);
    }
    public void cancelar(){
        this.estado = EstadoCita.CANCELADA;
        System.out.println("La cita ha sido cancelada.");
    }
    public void cambiarEstado(EstadoCita nuevoEstado){
        this.estado = nuevoEstado;
        System.out.println("El estado de la cita ha sido cambiado a: "+nuevoEstado);
    }
    public String getFecha(){
        return fecha;
    }
    public void setFecha(String fecha){
        this.fecha = fecha;
    }
    public String getHora(){
        return hora;
    }
    public void setHora(String hora){
        this. hora = hora;
    }
    public String getMotivo(){
        return motivo;
    }
    public void setMotivo(String motivo){
        this.motivo = motivo;
    }
    public EstadoCita getEstado(){
        return estado;
    }
}
