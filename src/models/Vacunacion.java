public class Vacunacion{
    private String vacuna;
    private Fecha fechaAplicacion;
    private Fecha fechaVencimiento;
    private String observaciones;
    
    public Vacunacion(String vacuna, Fecha fechaAplicacion, Fecha fechaVencimiento, String observaciones){
        this.vacuna = vacuna;
        this.fechaAplicacion = fechaAplicacion;
        this.fechaVencimiento = fechaVencimiento;
        this.observaciones = observaciones;
    }
    public void regitrar(){
        System.out.println("Vacuna "+vacuna+" registrada exitosamente.");
    }
    public void actualizar(String nuevaVacuna, Fecha nuevaFechaAplicaion, Fecha nuevaFechaVencimiento, String nuevasObservaciones){
        this.vacuna = nuevaVacuna;
        this.fechaAplicacion = nuevaFechaAplicaion;
        this.fechaVencimiento = nuevaFechaVencimiento;
        this.observaciones = observaciones;
        System.out.println("Registro de vacuna actualizado.");        
    }
    public String getVacuna(){ return vacuna;}
    public Fecha getFechaAplicacion(){ return fechaAplicacion;}
    public Fecha getFechaVencimiento(){ return fechaVencimiento;}
    public String getObservaciones(){ return observaciones;}
}
