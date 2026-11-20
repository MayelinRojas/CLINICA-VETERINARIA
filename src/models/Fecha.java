public class Fecha {
    private int dia;
    private int mes;
    private int año;

    public Fecha(int dia, int mes, int año) {
        if (fechaValida(dia, mes, año)) {
            this.dia = dia;
            this.mes = mes;
            this.año = año;
        }
    }

    public boolean fechaValida(int dia, int mes, int año) {
        if (año < 1 || mes < 1 || mes > 12 || dia < 1) return false;
        try {
            java.time.LocalDate.of(año, mes, dia);
            return true;
        } catch (java.time.DateTimeException e) {
            return false;
        }
    }

    public boolean esValida() {
        return fechaValida(dia, mes, año);
    }

    public boolean otraFecha(Fecha otraFecha) {
        if (otraFecha == null || !esValida() || !otraFecha.esValida()) return false;
        return java.time.LocalDate.of(otraFecha.año, otraFecha.mes, otraFecha.dia)
            .isAfter(java.time.LocalDate.of(año, mes, dia));
    }

    public boolean esAnteriorA(Fecha otraFecha) {
        if (otraFecha == null || !esValida() || !otraFecha.esValida()) return false;
        return java.time.LocalDate.of(año, mes, dia)
            .isBefore(java.time.LocalDate.of(otraFecha.año, otraFecha.mes, otraFecha.dia));
    }

    public boolean esIgualA(Fecha otraFecha) {
        return otraFecha != null && esValida() && otraFecha.esValida()
            && dia == otraFecha.dia && mes == otraFecha.mes && año == otraFecha.año;
    }

    public String mostrarFecha() {
        return aTexto();
    }

    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAño() { return año; }

    public static Fecha hoy() {
        java.time.LocalDate h = java.time.LocalDate.now();
        return new Fecha(h.getDayOfMonth(), h.getMonthValue(), h.getYear());
    }

    public static Fecha desdeTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) return null;
        try {
            String valor = texto.trim();
            int dia, mes, año;
            if (valor.matches("\\d{4}-\\d{1,2}-\\d{1,2}")) {
                String[] partes = valor.split("-");
                año = Integer.parseInt(partes[0]);
                mes = Integer.parseInt(partes[1]);
                dia = Integer.parseInt(partes[2]);
            } else if (valor.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {
                String[] partes = valor.split("/");
                dia = Integer.parseInt(partes[0]);
                mes = Integer.parseInt(partes[1]);
                año = Integer.parseInt(partes[2]);
            } else {
                return null;
            }
            return new Fecha(dia, mes, año).fechaValida(dia, mes, año)
                ? new Fecha(dia, mes, año) : null;
        } catch (RuntimeException e) {
            return null;
        }
    }

    public String aTexto() {
        return esValida() ? dia + "/" + mes + "/" + año : "";
    }
}

