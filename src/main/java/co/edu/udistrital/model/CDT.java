package co.edu.udistrital.model;

import java.io.Serializable;
import java.util.ArrayList;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named("cdt")
@ViewScoped
public class CDT implements Serializable {

    private static final long serialVersionUID = 1L;

    private double inversion;
    private double interes;
    private int plazo;

    private double ganancia;
    private double impuesto;
    private double gananciaNeta;
    private double valorFuturo;

    private String tipoCDT;

    private ArrayList<FilaCDT> lista = new ArrayList<FilaCDT>();

    private static final double ANIO = 360.0;

    public CDT() {
    }

    public void calcular() {

        if (tipoCDT == null || tipoCDT.equals("")) {
            tipoCDT = "Mensual";
        }

        // tasa automática
        if (inversion < 1000000) {
            interes = 8;
        } else if (inversion <= 5000000) {
            interes = 10;
        } else {
            interes = 12;
        }

        // plazo según tipo
        if (tipoCDT.equals("Mensual")) {
            plazo = 30;
        } else if (tipoCDT.equals("Trimestral")) {
            plazo = 90;
        } else if (tipoCDT.equals("Semestral")) {
            plazo = 180;
        } else {
            plazo = 360;
        }

        // cálculo principal
        ganancia = inversion * ((interes / 100.0) * (plazo / ANIO));
        impuesto = ganancia * 0.04;
        gananciaNeta = ganancia - impuesto;
        valorFuturo = inversion + gananciaNeta;

        // tabla comparativa
        lista.clear();

        agregarFila("Mensual", 30);
        agregarFila("Trimestral", 90);
        agregarFila("Semestral", 180);
        agregarFila("Anual", 360);
    }

    private void agregarFila(String tipo, int dias) {

        double g = inversion * ((interes / 100.0) * (dias / ANIO));
        double imp = g * 0.04;
        double neta = g - imp;
        double total = inversion + neta;

        lista.add(new FilaCDT(tipo, dias, interes, neta, total));
    }

    public double getInversion() {
        return inversion;
    }

    public void setInversion(double inversion) {
        this.inversion = inversion;
    }

    public double getInteres() {
        return interes;
    }

    public int getPlazo() {
        return plazo;
    }

    public double getGanancia() {
        return ganancia;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public double getGananciaNeta() {
        return gananciaNeta;
    }

    public double getValorFuturo() {
        return valorFuturo;
    }

    public String getTipoCDT() {
        return tipoCDT;
    }

    public void setTipoCDT(String tipoCDT) {
        this.tipoCDT = tipoCDT;
    }

    public ArrayList<FilaCDT> getLista() {
        return lista;
    }

    public void setLista(ArrayList<FilaCDT> lista) {
        this.lista = lista;
    }
}