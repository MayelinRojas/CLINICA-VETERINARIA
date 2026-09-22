public class Recepcionista
{
    private String nombre;
    private String telefono;
    private String correo;
    private boolean registrado;

    // Crea el objeto con sus datos.
    public Recepcionista(String nombre, String telefono, String correo)
    {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public void registrar()
    {
        registrado = true;
    }

    // Reemplaza los datos del objeto.
    public void actualizar(String nombre, String telefono, String correo)
    {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public boolean isRegistrado() { return registrado; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
}
