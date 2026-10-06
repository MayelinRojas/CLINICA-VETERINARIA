public class Fecha {
    private int dia;
    private int mes;
    private int año;
    public Fecha(int dia, int mes, int año){
        if (fechaValida(dia, mes, año)) {
            this.dia = dia;
            this.mes = mes;
            this.año = año;
        } else {
            System.out.println("Debe ingresar una fecha válida");
        }
    }
    public boolean fechaValida(int dia, int mes, int año) {
        if (año <= 0) {
            return false;
        }
        if (mes < 1 || mes > 12) {
            return false;
        }
        if (dia < 1) {
            return false;
        }
        if (mes == 2) {
            if (dia > 28) {
                return false;
            }
        } 
        else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            if (dia > 30) {
                return false;
            }
        } 
        else {
            if (dia > 31) {
                return false;
            }
        }
        return true;
    }
    public boolean otraFecha(Fecha otraFecha) {
        boolean esProxima = false;
        int fechaActual = this.dia + this.mes * 30 + this.año * 365;
        int fechaProxima = otraFecha.getDia() + otraFecha.getMes() * 30 + otraFecha.getAño() * 365;
        if ((fechaProxima - fechaActual) > 0) {
            esProxima = true;
        }
        return esProxima;
    }
    public String mostrarFecha() {
        return dia + "/" + mes + "/" + año;
    }
    public int getDia() {
        return dia;
    }
    public int getMes() {
        return mes;
    }
    public int getAño() {
        return año;
    }
}
