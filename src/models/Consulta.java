public class ConsultaVeterinaria {

    String mascota;
    String fecha;
    String diagnostico;
    String tratamiento;
    String vacuna;

    public ConsultaVeterinaria(
            String mascota,
            String fecha,
            String diagnostico,
            String tratamiento,
            String vacuna) {

        this.mascota = mascota;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.vacuna = vacuna;
    }

    public boolean guardarConsulta() {
        return true;
    }
}
