
import java.util.List;
import java.util.ArrayList;

public class Mascota {

    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String unidadEdad = "años";
    private double peso;
    private String sexo;
    private String colorExpediente = "";

    private List<RegistroExpediente> registrosExpediente =
            new ArrayList<>();

    private Dueno dueno;
    private HistorialClinico historialClinico;

    private Consulta[] consultas;
    private int cantidadConsultas;

    private List<Vacuna> vacunas;
    public Mascota(String nombre, String raza, int edad, double peso, String sexo) {

        if (!validarDatos(nombre, raza, edad, peso, sexo)) {
            throw new IllegalArgumentException(
                "Los datos de la mascota son inválidos"
            );
        }

        this.nombre = nombre.trim();
        this.raza = raza.trim();
        this.edad = edad;
        this.peso = peso;
        this.sexo = sexo.trim();

        this.consultas = new Consulta[20];
        this.cantidadConsultas = 0;
        this.vacunas = new ArrayList<>();
    }

    public Mascota(String nombre, String especie, String raza, int edad, double peso, String sexo) {

        this(nombre, raza, edad, peso, sexo);

        if (!validarEspecie(especie)) {
            throw new IllegalArgumentException(
                "La especie debe ser Perro o Gato"
            );
        }

        this.especie = especie.trim();
    }

    private boolean validarNombre(String nombre) {

        if (nombre == null) {
            return false;
        }

        String valor = nombre.trim();

        return valor.length() >= 1
            && valor.length() <= 15
            && valor.matches("[\\p{L}]+(?: [\\p{L}]+)*");
    }

    private boolean validarRaza(String raza) {

        if (raza == null) {
            return false;
        }

        String valor = raza.trim();

        return valor.length() >= 1
            && valor.length() <= 25
            && valor.matches("[\\p{L}]+(?: [\\p{L}]+)*");
    }

    private boolean validarEspecie(String especie) {

        return "Perro".equals(especie)
            || "Gato".equals(especie);
    }

    private boolean validarEdad(int edad) {

        return edad >= 0;
    }

    private boolean validarPeso(double peso) {

        return Double.isFinite(peso)
            && peso > 0
            && peso <= 100;
    }

    private boolean validarSexo(String sexo) {

        return "Macho".equals(sexo)
            || "Hembra".equals(sexo);
    }

    private boolean validarUnidadEdad(String unidadEdad) {

        return "meses".equals(unidadEdad)
            || "años".equals(unidadEdad);
    }

    private boolean validarDatos(String nombre, String raza,int edad, double peso, String sexo) {

        return validarNombre(nombre)
            && validarRaza(raza)
            && validarEdad(edad)
            && validarPeso(peso)
            && validarSexo(sexo);
    }

    private boolean validarDatos() {

        return validarDatos(nombre, raza, edad, peso, sexo);
    }

    private boolean validarDueno() {

        return dueno != null;
    }
    public boolean puedeRegistrarse() {

        return validarDatos()
            && validarEspecie(especie)
            && validarUnidadEdad(unidadEdad)
            && validarDueno();
    }
    public void registrar() {

        if (puedeRegistrarse()) {

            System.out.println(
                "Mascota registrada correctamente"
            );

        } else {

            System.out.println(
                "Debe completar correctamente todos los datos"
            );
        }
    }
    public void actualizar(String nombre, String raza,int edad, double peso, String sexo) {

        if (validarDatos(nombre, raza, edad, peso, sexo)) {

            this.nombre = nombre.trim();
            this.raza = raza.trim();
            this.edad = edad;
            this.peso = peso;
            this.sexo = sexo.trim();

            System.out.println(
                "Mascota actualizada correctamente"
            );

        } else {

            System.out.println(
                "Datos inválidos. No se realizó ninguna modificación."
            );
        }
    }
    public void actualizarCompleto(String nombre, String especie,String raza, int edad, String unidadEdad,double peso, String sexo) {

        if (validarDatos(nombre, raza, edad, peso, sexo)
                && validarEspecie(especie)
                && validarUnidadEdad(unidadEdad)) {

            this.nombre = nombre.trim();
            this.especie = especie;
            this.raza = raza.trim();
            this.edad = edad;
            this.unidadEdad = unidadEdad;
            this.peso = peso;
            this.sexo = sexo;

            System.out.println(
                "Mascota actualizada correctamente"
            );

        } else {

            System.out.println(
                "Datos inválidos. No se realizó ninguna modificación."
            );
        }
    }

    public void registrarConsulta(Consulta consulta) {

        if (consulta == null) {

            System.out.println(
                "No se puede registrar una consulta vacía"
            );

        } else if (cantidadConsultas >= consultas.length) {

            System.out.println(
                "Se alcanzó el límite de 20 consultas"
            );

        } else {

            consultas[cantidadConsultas] = consulta;
            cantidadConsultas++;

            System.out.println(
                "Consulta registrada correctamente"
            );
        }
    }

    public int getCantidadConsultas() {
        return cantidadConsultas;
    }


    public void eliminar() {

        if (dueno != null) {

            dueno.eliminarMascota(this);
            this.dueno = null;

            System.out.println(
                "Mascota eliminada correctamente"
            );

        } else {

            System.out.println(
                "La mascota no tiene dueño registrado"
            );
        }
    }


    public int calcularEdad() {
        return edad;
    }

    public String getEdadCompleta() {

        if ("meses".equals(unidadEdad)) {
            return edad + (edad == 1 ? " mes" : " meses");
        }

        return edad + (edad == 1 ? " año" : " años");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (validarNombre(nombre)) {
            this.nombre = nombre.trim();
        }
    }

    public String getEspecie() {
        return especie == null ? "Sin especificar" : especie;
    }

    public void setEspecie(String especie) {

        if (validarEspecie(especie)) {
            this.especie = especie;
        }
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {

        if (validarRaza(raza)) {
            this.raza = raza.trim();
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

    public String getUnidadEdad() {
        return unidadEdad;
    }

    public void setUnidadEdad(String unidadEdad) {

        if (validarUnidadEdad(unidadEdad)) {
            this.unidadEdad = unidadEdad;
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

    public Dueno getDueno() {
        return dueno;
    }

    public void setDueno(Dueno dueno) {

        if (dueno != null) {
            this.dueno = dueno;
        }
    }

    public HistorialClinico getHistorialClinico() {
        return historialClinico;
    }

    public void setHistorialClinico(
            HistorialClinico historialClinico) {

        if (historialClinico != null) {
            this.historialClinico = historialClinico;
        }
    }

    public void agregarVacuna(Vacuna vacuna) {

        if (vacuna != null) {
            vacunas.add(vacuna);

            System.out.println(
                "Vacuna agregada correctamente"
            );
        }
    }

    public List<Vacuna> getVacunas() {
        return vacunas;
    }

    public String getColorExpediente() {
        return colorExpediente;
    }

    public void setColorExpediente(String valor) {

        colorExpediente = valor == null ? "" : valor;
    }

    public List<RegistroExpediente> getRegistrosExpediente() {
        return registrosExpediente;
    }
}
