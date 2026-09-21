public class Veterinario
{
    private String nombre;
    private String especialidad;
    private boolean registrado;

  
    public Veterinario(String nombre, String especialidad)
    {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public void registrar()
    {
        registrado = true;
    }


    public void actualizar(String nombre, String especialidad)
    {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public boolean isRegistrado() { return registrado; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
}
