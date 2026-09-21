
public class Fecha{
  private int dia;
  private int mes;
  private int año;

  public Fecha(int dia,int mes,int año){
    this.dia = dia;
    this.mes = mes;
    this.año = año;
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

  public int calcularDiasHasta(Fecha otraFecha){
    int diasFaltantes = 0;
    
    int diasLimite = this.año*365 + this.mes*30 + this.dia;
    int diaActual  = otraFecha.getAño()*365 + otraFecha.getMes()*30 + otraFecha.getDia();
    
    diasFaltantes = diasLimite - diaActual;
    
    return diasFaltantes;
  }

  public String mostrarFecha(){
    
  return dia+"/"+mes+"/"+año;
  }

  
}
