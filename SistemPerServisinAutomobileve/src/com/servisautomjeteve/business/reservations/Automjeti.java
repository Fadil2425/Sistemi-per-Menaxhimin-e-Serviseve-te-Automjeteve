
package com.servisautomjeteve.business.reservations;

public class Automjeti {

    private int idAutomjetit;
    private int idKlientit;
    private String marka;
    private String modeli;
    private int vitiProdhimit;
    private String targa;
    private int kilometrat;

    public Automjeti(int idAutomjetit, int idKlientit,
                     String marka, String modeli,
                     int vitiProdhimit, String targa, int kilometrat) {

        if (idAutomjetit <= 0 || idKlientit <= 0) {
            throw new IllegalArgumentException("ID e automjetit ose klientit nuk eshte valide.");
        }

        if (marka == null || marka.isBlank()
                || modeli == null || modeli.isBlank()
                || targa == null || targa.isBlank()) {
            throw new IllegalArgumentException("Te dhenat e automjetit jane te detyrueshme.");
        }

        if (kilometrat < 0 || vitiProdhimit <= 0) {
            throw new IllegalArgumentException("Viti ose kilometrat nuk jane valide.");
        }

        this.idAutomjetit = idAutomjetit;
        this.idKlientit = idKlientit;
        this.marka = marka;
        this.modeli = modeli;
        this.vitiProdhimit = vitiProdhimit;
        this.targa = targa;
        this.kilometrat = kilometrat;
    }

    public int getIdAutomjetit() {
        return idAutomjetit;
    }

    public int getIdKlientit() {
        return idKlientit;
    }

    public String getMarka() {
        return marka;
    }

    public String getModeli() {
        return modeli;
    }

    public int getVitiProdhimit() {
        return vitiProdhimit;
    }

    public String getTarga() {
        return targa;
    }

    public int getKilometrat() {
        return kilometrat;
    }
}
