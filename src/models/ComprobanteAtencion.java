import java.util.List;
import java.util.ArrayList;
public class ComprobanteDeAtencion {
    private Consulta consulta;
    private Dueño dueño;
    private List<ServicioRealizado> servicios;
    private double costoTotal;
    public ComprobanteDeAtencion(Consulta consulta, Dueño dueño) {
        this.consulta = consulta;
        this.dueño = dueño;
        this.servicios = new ArrayList<>();
        this.costoTotal = 0;
    }
    public void generar() {
        if (validarDatos()) {
            System.out.println("Comprobante generado correctamente");
        } else {
            System.out.println("Debe completar correctamente todos los datos");
        }
    }
    private boolean validarDatos() {
        return validarDatos(consulta, dueño);
    }
    private boolean validarDatos(Consulta consulta, Dueño dueño) {
        if (!validarConsulta(consulta)) {
            return false;
        }
        if (!validarDueño(dueño)) {
            return false;
        }
        return true;
    }
    private boolean validarConsulta(Consulta consulta) {
        if (consulta == null) {
            return false;
        }
        return true;
    }
    private boolean validarDueño(Dueño dueño) {
        if (dueño == null) {
            return false;
        }
        return true;
    }
    private boolean validarServicio(ServicioRealizado servicio) {
        if (servicio == null) {
            return false;
        }
        return true;
    }
    public void agregarServicio(ServicioRealizado servicio) {
        if (validarServicio(servicio)) {
            servicios.add(servicio);
            calcularCostoTotal();
            System.out.println("Servicio agregado al comprobante");
        } else {
            System.out.println("No se pudo agregar el servicio");
        }
    }
    private void calcularCostoTotal() {
        costoTotal = 0;
        for (int i = 0; i < servicios.size(); i++) {
            costoTotal = costoTotal + servicios.get(i).getCostoBase();
        }
    }
    public void mostrarComprobante() {
        if (validarDatos()) {
            System.out.println("COMPROBANTE DE ATENCION");
            System.out.println("Veterinaria CESAVET");
            System.out.println(
                "Fecha: " +
                consulta.getFecha().mostrarFecha());
            System.out.println(
                "Mascota: " +
                consulta.getMascota().getNombre());
            System.out.println(
                "Dueño: " +
                dueño.getNombre());
            System.out.println(
                "Veterinario: " +
                consulta.getVeterinario().getNombre());
            if (consulta.getDiagnostico() != null) {
                System.out.println(
                    "Diagnóstico: " +
                    consulta.getDiagnostico().getDescripcion()
                );
            }
            if (consulta.getTratamiento() != null) {
                System.out.println(
                    "Tratamiento: " +
                    consulta.getTratamiento().getMedicamentos());
                System.out.println(
                    "Dosis: " +
                    consulta.getTratamiento().getDosis());
                System.out.println(
                    "Duración: " +
                    consulta.getTratamiento().getDuracion());
            }
            System.out.println("Servicios realizados:");
            for (int i = 0; i < servicios.size(); i++) {
                ServicioRealizado servicio = servicios.get(i);
                System.out.println(
                    "- " +
                    servicio.getNombre() +
                    " Bs. " +
                    servicio.getCostoBase());
            }
            System.out.println("TOTAL: Bs. " + costoTotal);
        } else {
            System.out.println("No se puede mostrar el comprobante");
        }
    }
    public Consulta getConsulta() {
        return consulta;
    }
    public void setConsulta(Consulta consulta) {
        if (validarConsulta(consulta)) {
            this.consulta = consulta;
        }
    }
    public Dueño getDueño() {
        return dueño;
    }
    public void setDueño(Dueño dueño) {
        if (validarDueño(dueño)) {
            this.dueño = dueño;
        }
    }
    public double getCostoTotal() {
        return costoTotal;
    }
    public List<ServicioRealizado> obtenerServicios() {
        return servicios;
    }
}
