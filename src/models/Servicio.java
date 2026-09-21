
public class Servicio {
    private String nombre;
    private String descripcion;
    private double costoBase;

    public Servicio(String nombre, String descripcion, double costoBase) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.costoBase = costoBase; 
    }

    public void registrar() {

        System.out.println("Servicio '" + nombre + "' registrado exitosamente.");
        System.out.println("Descripción: " + descripcion);
        System.out.println("Costo base: " + costoBase);
        
    }

    public void actualizar() {

        this.nombre = nuevoNombre;
        this.descripcion = nuevaDescripcion;
        this.costoBase = nuevoCostoBase;
        System.out.println("Servicio actualizado: " + nombre + " - " + descripcion + " - Costo: " + costoBase);
        
    }

    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) { 
        this.descripcion = descripcion;
    }
    
    public double getCostoBase() { 
        return costoBase; 
    }
    
    public void setCostoBase(double costoBase) { 
        this.costoBase = costoBase; 
    }
}
