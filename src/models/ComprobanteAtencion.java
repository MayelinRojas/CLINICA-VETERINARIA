import java.util.List;
import java.util.ArrayList;
public class ComprobanteDeAtencion {
    private Fecha fechaAtencion;
    private Mascota mascota;
    private Dueño dueño;
    private List<ServicioRealizado> servicios;
    private double costoTotal;
    public ComprobanteDeAtencion(Fecha fechaAtencion, Mascota mascota, Dueño dueño){
        this.fechaAtencion = fechaAtencion;
        this.mascota = mascota;
        this.dueño = dueño;
        servicios = new ArrayList<>();
        costoTotal = 0;
    }
    public void agregarServicio(ServicioRealizado servicio){
        if(servicio != null){
            servicios.add(servicio);
            costoTotal = costoTotal + servicio.getCostoBase();
            System.out.println("Servicio agregado al comprobante.");
        }
    }
    public void mostrarComprobante(){
        System.out.println("COMPROBANTE DE ATENCION");
        System.out.println("Fecha: " + fechaAtencion.mostrarFecha());
        System.out.println("Mascota: " + mascota.getNombre());
        System.out.println("Dueño: " + dueño.getNombre());
        System.out.println("Servicios realizados:");
        for(int i = 0; i < servicios.size(); i++){
            ServicioRealizado servicio = servicios.get(i);
            System.out.println("- " + servicio.getNombre() + " Bs. " + servicio.getCostoBase());
        }
        System.out.println("TOTAL: Bs. " + costoTotal);
    }
    public double getCostoTotal(){
        return costoTotal;
    }
    public List<ServicioRealizado> obtenerServicios(){
        return servicios;
    }
}
