import java.util.List;
import java.util.ArrayList;

public class Duenio {
    private String nombre;
    private String carnetIdentidad;
    private String telefono;
    private String direccion;
    private String correo;
    private List<Mascota> mascotas;

    public Duenio() {
        this.mascotas = new ArrayList<>();
    }

    public Duenio(String nombre, String carnetIdentidad, String telefono, String direccion, String correo) {
        this.nombre = nombre;
        this.carnetIdentidad = carnetIdentidad;
        this.telefono = telefono;
        this.direccion = direccion;
        this.correo = correo;
        this.mascotas = new ArrayList<>();
    }
    public void registrar() {
    }
    public void actualizar() {
    }
    public void eliminar() {
    }
    public void agregarMascota(Mascota mascota) {
        this.mascotas.add(mascota);
    }
    public List<Mascota> getMascotas() {
        return mascotas;
    }
    public String getNombre(){ 
        return nombre; 
    }
    public void setNombre(String nombre){ 
        this.nombre = nombre; 
    }
    public String getCarnetIdentidad(){ 
        return carnetIdentidad; 
    }
    public void setCarnetIdentidad(String carnetIdentidad){ 
        this.carnetIdentidad = carnetIdentidad; 
    }
    public String getTelefono(){ 
        return telefono; 
    }
    public void setTelefono(String telefono){ 
        this.telefono = telefono; 
    }
    public String getDireccion(){ 
        return direccion; 
    }
    public void setDireccion(String direccion){ 
        this.direccion = direccion; 
    }
    public String getCorreo(){ 
        return correo; 
    }
    public void setCorreo(String correo){ 
        this.correo = correo; 
    }
}