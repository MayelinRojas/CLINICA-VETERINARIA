
import java.util.List;
import java.util.ArrayList;

public class Veterinario {

    private String nombre;
    private String CI;
    private String telefono;
    private String especialidad;
    private String direccion;
    private String correo;

    private boolean registrado;
    private boolean disponible = true;

    private List<HistorialClinico> historiales;

    public Veterinario(String nombre, String especialidad) {

        if (!validarNombre(nombre) ||
            !validarEspecialidad(especialidad)) {
            throw new IllegalArgumentException(
                "Nombre o especialidad inválidos"
            );
        }

        this.nombre = nombre.trim();
        this.especialidad = especialidad.trim();

        this.CI = "";
        this.telefono = "";
        this.direccion = "";
        this.correo = "";

        this.historiales = new ArrayList<>();
        this.registrado = false;
    }

    public Veterinario(String nombre, String CI,
                       String telefono, String especialidad,
                       String direccion, String correo) {

        if (!validarDatos(nombre, CI, telefono,
                          especialidad, direccion, correo)) {
            throw new IllegalArgumentException(
                "Los datos del veterinario son inválidos"
            );
        }

        this.nombre = nombre.trim();
        this.CI = CI.trim();
        this.telefono = telefono.trim();
        this.especialidad = especialidad.trim();
        this.direccion = direccion.trim();
        this.correo = correo.trim();

        this.historiales = new ArrayList<>();
        this.registrado = false;
    }

    private boolean validarNombre(String nombre) {

        if (nombre == null) {
            return false;
        }

        String valor = nombre.trim();

        return valor.length() >= 2
            && valor.length() <= 25
            && valor.matches("[\\p{L}]+(?: [\\p{L}]+)*");
    }

    private boolean validarCI(String CI) {

        if (CI == null) {
            return false;
        }

        return CI.trim().matches(
            "[0-9]{8}(-[0-9][A-Za-z])?"
        );
    }

    private boolean validarTelefono(String telefono) {

        if (telefono == null) {
            return false;
        }

        return telefono.matches("[1-9][0-9]{7}");
    }

    private boolean validarEspecialidad(String especialidad) {

        if (especialidad == null) {
            return false;
        }

        String valor = especialidad.trim();

        return valor.length() >= 2
            && valor.length() <= 25
            && valor.matches("[\\p{L}]+(?: [\\p{L}]+)*");
    }

    private boolean validarDireccion(String direccion) {

        if (direccion == null) {
            return false;
        }

        String valor = direccion.trim();

        return !valor.isEmpty()
            && valor.length() <= 30
            && valor.matches("[\\p{L}0-9 .,/#°º-]+");
    }

    private boolean validarCorreo(String correo) {

        if (correo == null) {
            return false;
        }

        String valor = correo.trim();

        return valor.length() <= 100
            && valor.matches(
                "[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*@gmail\\.com"
            );
    }

    private boolean validarDatos(String nombre, String CI,
                                 String telefono, String especialidad,
                                 String direccion, String correo) {

        return validarNombre(nombre)
            && validarCI(CI)
            && validarTelefono(telefono)
            && validarEspecialidad(especialidad)
            && validarDireccion(direccion)
            && validarCorreo(correo);
    }

    private boolean validarDatos() {

        return validarDatos(
            nombre, CI, telefono,
            especialidad, direccion, correo
        );
    }

    public void registrar() {

        if (validarDatos()) {

            registrado = true;

            System.out.println(
                "Veterinario registrado correctamente"
            );

        } else {

            System.out.println(
                "Debe completar correctamente todos los datos"
            );
        }
    }

    public void actualizar(String nombre, String especialidad) {

        if (validarNombre(nombre)
                && validarEspecialidad(especialidad)) {

            this.nombre = nombre.trim();
            this.especialidad = especialidad.trim();

            System.out.println(
                "Veterinario actualizado correctamente"
            );

        } else {

            System.out.println(
                "Datos inválidos. No se realizaron modificaciones."
            );
        }
    }

    public void actualizarCompleto(String nombre, String CI,
                                   String telefono, String especialidad,
                                   String direccion, String correo) {

        if (validarDatos(nombre, CI, telefono,
                         especialidad, direccion, correo)) {

            this.nombre = nombre.trim();
            this.CI = CI.trim();
            this.telefono = telefono.trim();
            this.especialidad = especialidad.trim();
            this.direccion = direccion.trim();
            this.correo = correo.trim();

            System.out.println(
                "Veterinario actualizado correctamente"
            );

        } else {

            System.out.println(
                "Datos inválidos. No se realizaron modificaciones."
            );
        }
    }

    public void crearHistorial(HistorialClinico historial) {

        if (historial == null) {

            System.out.println(
                "No se pudo crear el historial"
            );
            return;
        }

        for (HistorialClinico actual : historiales) {

            if (actual == historial) {

                System.out.println(
                    "El historial ya está registrado"
                );
                return;
            }
        }

        historiales.add(historial);

        System.out.println(
            "Historial clínico creado correctamente"
        );
    }

    public void actualizarHistorial(HistorialClinico historial) {

        if (historial == null) {

            System.out.println(
                "No se pudo actualizar el historial"
            );
            return;
        }

        for (HistorialClinico actual : historiales) {

            if (actual == historial) {

                System.out.println(
                    "Historial actualizado correctamente"
                );
                return;
            }
        }

        System.out.println(
            "El historial no pertenece al veterinario"
        );
    }

    public List<HistorialClinico> obtenerHistoriales() {
        return historiales;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (validarNombre(nombre)) {
            this.nombre = nombre.trim();
        }
    }

    public String getCI() {
        return CI;
    }

    public void setCI(String CI) {

        if (validarCI(CI)) {
            this.CI = CI.trim();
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

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {

        if (validarEspecialidad(especialidad)) {
            this.especialidad = especialidad.trim();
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

    public boolean getRegistrado() {
        return registrado;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}

