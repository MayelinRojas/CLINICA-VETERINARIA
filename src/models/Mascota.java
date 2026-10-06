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
    public void registrar() {
        if (validarDatos() && validarDueño()) {
            System.out.println("Mascota registrada correctamente");
        } else {
            System.out.println("Debe completar correctamente todos los datos");
        }
    }
    private boolean validarDatos() {
        return validarDatos(nombre, raza, edad, peso, sexo);
    }
    private boolean validarDatos(String nombre, String raza, int edad,double peso, String sexo) {
        if (!validarNombre(nombre)) {
            return false;
        }
        if (!validarRaza(raza)) {
            return false;
        }
        if (!validarEdad(edad)) {
            return false;
        }
        if (!validarPeso(peso)) {
            return false;
        }
        if (!validarSexo(sexo)) {
            return false;
        }
        return true;
    }
    private boolean validarNombre(String nombre) {
        if (nombre == null || nombre.equals("") || nombre.length() > 50) {
            return false;
        }
        return true;
    }
    private boolean validarRaza(String raza) {
        if (raza == null || raza.equals("") || raza.length() > 50) {
            return false;
        }
        return true;
    }
    private boolean validarEdad(int edad) {
        if (edad < 0) {
            return false;
        }
        return true;
    }
    private boolean validarPeso(double peso) {
        if (peso <= 0) {
            return false;
        }
        return true;
    }
    private boolean validarSexo(String sexo) {
        if (sexo == null || sexo.equals("")) {
            return false;
        }
        return true;
    }
    private boolean validarDueño() {
        if (dueño == null) {
            return false;
        }
        return true;
    }
    public void actualizar(String nombre, String raza, int edad, double peso, String sexo) {
        if (validarDatos(nombre, raza, edad, peso, sexo)) {
            this.nombre = nombre;
            this.raza = raza;
            this.edad = edad;
            this.peso = peso;
            this.sexo = sexo;
            System.out.println("Mascota actualizada correctamente");
        } else {
            System.out.println("Debe completar correctamente todos los datos");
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
    public void setNombre(String nombre) {
        if (validarNombre(nombre)) {
            this.nombre = nombre;
        }
    }
    public String getRaza() {
        return raza;
    }
    public void setRaza(String raza) {
        if (validarRaza(raza)) {
            this.raza = raza;
        }
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if (validarEdad(edad)) {
            this.edad = edad;
        }
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        if (validarPeso(peso)) {
            this.peso = peso;
        }
    }
    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        if (validarSexo(sexo)) {
            this.sexo = sexo;
        }
    }
    public Dueño getDueño() {
        return dueño;
    }
    public void setDueño(Dueño dueño) {
        if (dueño != null) {
            this.dueño = dueño;
        }
    }
    public HistorialClinico getHistorialClinico() {
        return historialClinico;
    }
    public void setHistorialClinico(HistorialClinico historialClinico) {
        if (historialClinico != null) {
            this.historialClinico = historialClinico;
        }
    }
    public void agregarVacuna(Vacuna vacuna) {
        if (vacuna != null) {
            vacunas.add(vacuna);
            System.out.println("Vacuna agregada correctamente");
        }
    }
    public List<Vacuna> getVacunas() {
        return vacunas;
    }
}
