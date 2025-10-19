// Aplicación de prueba PruebaEmpleado con ventanas JOptionPane
import javax.swing.JOptionPane;

    public static void main(String[] args) {

        Empleado empleado1 = crearEmpleado(1);
        Empleado empleado2 = crearEmpleado(2);

        // Mostrar salarios anuales iniciales
        String mensajeInicial = "Salarios anuales iniciales:\n" +
                empleado1.getPrimerNombre() + " " + empleado1.getApellidoPaterno() + ": $" + String.format("%.2f", empleado1.getSalarioAnual()) + "\n" +
                empleado2.getPrimerNombre() + " " + empleado2.getApellidoPaterno() + ": $" + String.format("%.2f", empleado2.getSalarioAnual());

        JOptionPane.showMessageDialog(null, mensajeInicial, "Salarios Iniciales", JOptionPane.INFORMATION_MESSAGE);

        // Aumentar salario en 10%
        empleado1.aumentarSalario(10);
        empleado2.aumentarSalario(10);

        // Mostrar salarios anuales después del aumento
        String mensajeAumento = "Salarios anuales después del aumento del 10%:\n" +
                empleado1.getPrimerNombre() + " " + empleado1.getApellidoPaterno() + ": $" + String.format("%.2f", empleado1.getSalarioAnual()) + "\n" +
                empleado2.getPrimerNombre() + " " + empleado2.getApellidoPaterno() + ": $" + String.format("%.2f", empleado2.getSalarioAnual());

        JOptionPane.showMessageDialog(null, mensajeAumento, "Salarios con Aumento", JOptionPane.INFORMATION_MESSAGE);
    }


    private static Empleado crearEmpleado(int numeroEmpleado) {
        String primerNombre = JOptionPane.showInputDialog("Ingrese el primer nombre del empleado " + numeroEmpleado + ":");
        String apellidoPaterno = JOptionPane.showInputDialog("Ingrese el apellido paterno del empleado " + numeroEmpleado + ":");
        double salarioMensual = 0;
        boolean salarioValido = false;

        while (!salarioValido) {
            try {
                String salarioStr = JOptionPane.showInputDialog("Ingrese el salario mensual del empleado " + numeroEmpleado + ":");
                salarioMensual = Double.parseDouble(salarioStr);
                if (salarioMensual > 0) {
                    salarioValido = true;
                } else {
                    JOptionPane.showMessageDialog(null, "El salario debe ser un número positivo. Intente de nuevo.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor ingrese un número válido para el salario.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        return new Empleado(primerNombre, apellidoPaterno, salarioMensual);
    }
