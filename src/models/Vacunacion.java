public class Vacunacion{
    private String vacuna;
    private String fechaAplicacion;
    private String fechaVencimiento;
    private String observaciones;
    
    public Vacunacion(String vacuna, String fechaAplicacion, String fechaVencimiento, String observaciones){
        this.vacuna = vacuna;
        this.fechaAplicacion = fechaAplicacion;
        this.fechaVencimiento = fechaVencimiento;
        this.observaciones = observaciones;
    }
    public void regitrar(){
        System.out.println("Vacuna "+vacuna+" registrada exitosamente.");
    }
    public void actualizar(String nuevaVacuna, String nuevaFechaAplicaion, String nuevaFechaVencimiento, String nuevasObservaciones){
        this.vacuna = nuevaVacuna;
        this.fechaAplicacion = nuevaFechaAplicaion;
        this.fechaVencimiento = nuevaFechaVencimiento;
        this.observaciones = observaciones;
        System.out.println("Registro de vacuna actualizado.");        
    }
    public String getVacuna(){ return vacuna;}
    public String getFechaAplicacion(){ return fechaAplicacion;}
    public String getFechaVencimiento(){ return fechaVencimiento;}
    public String getObservaciones(){ return observaciones;}
}
