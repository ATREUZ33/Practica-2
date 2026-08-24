/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Docente
 */
public class Pedido {
    
    private int numero;
    private String fecha;
    private String estado;
    private double total;
    
    private Mesa mesa;
    private Empleado empleado;
    private Pago pago;
    private DetallePedido detalle;

    public Pedido() {
    }

    public Pedido(int numero, String fecha, String estado, double total, Mesa mesa, Empleado empleado, Pago pago, DetallePedido detalle) {
        this.numero = numero;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.mesa = mesa;
        this.empleado = empleado;
        this.pago = pago;
        this.detalle = detalle;
    }

    public DetallePedido getDetalle() {
        return detalle;
    }

    public void setDetalle(DetallePedido detalle) {
        this.detalle = detalle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Pago getPago() {
        return pago;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }
    
    
    
    
}
