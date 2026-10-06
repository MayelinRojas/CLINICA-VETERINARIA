public class Recordatorio {
    private String medioEnvio;
    private String mensaje;
    private Fecha fechaEnvio;
    private Dueño dueño;
    private Recepcionista recepcionista;
    private Mascota mascota;
    public Recordatorio(String medioEnvio, Fecha fechaEnvio, Dueño dueño, Recepcionista recepcionista, Mascota mascota) {
        this.medioEnvio = medioEnvio;
        this.fechaEnvio = fechaEnvio;
        this.dueño = dueño;
        this.recepcionista = recepcionista;
        this.mascota = mascota;
    }
    public void registrar() {
        if (validarDatos()) {
            System.out.println("Recordatorio registrado correctamente");
        } else {
            System.out.println("Debe completar correctamente todos los datos");
        }
    }
    private boolean validarDatos() {
        return validarDatos(medioEnvio, fechaEnvio, dueño, recepcionista, mascota);
    }
    private boolean validarDatos(String medioEnvio, Fecha fechaEnvio, Dueño dueño, Recepcionista recepcionista, Mascota mascota) {
        if (!validarMedioEnvio(medioEnvio)) {
            return false;
        }
        if (!validarFechaEnvio(fechaEnvio)) {
            return false;
        }
        if (!validarDueño(dueño)) {
            return false;
        }
        if (!validarRecepcionista(recepcionista)) {
            return false;
        }
        if (!validarMascota(mascota)) {
            return false;
        }
        return true;
    }
    private boolean validarMedioEnvio(String medioEnvio) {
        if (medioEnvio == null || medioEnvio.equals("")) {
            return false;
        }
        return true;
    }
    private boolean validarFechaEnvio(Fecha fechaEnvio) {
        if (fechaEnvio == null) {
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
    private boolean validarRecepcionista(Recepcionista recepcionista) {
        if (recepcionista == null) {
            return false;
        }
        return true;
    }
    private boolean validarMensaje(String mensaje) {
        if (mensaje == null || mensaje.equals("")) {
            return false;
        }
        return true;
    }
    private boolean validarMascota(Mascota mascota) {
        if (mascota == null) {
            return false;
        }
        return true;
    }
    public void actualizar(String medioEnvio, Fecha fechaEnvio, Dueño dueño, Recepcionista recepcionista,Mascota mascota) {
        if (validarDatos(medioEnvio, fechaEnvio, dueño, recepcionista, mascota)) {
            this.medioEnvio = medioEnvio;
            this.fechaEnvio = fechaEnvio;
            this.dueño = dueño;
            this.recepcionista = recepcionista;
            this.mascota = mascota;
            System.out.println("Recordatorio actualizado correctamente");
        } else {
            System.out.println("Debe completar correctamente todos los datos");
        }
    }
    public void enviar() {
        if (validarDatos()) {
            if (!validarMensaje(mensaje)) {
                mensaje = generarMensaje();
            }
            System.out.println("RECORDATORIO veterinaria CESAVET ");
            System.out.println("Dueño: " + dueño.getNombre());
            System.out.println("Mascota: " + mascota.getNombre());
            System.out.println("Medio: " + medioEnvio);
            System.out.println("Fecha: " + fechaEnvio.mostrarFecha());
            System.out.println("Mensaje: " + mensaje);
        } else {
            System.out.println("No se pudo enviar el recordatorio");
        }
    }
    public String generarMensaje() {
        return "Recordatorio para " + mascota.getNombre()
         + " programado para la fecha "
         + fechaEnvio.mostrarFecha();
    }
    public String getMedioEnvio() {
        return medioEnvio;
    }
    public void setMedioEnvio(String medioEnvio) {
        if (validarMedioEnvio(medioEnvio)) {
            this.medioEnvio = medioEnvio;
        }
    }
    public Fecha getFechaEnvio() {
        return fechaEnvio;
    }
    public void setFechaEnvio(Fecha fechaEnvio) {
        if (validarFechaEnvio(fechaEnvio)) {
            this.fechaEnvio = fechaEnvio;
        }
    }
    public String getMensaje() {
        return mensaje;
    }
    public void setMensaje(String mensaje) {
        if (validarMensaje(mensaje)) {
            this.mensaje = mensaje;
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
    public Recepcionista getRecepcionista() {
        return recepcionista;
    }
    public void setRecepcionista(Recepcionista recepcionista) {
        if (validarRecepcionista(recepcionista)) {
            this.recepcionista = recepcionista;
        }
    }
    public Mascota getMascota() {
        return mascota;
    }
    public void setMascota(Mascota mascota) {
        if (validarMascota(mascota)) {
            this.mascota = mascota;
        }
    }
}
