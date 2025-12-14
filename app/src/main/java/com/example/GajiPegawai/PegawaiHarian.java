
package com.example.GajiPegawai;

public class PegawaiHarian extends Pegawai{
    private double jamKerja;
    private double upahPerjam;
    
    public PegawaiHarian(String nama, String idPegawai, String posisi, double jamKerja, double upahPerjam){
        super(nama, idPegawai, posisi);
        this.jamKerja = jamKerja;
        this.upahPerjam = upahPerjam;
    }
    public double getJamKerja(){
        return jamKerja;
    }
    public void setJamKerja(double jamKerja){
        this.jamKerja = jamKerja;
    }
    public double getUpahPerjam(){
        return upahPerjam;
    }
    public void setUpahPerjam(double upahPerjam){
        this.upahPerjam = upahPerjam;
    }
    
    @Override
    public double hitungGaji(){
        return jamKerja * upahPerjam;
    }
    
    
}
