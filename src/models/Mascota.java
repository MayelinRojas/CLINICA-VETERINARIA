public class Mascota {
    private String nombre;
    private String raza;
    private int edad;
    private double peso;
    private String sexo;

    public Mascota(String nombre, String raza, int edad, double peso, String sexo) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.peso = peso;
        this.sexo = sexo;
    }

    public void registrar(){
    }

    public void actualizar(){
    }

    public int calcularEdad(){
        return this.edad;
    }

    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre){ 
        this.nombre = nombre; 
    }

    public String getRaza(){ 
        return raza; 
    }
    public void setRaza(String raza){ 
        this.raza = raza; 
        }

    public int getEdad(){ 
        return edad; 
    }
    public void setEdad(int edad){ 
        this.edad = edad; 
    }

    public double getPeso(){ 
        return peso; 
    }
    public void setPeso(double peso){ 
        this.peso = peso; 
    }

    public String getSexo(){ 
        return sexo; 
    }
    public void setSexo(String sexo){ 
        this.sexo = sexo; 
    }
}