package com.empresa.ventas;
public class Venta {
    public double calcularTotal(Producto producto, int cantidad) {
        return producto.getPrecio() * cantidad;
    }

    public double calcularTotalConDescuento(Producto producto, int cantidad, double descuento) {
        double total = calcularTotal(producto, cantidad);
        return total - (total * descuento);
    }

    public String calcularTotalConImpuesto(Producto p, int i, double v) {
        return "";
    }
}

