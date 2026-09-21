

public class AlertaVacunacion {
    private Fecha fechaVencimiento;
    private int diasRestantes;
    private EstadoAlerta estado;

    public int calcularDiasRestantes(Fecha hoy) {
        diasRestantes = fechaVencimiento.diferenciaDias(hoy);
        return diasRestantes;
    }

    public boolean estaProximaAVencer() {
        booolean estadoVencido = false:
            if(estado.get()){
               
            }
            
        return estadoVencido;
    }

    
    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public int getDiasRestantes() { return diasRestantes; }
    public void setDiasRestantes(int diasRestantes) { this.diasRestantes = diasRestantes; }
    public EstadoAlerta getEstado() { return estado; }
    public void setEstado(EstadoAlerta estado) { this.estado = estado; }
}
