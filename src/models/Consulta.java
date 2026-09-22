package models;
import java.util.Date;

public class Consulta
{
    private Date fecha;
    private String diagnostico;
    private String tratamiento;
    private String vacunasAplicadas;
    private String observaciones;
    private Veterinario veterinario;
    private boolean registrado;
    public Consulta(Date fecha, String diagnostico, String tratamiento, String vacunasAplicadas, String observaciones, Veterinario veterinario)
    {
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.vacunasAplicadas = vacunasAplicadas;
        this.observaciones = observaciones;
        this.veterinario = veterinario;
    }

    public void registrar()
    {
        registrado = true;
    }


    public void actualizar(Date fecha, String diagnostico, String tratamiento, String vacunasAplicadas, String observaciones, Veterinario veterinario)
    {
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.vacunasAplicadas = vacunasAplicadas;
        this.observaciones = observaciones;
        this.veterinario = veterinario;
    }

 
    public void eliminar()
    {
        registrado = false;
    }

    public boolean isRegistrado() { return registrado; }
    public Date getFecha() { return fecha; }
    public String getDiagnostico() { return diagnostico; }
    public String getTratamiento() { return tratamiento; }
    public String getVacunasAplicadas() { return vacunasAplicadas; }
    public String getObservaciones() { return observaciones; }
    public Veterinario getVeterinario() { return veterinario; }
}
