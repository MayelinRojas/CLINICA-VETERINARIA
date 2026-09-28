import java.util.List;
public class Mascota {
    private String nombre;
    private String raza;
    private int edad;
    private double peso;
    private String sexo;
    
    private Dueño dueño; 
    private HistorialClinico historialClinico;
    private Consulta[] consultas;
    private int cantidadConsultas; 
    private List<Vacuna> vacunas;
    public Mascota(String nombre, String raza, int edad, double peso, String sexo) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.peso = peso;
        this.sexo = sexo;
        this.consultas = new Consulta[20];
        this.cantidadConsultas = 0;
    }
    public void registrar(){
        if (nombre == null || nombre.equals("")) {
            System.out.println("Completar el nombre");
        } else if (raza == null || raza.equals("")) {
            System.out.println("Completar la raza");
        } else if (edad < 0) {
            System.out.println("No se pudo registrar: edad incorrecta");
        } else if (peso <= 0) {
            System.out.println("No se pudo registrar: peso incorrecto");
        } else if (sexo == null || sexo.equals("")) {
            System.out.println("Completar el sexo");
        } else if (dueño == null) {
            System.out.println("No se pudo registrar: la mascota necesita un dueño");
        } else {
            System.out.println("Mascota registrada correctamente");
        }
    }
    public void actualizar(String nombre,String raza,int edad,double peso,String sexo){
        if (nombre == null || nombre.equals("")) {
            System.out.println("No se pudo actualizar el nombre");
        } else if (raza == null || raza.equals("")) {
            System.out.println("No se pudo actualizar la raza");
        } else if (edad < 0) {
            System.out.println("La edad ingresada no es correcta");
        } else if (peso <= 0) {
            System.out.println("El peso ingresado no es correcto");
        } else if (sexo == null || sexo.equals("")) {
            System.out.println("El sexo no puede estar vacío");
        } else {
            this.nombre = nombre;
            this.raza = raza;
            this.edad = edad;
            this.peso = peso;
            this.sexo = sexo;
            System.out.println("Mascota actualizada correctamente");
        }
    }
    public void registrarConsulta(Consulta consulta) {
        if (consulta == null) {
            System.out.println("No se puede registrar una consulta vacía");
        }else {
            consultas[cantidadConsultas] = consulta;
            cantidadConsultas++;
            System.out.println("Consulta registrada correctamente");
        }
    }
    public void eliminar() {
        if (dueño != null) {
            dueño.eliminarMascota(this);
            this.dueño = null;
            System.out.println("Mascota eliminada correctamente");
        } else {
            System.out.println("La mascota no tiene dueño registrado");
        }
    }
    public int calcularEdad(){
        return edad;
    }
    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre){ 
        if (nombre != null && !nombre.equals("")) {
            this.nombre = nombre;
            System.out.println("Nombre de la mascota actualizado");
        } else {
            System.out.println("El nombre no puede estar vacío");
        } 
    }
    public String getRaza(){ 
        return raza; 
    }
    public void setRaza(String raza){ 
        if (raza != null && !raza.equals("")) {
            this.raza = raza;
            System.out.println("Raza actualizada.");
        } else {
            System.out.println("La raza no puede estar vacía");
        } 
    }
    public int getEdad(){ 
        return edad; 
    }
    public void setEdad(int edad){ 
        if (edad >= 0) {
            this.edad = edad;
            System.out.println("Edad actualizada.");
        } else {
            System.out.println("La edad no puede ser negativa");
        } 
    }
    public double getPeso(){ 
        return peso; 
    }
    public void setPeso(double peso){ 
        if (peso > 0) {
            this.peso = peso;
            System.out.println("Peso actualizado.");
        } else {
            System.out.println("El peso debe ser mayor a cero");
        }
    }
    public String getSexo(){ 
        return sexo; 
    }
    public void setSexo(String sexo){ 
        if (sexo != null && !sexo.equals("")) {
            this.sexo = sexo;
            System.out.println("Sexo actualizado.");
        } else {
            System.out.println("El sexo no puede estar vacío");
        }
    }
    public Dueño getDuenio() {
        return dueño;
    }
    public HistorialClinico getHistorialClinico() {
        return historialClinico;
    }
    public void agregarVacuna(Vacuna vacuna){
        vacunas.add(vacuna);
    }
    public List<Vacuna> getVacunas(){
        return vacunas;
    }
}
