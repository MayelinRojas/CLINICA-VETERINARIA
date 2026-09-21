
public class ComprobanteDeAtencion {
    private Fecha fechaAtencion;
    private Mascota mascota;
    private Duenio duenio;
    private Servicio servicio;
    private double costoTotal;

    public ComprobanteDeAtencion(Fecha fechaAtencion, Mascota mascota, Duenio duenio, Servicio servicio) {
        this.fechaAtencion = fechaAtencion;
        this.mascota = mascota;
        this.duenio = duenio;
        this.servicio = servicio;
        this.costoTotal = servicio.getCostoBase();
    }

    public void mostrarComprobante() {
        System.out.println("=================================");
        System.out.println("📄 COMPROBANTE DE ATENCIÓN");
        System.out.println("Fecha: " + fechaAtencion.mostrarFecha());
        System.out.println("Mascota: " + mascota.getNombre() + " (" + mascota.getEspecie() + ")");
        System.out.println("Dueño: " + duenio.getNombre());
        System.out.println("Servicio: " + servicio.getNombre());
        System.out.println("Descripción: " + servicio.getDescripcion());
        System.out.println("Costo total: Bs. " + costoTotal);
        System.out.println("=================================");
    }

    public double getCostoTotal() {  
        return costoTotal;
    }
}
