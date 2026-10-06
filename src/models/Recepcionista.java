import java.util.List;
import java.util.ArrayList;
public class Recepcionista {
    private String nombre;
    private String telefono;
    private List<Dueño> dueños;
    private List<Mascota> mascotas;
    private List<Cita> citas;
    private List<ComprobanteDeAtencion> comprobantes;
    private List<Recordatorio> recordatorios;
    public Recepcionista(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.dueños = new ArrayList<>();
        this.mascotas = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.comprobantes = new ArrayList<>();
        this.recordatorios = new ArrayList<>();
    }
    public void registrar() {
        if (validarDatos()) {
            System.out.println("Recepcionista registrada correctamente");
        } else {
            System.out.println("Debe completar correctamente todos los datos");
        }
    }
    private boolean validarDatos() {
        return validarDatos(nombre, telefono);
    }
    private boolean validarDatos(String nombre, String telefono) {
        if (!validarNombre(nombre)) {
            return false;
        }
        if (!validarTelefono(telefono)) {
            return false;
        }
        return true;
    }
    private boolean validarNombre(String nombre) {
        if (nombre == null || nombre.equals("") || nombre.length() > 50) {
            return false;
        }
        return true;
    }
    private boolean validarTelefono(String telefono) {
        if (telefono == null || telefono.equals("")) {
            return false;
        }
        return true;
    }
    public void actualizar(String nombre, String telefono) {
        if (validarDatos(nombre, telefono)) {
            this.nombre = nombre;
            this.telefono = telefono;
            System.out.println("Recepcionista actualizada correctamente");
        } else {
            System.out.println("Debe completar correctamente todos los datos");
        }
    }
    public void registrarDueño(Dueño dueño) {
        if (dueño == null) {
            System.out.println("No se pudo registrar al dueño");
            return;
        }
        if (existeCarnet(dueño.getCarnetIdentidad())) {
            System.out.println("No se pudo registrar al dueño");
            return;
        }
        dueños.add(dueño);
        System.out.println("Dueño registrado correctamente");
    }
    private boolean existeCarnet(String carnet) {
        for (int i = 0; i < dueños.size(); i++) {
            Dueño dueño = dueños.get(i);

            if (dueño.getCarnetIdentidad().equals(carnet)) {
                return true;
            }
        }
        return false;
    }
    public void registrarMascota(Mascota mascota) {
        if (mascota == null) {
            System.out.println("No se pudo registrar la mascota");
            return;
        }
        if (mascota.getDueño() == null) {
            System.out.println("No se pudo registrar la mascota");
            return;
        }
        if (existeMascota(mascota)) {
            System.out.println("La mascota ya está registrada");
            return;
        }
        mascotas.add(mascota);
        mascota.getDueño().agregarMascota(mascota);
        System.out.println("Mascota registrada correctamente");
    }
    private boolean existeMascota(Mascota mascota) {
        for (int i = 0; i < mascotas.size(); i++) {
            if (mascotas.get(i) == mascota) {
                return true;
            }
        }
        return false;
    }
    public void agendarCita(Cita cita) {
        if (cita == null) {
            System.out.println("No se pudo agendar la cita");
            return;
        }
        if (existeCruceHorario(cita)) {
            System.out.println("Ya existe una cita programada en ese horario");
            return;
        }
        citas.add(cita);
        cita.programar();
        System.out.println("Cita agendada correctamente");
    }
    private boolean existeCruceHorario(Cita nuevaCita) {
        for (int i = 0; i < citas.size(); i++) {
            Cita cita = citas.get(i);
            if (cita.getEstado() != EstadoCita.CANCELADA) {
                boolean mismaFecha = cita.getFecha().mostrarFecha().equals(nuevaCita.getFecha().mostrarFecha());
                boolean mismaHora = cita.getHora().equals(nuevaCita.getHora());
                if (mismaFecha && mismaHora) {
                    return true;
                }
            }
        }
        return false;
    }
    public void cancelarCita(Cita cita) {
        if (cita != null && citas.contains(cita)) {
            cita.cancelar();
        } else {
            System.out.println("No se encontró la cita");
        }
    }
    public void generarComprobante(ComprobanteDeAtencion comprobante) {
        if (comprobante == null) {
            System.out.println("No se pudo generar el comprobante");
            return;
        }
        comprobantes.add(comprobante);
        comprobante.generar();
        System.out.println("Comprobante generado correctamente");
    }
    public void enviarRecordatorio(Recordatorio recordatorio) {
        if (recordatorio == null) {
            System.out.println("No se pudo enviar el recordatorio");
            return;
        }
        recordatorios.add(recordatorio);
        System.out.println("Recordatorio enviado correctamente");
    }
    public Dueño buscarDueñoPorCarnet(String carnet) {
        for (int i = 0; i < dueños.size(); i++) {
            Dueño dueño = dueños.get(i);
            if (dueño.getCarnetIdentidad().equals(carnet)) {
                return dueño;
            }
        }
        return null;
    }
    public Mascota buscarMascotaPorNombre(String nombreMascota) {
        for (int i = 0; i < mascotas.size(); i++) {
            Mascota mascota = mascotas.get(i);
            if (mascota.getNombre().equalsIgnoreCase(nombreMascota)) {
                return mascota;
            }
        }
        return null;
    }
    public void mostrarCitas() {
        if (citas.size() == 0) {
            System.out.println("No existen citas programadas");
            return;
        }
        System.out.println("CITAS REGISTRADAS");
        for (int i = 0; i < citas.size(); i++) {
            Cita cita = citas.get(i);
            System.out.println(
                cita.getFecha().mostrarFecha()
                + " - "
                + cita.getHora()
                + " - "
                + cita.getMascota().getNombre()
                + " - "
                + cita.getEstado()
            );
        }
    }
    public List<Dueño> obtenerDueños() {
        return dueños;
    }
    public List<Mascota> obtenerMascotas() {
        return mascotas;
    }
    public List<Cita> obtenerCitas() {
        return citas;
    }
    public List<ComprobanteDeAtencion> obtenerComprobantes() {
        return comprobantes;
    }
    public List<Recordatorio> obtenerRecordatorios() {
        return recordatorios;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (validarNombre(nombre)) {
            this.nombre = nombre;
        }
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        if (validarTelefono(telefono)) {
            this.telefono = telefono;
        }
    }
}
