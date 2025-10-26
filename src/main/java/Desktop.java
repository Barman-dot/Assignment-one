/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */
public class Desktop {
    private String brand;
    private String processor;
    private int ramSize;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public int getRamSize() {
        return ramSize;
    }

    public void setRamSize(int ramSize) {
        this.ramSize = ramSize;
    }

    public void upgradeRam(int value) {
        ramSize += value;
    }

    public static void main(String[] args) {
        Desktop desktop = new Desktop();
        desktop.setBrand("Dell");
        desktop.setProcessor("Intel i5");
        desktop.setRamSize(8);

        System.out.println("Brand: " + desktop.getBrand());
        System.out.println("Processor: " + desktop.getProcessor());
        System.out.println("RAM before upgrade: " + desktop.getRamSize());

        desktop.upgradeRam(8);
        System.out.println("RAM after upgrade: " + desktop.getRamSize());
    }
}
