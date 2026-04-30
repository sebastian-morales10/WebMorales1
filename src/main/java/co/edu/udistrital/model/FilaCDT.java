package co.edu.udistrital.model;

import java.io.Serializable;

public class FilaCDT implements Serializable {

    private String tipo;
    private int dias;
    private double tasa;
    private double gananciaNeta;
    private double valorFinal;

    public FilaCDT() {
    }

    public FilaCDT(String tipo, int dias, double tasa, double gananciaNeta, double valorFinal) {
        this.tipo = tipo;
        this.dias = dias;
        this.tasa = tasa;
        this.gananciaNeta = gananciaNeta;
        this.valorFinal = valorFinal;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public double getTasa() {
        return tasa;
    }

    public void setTasa(double tasa) {
        this.tasa = tasa;
    }

    public double getGananciaNeta() {
        return gananciaNeta;
    }

    public void setGananciaNeta(double gananciaNeta) {
        this.gananciaNeta = gananciaNeta;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }
}