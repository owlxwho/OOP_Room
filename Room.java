
package Baitap_OOP_Room;

import java.util.*;
public abstract class Room implements IRoom{
    Scanner kb = new Scanner(System.in);
    private String id;
    private String name;
    private double baseCost;
    
    public Room(){}
    public Room(String id, String name, double baseCost) {
        this.id = id;
        this.name = name;
        this.baseCost = baseCost;
    }
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }
    
    @Override
    public void addRoom(){
        System.out.println("---------------NHAP THONG TIN----------------");
        System.out.print("- Nhap ten phong: ");
        setName(kb.nextLine());
        System.out.print("- Nhap id: ");
        setId(kb.nextLine());
        System.out.print("- Nhap gia ban dau: ");
        setBaseCost(Double.parseDouble(kb.nextLine()));
    }
    
    @Override
    public void updateRoom(){}
    
    @Override
    public void displayDetails(){
        System.out.println("---------------XUAT THONG TIN----------------");
        System.out.println("-> Ten phong: " + getName());
        System.out.println("-> ID: " + getId());
        System.out.println("-> Gia ban dau: " + getBaseCost());
    }
    
    public abstract double calculateCost(); 
}
