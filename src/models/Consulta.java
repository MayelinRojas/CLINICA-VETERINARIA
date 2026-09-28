public class Consulta {
    private Fecha fecha;
    private Veterinario veterinario;
    private Mascota mascota;
    private Diagnostico diagnostico;
    private Tratamiento tratamiento;
    private boolean registrado;
    public Consulta(Fecha fecha,Veterinario veterinario,Mascota mascota) {
        this.fecha = fecha;
        this.veterinario = veterinario;
        this.mascota = mascota;
        registrado = false;
    }
    public void registrar() {
        registrado = true;
    }
    public void agregarDiagnostico(Diagnostico diagnostico) {
        if(diagnostico != null) {
            this.diagnostico = diagnostico;
            System.out.println("Diagnóstico registrado correctamente.");
        }
    }
    public void agregarTratamiento(Tratamiento tratamiento) {
        if(tratamiento != null) {
            this.tratamiento = tratamiento;
            System.out.println("Tratamiento registrado correctamente.");
        }
    }
    public void eliminar() {
        registrado = false;
    }
    public boolean isRegistrado() {
        return registrado;
    }
    public Fecha getFecha() {
        return fecha;
    }
    public Veterinario getVeterinario() {
        return veterinario;
    }
    public Mascota getMascota() {
        return mascota;
    }
    public Diagnostico getDiagnostico() {
        return diagnostico;
    }
    public Tratamiento getTratamiento() {
        return tratamiento;
    }
    public void setMascota(Mascota mascota) {
        if(mascota != null) {
            this.mascota = mascota;
        }
    }
    public void setVeterinario(Veterinario veterinario) {
        if(veterinario != null) {
            this.veterinario = veterinario;
        }
    }
}
