// Clase Factura
public class Factura {
    private String numeroPieza;
    private String descripcion;
    private int cantidad;
    private double precioPorArticulo;


    public Factura(String numeroPieza, String descripcion, int cantidad, double precioPorArticulo) {
        this.numeroPieza = numeroPieza;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioPorArticulo = precioPorArticulo;
    }


    public String getNumeroPieza() {
        return numeroPieza;
    }


    public void setNumeroPieza(String numeroPieza) {
        this.numeroPieza = numeroPieza;
    }


    public String getDescripcion() {
        return descripcion;
    }


    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


    public int getCantidad() {
        return cantidad;
    }


    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }


    public double getPrecioPorArticulo() {
        return precioPorArticulo;
    }


    public void setPrecioPorArticulo(double precioPorArticulo) {
        this.precioPorArticulo = precioPorArticulo;
    }

    /** Metodo obetener monto de la fctura*/
    public double obtenerMontoFactura() {
        // Si la cantidad no es positiva, se establece en 0 para el cálculo
        double cantidadValida = (cantidad > 0) ? cantidad : 0;
        // Si el precio por artículo no es positivo, se establece en 0.0 para el cálculo
        double precioValido = (precioPorArticulo > 0) ? precioPorArticulo : 0.0;
        // Calcula y devuelve el monto
        return cantidadValida * precioValido;
    }
}

