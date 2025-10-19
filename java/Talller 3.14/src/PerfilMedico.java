import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class PerfilMedico {

    private String nombre;
    private String apellido;
    private String sexo;
    private int dia;
    private int mes;
    private int año;
    private double altura;
    private double peso;

    DecimalFormat df = new DecimalFormat("#.00");

    public PerfilMedico() {
    }

    public PerfilMedico(String nombre, String apellido, String sexo, int dia, int mes, int año, double altura, double peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.dia = dia;
        this.mes = mes;
        this.año = año;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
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

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }


    public void EdadFrecuencia(){

        int edad = 2025 - this.año;
        String resultado = "La edad del paciente "+nombre+ " es " + edad;

        int fcardiaca = 220 - edad;
        String frecuenciacardiaca = "la frecuencia cardiaca mxima del paciente " +nombre+ " es "+ fcardiaca + " por minuto";

        double fcesperada = fcardiaca * 0.65;
        String fcardiacaesperada = "La frecuencia cardiaca esperada es de "+ fcesperada + " por minuto";

        JOptionPane.showMessageDialog((Component)null, resultado  + "\n"+ frecuenciacardiaca+ "\n" + fcardiacaesperada);

    }

    public void BMI() {

        double bmi = peso / Math.pow((altura/100), 2);
        String indicemasacorporal = "El BMI del paciente 1 es de " + df.format(bmi);
        JOptionPane.showMessageDialog(null, indicemasacorporal);
        JOptionPane.showMessageDialog(null, "VALORES DE BMI\nBajo peso: menos de 18.5\nNormal: entre 18.5 y 24.9\nSobrepeso: entre 25 y 29.9\nObeso: 30 o más ");
        if (bmi<18.5){
            JOptionPane.showMessageDialog(null, "SE ENCUENTRA EN BAJO PESO");
        }
        if (bmi>=18.5 && bmi<=24.9){
            JOptionPane.showMessageDialog(null, "SE ENCUENTRA  EN UN PESO NORMAL");
        }
        if (bmi>=25 && bmi<=29.9){
            JOptionPane.showMessageDialog(null, "SE ENCUENTRA  EN SOBREPESO");
        }
        if (bmi>=30){
            JOptionPane.showMessageDialog(null, "SE ENCUENTRA  EN OBESIDAD");
        }
    }

}






