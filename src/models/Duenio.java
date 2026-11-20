
import java.util.ArrayList;
import java.util.List;

public class Dueno {

    private String nombre;
    private String CI;
    private int telefono;
    private String direccion;
    private String correo;
    private List<Mascota> mascotas;

    public Dueno() {
        this.mascotas = new ArrayList<>();
    }

    public Dueno(String nombre, String carnetIdentidad,int telefono, String direccion, String correo) {

        this();

        if (!validarDatos(nombre, carnetIdentidad,telefono, direccion, correo)) {
            throw new IllegalArgumentException(
                "Los datos del dueño son inválidos"
            );
        }

        this.nombre = nombre.trim();
        this.CI = carnetIdentidad.trim();
        this.telefono = telefono;
        this.direccion = direccion.trim();
        this.correo = correo.trim();
    }

    private boolean validarNombre(String nombre) {

        if (nombre == null) {
            return false;
        }

        String valor = nombre.trim();

        if (valor.length() < 2 || valor.length() > 25) {
            return false;
        }

        return valor.matches(
            "[\\p{L}]+(?: [\\p{L}]+)*"
        );
    }

    private boolean validarCarnet(String CI) {

        if (CI == null) {
            return false;
        }

        String valor = CI.trim();

        return valor.matches(
            "[0-9]{8}(-[0-9][A-Za-z])?"
        );
    }

    private boolean validarTelefono(int telefono) {

        return telefono >= 10000000
            && telefono <= 99999999;
    }

    private boolean validarDireccion(String direccion) {

        if (direccion == null) {
            return false;
        }

        String valor = direccion.trim();

        if (valor.isEmpty() || valor.length() > 30) {
            return false;
        }

        return valor.matches(
            "[\\p{L}0-9 .,/#°º-]+"
        );
    }

    private boolean validarCorreo(String correo) {

        if (correo == null) {
            return false;
        }

        String valor = correo.trim();

        if (valor.length() > 100) {
            return false;
        }

        return valor.matches(
            "[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*@gmail\\.com"
        );
    }

    private boolean validarDatos() {

        return validarDatos(
            nombre, CI, telefono, direccion, correo
        );
    }

    private boolean validarDatos(String nombre,String carnetIdentidad,int telefono,String direccion,String correo) {
        return validarNombre(nombre)
            && validarCarnet(carnetIdentidad)
            && validarTelefono(telefono)
            && validarDireccion(direccion)
            && validarCorreo(correo);
    }

    public void registrar() {
        if (validarDatos()) {
            System.out.println(
                "Dueño registrado correctamente"
            );
        } else {
            System.out.println(
                "Debe completar correctamente todos los datos"
            );
        }
    }
    public void actualizar(String nombre,String CI,int telefono,String direccion,String correo) {
        if (validarDatos(
                nombre, CI, telefono, direccion, correo)) {

            this.nombre = nombre.trim();
            this.CI = CI.trim();
            this.telefono = telefono;
            this.direccion = direccion.trim();
            this.correo = correo.trim();

            System.out.println(
                "Dueño actualizado correctamente"
            );

        } else {
            System.out.println(
                "Datos inválidos. No se realizó ninguna modificación."
            );
        }
    }

    public void eliminar() {
        if (!mascotas.isEmpty()) {
            System.out.println(
                "El dueño tiene mascotas registradas."
            );
        } else {
            System.out.println(
                "Dueño eliminado correctamente."
            );
        }
    }

    public void agregarMascota(Mascota mascota) {
        if (mascota == null) {
            System.out.println(
                "No se pudo agregar la mascota."
            );
            return;
        }

        for (Mascota actual : mascotas) {
            if (actual == mascota) {
                System.out.println(
                    "La mascota ya está registrada con este dueño."
                );
                return;
            }
        }
        mascotas.add(mascota);
        System.out.println(
            "Mascota agregada al dueño correctamente."
        );
    }
    public void eliminarMascota(Mascota mascota) {
        if (mascotas.remove(mascota)) {
            System.out.println(
                "Mascota eliminada del dueño correctamente."
            );

        } else {
            System.out.println(
                "La mascota no pertenece a este dueño."
            );
        }
    }
    public Mascota buscarMascotaPorNombre(String nombreMascota) {
        if (nombreMascota == null) {
            return null;
        }
        for (Mascota mascota : mascotas) {
            if (mascota.getNombre() != null
                && mascota.getNombre().equalsIgnoreCase(
                    nombreMascota.trim())) {
                return mascota;
            }
        }
        return null;
    }
    public List<Mascota> getMascotas() {
        return mascotas;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {

        if (validarNombre(nombre)) {
            this.nombre = nombre.trim();
        }
    }

    public String getCarnetIdentidad() {
        return CI;
    }

    public void setCarnetIdentidad(String CI) {

        if (validarCarnet(CI)) {
            this.CI = CI.trim();
        }
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {

        if (validarTelefono(telefono)) {
            this.telefono = telefono;
        }
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {

        if (validarDireccion(direccion)) {
            this.direccion = direccion.trim();
        }
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {

        if (validarCorreo(correo)) {
            this.correo = correo.trim();
        }
    }
}

