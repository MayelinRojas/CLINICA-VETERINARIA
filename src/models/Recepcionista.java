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
    public Recepcionista(String nombre, String telefono){
        this.nombre = nombre;
        this.telefono = telefono;

        dueños = new ArrayList<>();
        mascotas = new ArrayList<>();
        citas = new ArrayList<>();
        comprobantes = new ArrayList<>();
        recordatorios = new ArrayList<>();
    }
    public void registrarDueño(Dueño dueño){
        if(dueño != null){
            dueños.add(dueño);
            System.out.println("Dueño registrado correctamente.");
        }
    }
    public void registrarMascota(Mascota mascota){
        if(mascota != null){
            mascotas.add(mascota);
            System.out.println("Mascota registrada correctamente.");
        }
    }
    public void agendarCita(Cita cita){
        if(cita != null){
            citas.add(cita);
            System.out.println("Cita agendada correctamente.");
        }
    }
    public void generarComprobante(ComprobanteDeAtencion comprobante){
        if(comprobante != null){
            comprobantes.add(comprobante);
            System.out.println("Comprobante generado correctamente.");
        }
    }
    public void enviarRecordatorio(Recordatorio recordatorio){
        if(recordatorio != null){
            recordatorios.add(recordatorio);
            System.out.println("Recordatorio enviado al dueño.");
        }
    }
    public List<Cita> obtenerCitas(){
        return citas;
    }
    public List<Mascota> obtenerMascotas(){
        return mascotas;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
}
