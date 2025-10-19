import javax.sound.midi.Soundbank;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.sql.SQLOutput;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        /** Ingreso de datos para la frecuencia cardiaca del usuario */
        String nombre = JOptionPane.showInputDialog("Ingrese su nombre: ");
        String apellido = JOptionPane.showInputDialog("Ingrese su apellido: ");
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dia de su nacimiento: "));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de su nacimiento: "));
        int año = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año de su nacimiento: "));


        /** Crear objeto */
        FrecuenciaCardiaca persona = new FrecuenciaCardiaca(nombre, apellido, dia, mes, año);

        /** Mostrar resultados*/
        String mensaje = "--- RESULTADOS ---\n"
                + "Nombre completo: " + persona.getNombre() + " " + persona.getApellido() + "\n"
                + "Fecha de nacimiento: " + persona.getDia() + "/" + persona.getMes() + "/" + persona.getAño() + "\n"
                + "Edad: " + persona.calcularEdad() + " años\n"
                + "Frecuencia cardiaca máxima: " + persona.FrecuenciaCardiacaMaxima() + " pulsos por minuto\n"
                + "Rango de frecuencia esperada: " + persona.rangoFrecuenciaEsperada();

        // Mostrar resultados en una ventana
        JOptionPane.showMessageDialog(null, mensaje, "Frecuencia Cardíaca", JOptionPane.INFORMATION_MESSAGE);

    }
}



