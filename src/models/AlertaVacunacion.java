package models;

public class AlertaVacunacion {
    private Fecha fechaVencimiento;
    private int diasRestantes;
    private EstadoAlerta estado;

    public int calcularDiasRestantes(Fecha hoy) {
        diasRestantes = fechaVencimiento.calcularDiasHasta(hoy);
        return diasRestantes;
    }

    public boolean estaProximaAVencer() {
        boolean estadoVencido = false;
        if(diasRestantes > 30){
            estado = EstadoAlerta.AL_DIA;
        }else{
            if(diasRestantes > 0){
                estado = EstadoAlerta.PROXIMA_A_VENCER;
                estadoVencido = true;
            }else{
                estado = EstadoAlerta.VENCIDA;
            }
            
        return estadoVencido;
    }

    
    public String getFechaVencimiento() { 
        return fechaVencimiento; 
    }
        
    public void setFechaVencimiento(String fechaVencimiento) { 
        this.fechaVencimiento = fechaVencimiento;
    }
    
    public int getDiasRestantes() { 
        return diasRestantes;
    }
    
    public void setDiasRestantes(int diasRestantes) { 
        this.diasRestantes = diasRestantes; 
    }
    
    public EstadoAlerta getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoAlerta estado) {
        this.estado = estado; 
    }
    
}
