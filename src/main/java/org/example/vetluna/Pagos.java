package org.example.vetluna;

import java.util.Date;

public class Pagos {
    private int id;
    private Date fecha;
    private Double monto;
    private String metodoPago;
    private String concepto;
    private String idCliente;
    private int idCita;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public Pagos(int id, Date fecha, Double monto, String metodoPago, String concepto, String idCliente, int idCita) {
        this.id = id;
        this.fecha = fecha;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.concepto = concepto;
        this.idCliente = idCliente;
        this.idCita = idCita;
    }
}
