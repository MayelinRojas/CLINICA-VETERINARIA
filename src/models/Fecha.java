public class Fecha
{
    private int dia;
    private int mes;
    private int año;
    
    public Fecha(int dia,int mes,int año){
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }
    
    public boolean igualOtraFecha(Fecha otraFecha){
        boolean esIgual = false;
        int fechaActual = this.dia + this.mes*30 + this.año*365;
        int fechaProxima = otraFecha.getDia() + otraFecha.getMes()*30 + otraFecha.getAño()*365;
        if((fechaProxima - fechaActual) > 0){
            esIgual = true;
        }
        return esIgual;
    }
    
    public String mostrarFecha(){
        return dia+"/"+mes+"/"+año;
    }
    
    public int getDia(){
        return dia;
    }
    
    public int getMes(){
        return mes;
    }
    
    public int getAño(){
        return año;
    }
}
