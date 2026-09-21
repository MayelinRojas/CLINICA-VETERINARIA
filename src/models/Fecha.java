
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

public int getAño{
  return año;
}

public int diferenciarDias(Fecha otraFecha){
  int diasFaltantes = 0;
  int diasLimite = this.año*365 + this.mes*30 + this.dia;
  int diaActual  = this.otraFecha.getAño()*365 + this.otraFecha.getMes()*30 + this.otraFecha.getDia();
  diasFaltantes = diasLimmite - diaActual;
  return diasFaltantes;
}
