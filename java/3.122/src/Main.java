import javax.swing.*;

    public static void main(String[] args) {
        // Solicitar datos al usuario mediante ventanas emergentes
        String numeroPieza = JOptionPane.showInputDialog("Ingrese el número de pieza:");
        String descripcion = JOptionPane.showInputDialog("Ingrese la descripción de la pieza:");
        String cantidadStr = JOptionPane.showInputDialog("Ingrese la cantidad de artículos:");
        String precioStr = JOptionPane.showInputDialog("Ingrese el precio por artículo:");



        int cantidad = Integer.parseInt(cantidadStr);
        double precioPorArticulo = Double.parseDouble(precioStr);

        Factura factura = new Factura(numeroPieza, descripcion, cantidad, precioPorArticulo);


        String mensaje = "Número de pieza: " + factura.getNumeroPieza() + "\n" +
                "Descripción: " + factura.getDescripcion() + "\n" +
                "Cantidad: " + factura.getCantidad() + "\n" +
                "Precio por artículo: " + factura.getPrecioPorArticulo() + "\n" +
                "Monto de la factura: " + factura.obtenerMontoFactura();
        JOptionPane.showMessageDialog(null, mensaje, "Detalles de la Factura", JOptionPane.INFORMATION_MESSAGE);
    }

