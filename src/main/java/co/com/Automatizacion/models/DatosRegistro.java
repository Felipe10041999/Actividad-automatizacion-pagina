package co.com.Automatizacion.models;


import java.util.Date;

public class DatosRegistro {
    private String name;
    private Double price;
    private String date_stocked;
    public String getName(){return name;}
    public Double getPrice(){return price;}
    public String getDate_stocked(){return date_stocked;}
    public void setName(String name){this.name = name;}
    public void setPrice(Double price) {this.price = price;}
    public void setDate_stocked(String date_stocked){this.date_stocked = date_stocked;}
    public DatosRegistro(String name, Double price, String date_stocked) {
        this.name = name;
        this.price = price;
        this.date_stocked = date_stocked;
    }
}
