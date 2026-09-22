public class Vacunacion {
    private String vacuna;
    private Fecha fechaAplicacion;
    private Fecha fechaVencimiento;
    private String observaciones;

    public Vacunacion(String vacuna, Fecha fechaAplicacion, Fecha fechaVencimiento, String observaciones) {
        this.vacuna = vacuna;
        this.fechaAplicacion = fechaAplicacion;
        this.fechaVencimiento = fechaVencimiento;
        this.observaciones = observaciones;
    }

    public void registrar() {
        System.out.println("Vacuna " + vacuna + " registrada exitosamente.");
    }

    public void actualizar(String nuevaVacuna, Fecha nuevaFechaAplicacion, Fecha nuevaFechaVencimiento, String nuevasObservaciones) {
        this.vacuna = nuevaVacuna;
        this.fechaAplicacion = nuevaFechaAplicacion;
        this.fechaVencimiento = nuevaFechaVencimiento;
        this.observaciones = nuevasObservaciones;
        System.out.println("Registro de vacuna actualizado.");
    }

    // Métodos Getters
    public String getVacuna() { 
        return vacuna; 
    }

    public Fecha getFechaAplicacion() { 
        return fechaAplicacion; 
    }

    public Fecha getFechaVencimiento() { 
        return fechaVencimiento; 
    }

    public String getObservaciones() { 
        return observaciones; 
    }

    // Métodos Setters
    public void setVacuna(String vacuna) { 
        this.vacuna = vacuna; 
    }

    public void setFechaAplicacion(Fecha fechaAplicacion) { 
        this.fechaAplicacion = fechaAplicacion; 
    }

    public void setFechaVencimiento(Fecha fechaVencimiento) { 
        this.fechaVencimiento = fechaVencimiento; 
    }

    public void setObservaciones(String observaciones) { 
        this.observaciones = observaciones; 
    }
}
