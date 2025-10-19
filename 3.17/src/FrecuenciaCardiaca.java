import java.time.LocalDate;
import java.time.Period;

public class FrecuenciaCardiaca {
    /**
     * Declaration of attributes
     */
    private String Nombre;
    private String Apellido;
    private int dia;
    private int mes;
    private int año;

    /**
     * Declaration of constructor
     */

    public FrecuenciaCardiaca(String nombre, String apellido, int dia, int mes, int año) {
        Nombre = nombre;
        Apellido = apellido;
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }

    /**
     * Metodos de Java
     */
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    /** Metodos del programador */
    public int calcularEdad() {
        LocalDate fechaNacimiento = LocalDate.of(año, mes, dia);
        LocalDate hoy = LocalDate.now();
        return Period.between(fechaNacimiento, hoy).getYears();
    }

    /** Calcular la frecuencia cardiaca maxima en pulso por 220 minutos */
    public int FrecuenciaCardiacaMaxima(){
        return 220 - calcularEdad();
    }
    /** Frecuencia cardiaca maxima y minima  */
    public String rangoFrecuenciaEsperada() {
        int fcm = FrecuenciaCardiacaMaxima();
        double minimo = fcm * 0.50;
        double maximo = fcm * 0.85;
        return String.format("%.1f - %.1f pulsos por minuto", minimo, maximo);
    }
}


