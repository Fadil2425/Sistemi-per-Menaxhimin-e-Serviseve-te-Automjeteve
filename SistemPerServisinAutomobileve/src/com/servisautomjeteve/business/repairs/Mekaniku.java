
package com.servisautomjeteve.business.repairs;

public class Mekaniku {

    private int idMekanikut;
    private String emri;
    private String mbiemri;
    private String specializimi;
    private String telefoni;

    public Mekaniku(int idMekanikut, String emri, String mbiemri,String specializimi, String telefoni) {

        if (idMekanikut <= 0) {
            throw new Exception1("ID e mekanikut nuk eshte valide.");
        }

        this.idMekanikut = idMekanikut;
        this.emri = emri;
        this.mbiemri = mbiemri;
        this.specializimi = specializimi;
        this.telefoni = telefoni;
    }

    public int getIdMekanikut() {
        return idMekanikut;
    }

    public String getEmri() {
        return emri;
    }

    public String getMbiemri() {
        return mbiemri;
    }

    public String getSpecializimi() {
        return specializimi;
    }

    public String getTelefoni() {
        return telefoni;
    }
}
