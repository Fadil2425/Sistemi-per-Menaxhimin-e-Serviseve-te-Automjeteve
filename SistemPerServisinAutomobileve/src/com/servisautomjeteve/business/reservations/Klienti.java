
package com.servisautomjeteve.business.reservations;

public class Klienti {

    private int idKlientit;
    private String emri;
    private String mbiemri;
    private String telefoni;
    private String email;

    public Klienti(int idKlientit, String emri, String mbiemri,
                   String telefoni, String email) {

        if (idKlientit <= 0) {
            throw new IllegalArgumentException("ID e klientit nuk eshte valide.");
        }

        if (emri == null || emri.isBlank()
                || mbiemri == null || mbiemri.isBlank()) {
            throw new IllegalArgumentException("Emri dhe mbiemri jane te detyrueshem.");
        }

        this.idKlientit = idKlientit;
        this.emri = emri;
        this.mbiemri = mbiemri;
        this.telefoni = telefoni;
        this.email = email;
    }

    public int getIdKlientit() {
        return idKlientit;
    }

    public String getEmri() {
        return emri;
    }

    public String getMbiemri() {
        return mbiemri;
    }

    public String getTelefoni() {
        return telefoni;
    }

    public String getEmail() {
        return email;
    }
}
