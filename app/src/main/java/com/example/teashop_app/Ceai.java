package com.example.teashop_app;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

public class Ceai implements Serializable {
    String marca;
    int nrPlicuri;
    Date dataExpirare;
    String ingredientPrincipal;
    int minuteInfuzie;

    public Ceai(String marca, int nrPlicuri, Date dataExpirare, String ingredientPrincipal, int minuteInfuzie) {
        this.marca = marca;
        this.nrPlicuri = nrPlicuri;
        this.dataExpirare = dataExpirare;
        this.ingredientPrincipal = ingredientPrincipal;
        this.minuteInfuzie = minuteInfuzie;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getNrPlicuri() {
        return nrPlicuri;
    }

    public void setNrPlicuri(int nrPlicuri) {
        this.nrPlicuri = nrPlicuri;
    }

    public Date getDataExpirare() {
        return dataExpirare;
    }

    public void setDataExpirare(Date dataExpirare) {
        this.dataExpirare = dataExpirare;
    }

    public String getIngredientPrincipal() {
        return ingredientPrincipal;
    }

    public void setIngredientPrincipal(String ingredientPrincipal) {
        this.ingredientPrincipal = ingredientPrincipal;
    }

    public int getMinuteInfuzie() {
        return minuteInfuzie;
    }

    public void setMinuteInfuzie(int minuteInfuzie) {
        this.minuteInfuzie = minuteInfuzie;
    }

    @Override
    public String toString() {
        return "Ceai{" +
                "marca='" + marca + '\'' +
                ", nrPlicuri=" + nrPlicuri +
                ", dataExpirare=" + dataExpirare +
                ", ingredientPrincipal='" + ingredientPrincipal + '\'' +
                ", minuteInfuzie=" + minuteInfuzie +
                '}';
    }
}
