package models;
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
        if (nombre == null || nombre.equals("")) {
            System.out.println("No se pudo registrar: falta el nombre.");
        } else if (carnetIdentidad == null || carnetIdentidad.equals("")) {
            System.out.println("No se pudo registrar: falta el carnet.");
        } else {
            System.out.println("Dueño registrado correctamente.");
        }
    }
    public void actualizar(String nombre, String carnetIdentidad, String telefono, String direccion, String correo) {
        if (nombre == null || nombre.equals("")) {
            System.out.println("No se pudo actualizar: falta el nombre.");
        } else if (carnetIdentidad == null || carnetIdentidad.equals("")) {
            System.out.println("No se pudo actualizar: falta el carnet.");
        } else {
            this.nombre = nombre;
            this.carnetIdentidad = carnetIdentidad;
            this.telefono = telefono;
            this.direccion = direccion;
            this.correo = correo;
            System.out.println("Dueño actualizado correctamente.");
        }
    }

    public void eliminar() {
        if (mascotas.size() > 0) {
            System.out.println(
                    "No se puede eliminar al dueño porque tiene mascotas registradas."
            );
        } else {
            System.out.println("Dueño eliminado correctamente.");
        }
    }
    public void agregarMascota(Mascota mascota) {
        if (mascota == null) {
            System.out.println("No se pudo agregar la mascota.");
        } else {
            boolean existe = false;
            for (int i = 0; i < mascotas.size(); i++) {
                if (mascotas.get(i) == mascota) {
                    existe = true;
                }
            }
            if (existe == true) {
                System.out.println("La mascota ya está registrada con este dueño.");
            } else {
                mascotas.add(mascota);
                System.out.println("Mascota agregada al dueño correctamente.");
            }
        }
    }
    public void eliminarMascota(Mascota mascota) {
        boolean encontrada = false;
        for (int i = 0; i < mascotas.size(); i++) {
            if (mascotas.get(i) == mascota) {
                mascotas.remove(i);
                encontrada = true;
                break;
            }
        }
        if (encontrada == true) {
            System.out.println("Mascota eliminada del dueño correctamente.");
        } else {
            System.out.println("La mascota no pertenece a este dueño.");
        }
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

    public List<Mascota> getMascotas() {
        return mascotas;
    }
    public String getNombre(){ 
        return nombre; 
    }
    public void setNombre(String nombre){ 
        if (nombre != null && !nombre.equals("")) {
            this.nombre = nombre;
            System.out.println("Nombre del dueño actualizado.");
        } else {
            System.out.println("El nombre no puede estar vacío.");
        } 
    }
    public String getCarnetIdentidad(){ 
        return carnetIdentidad; 
    }
    public void setCarnetIdentidad(String carnetIdentidad){ 
        if (carnetIdentidad != null && !carnetIdentidad.equals("")) {
            this.carnetIdentidad = carnetIdentidad;
            System.out.println("Carnet actualizado.");
        } else {
            System.out.println("El carnet no puede estar vacío.");
        } 
    }

    public String getTelefono(){ 
        return telefono; 
    }

    public void setTelefono(String telefono){ 
        this.telefono = telefono;
        System.out.println("Teléfono actualizado.");
    }
    
    public String getDireccion(){ 
        return direccion; 
    }

    public void setDireccion(String direccion){ 
        this.direccion = direccion;
        System.out.println("Dirección actualizada."); 
    }

    public String getCorreo(){ 
        return correo; 
    }

    public void setCorreo(String correo){ 
        this.correo = correo;
        System.out.println("Correo actualizado."); 
    }
}
