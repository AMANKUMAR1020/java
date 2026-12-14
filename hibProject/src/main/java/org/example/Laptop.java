package org.example;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Cacheable
public class Laptop {

    @Id
    private int lid;
    private String brand;
    private String model;
    private int ram;

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }

    public void setModel(String model) {
        this.model = model;
    }


    public void setRam(int ram) {
        this.ram = ram;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public int getRam() {
        return ram;
    }

    public String getModel() {
        return model;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", ram=" + ram +
                '}';
    }
}












//package org.example;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.ManyToMany;
//import jakarta.persistence.ManyToOne;
//
//import java.util.List;
//
//@Entity
//public class Laptop {
//
//    @Id
//    private int lid;
//    private String brand;
//    private String model;
//    private int ram;
//    @ManyToMany(mappedBy = "laptops")
//    private List<Alien> alien;
//
//    public int getLid() {
//        return lid;
//    }
//
//    public List<Alien> getAlien() {
//        return alien;
//    }
//
//    public void setAlien(List<Alien> alien) {
//        this.alien = alien;
//    }
//
//    public void setLid(int lid) {
//        this.lid = lid;
//    }
//
//    public void setModel(String model) {
//        this.model = model;
//    }
//
//
//    public void setRam(int ram) {
//        this.ram = ram;
//    }
//
//    public void setBrand(String brand) {
//        this.brand = brand;
//    }
//
//    public String getBrand() {
//        return brand;
//    }
//
//    public int getRam() {
//        return ram;
//    }
//
//    public String getModel() {
//        return model;
//    }
//
//    @Override
//    public String toString() {
//        return "Laptop{" +
//                "lid=" + lid +
//                ", brand='" + brand + '\'' +
//                ", model='" + model + '\'' +
//                ", ram=" + ram +
//                '}';
//    }
//}











//package org.example;
//
//import jakarta.persistence.Embeddable;
//
//@Embeddable // this data embeddabed to Alien_table
//public class Laptop {
//
//    private String brand;
//    private String model;
//    private int ram;
//
//
//    public void setModel(String model) {
//        this.model = model;
//    }
//
//
//    public void setRam(int ram) {
//        this.ram = ram;
//    }
//
//    public void setBrand(String brand) {
//        this.brand = brand;
//    }
//
//    public String getBrand() {
//        return brand;
//    }
//
//    public int getRam() {
//        return ram;
//    }
//
//    public String getModel() {
//        return model;
//    }
//
//
//    @Override
//    public String toString() {
//        return "Laptop{" +
//                "brand='" + brand + '\'' +
//                ", model='" + model + '\'' +
//                ", ram=" + ram +
//                '}';
//    }
//}