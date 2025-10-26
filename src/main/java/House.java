/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */
public class House {
    private String address;
    private int numberOfRooms;
    private double area;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double calculatePrice(double pricePerSqMeter) {
        return area * pricePerSqMeter;
    }

    public static void main(String[] args) {
        House house = new House();
        house.setAddress("123 Main St");
        house.setNumberOfRooms(4);
        house.setArea(120);

        System.out.println("Address: " + house.getAddress());
        System.out.println("Rooms: " + house.getNumberOfRooms());
        System.out.println("Area: " + house.getArea());

        double price = house.calculatePrice(500);
        System.out.println("Price: $" + price);
    }
}
