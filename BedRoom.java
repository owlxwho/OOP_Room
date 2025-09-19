
package Baitap_OOP_Room;

import java.util.*;
public class BedRoom extends Room{
    Scanner kb = new Scanner(System.in);
    private int numberOfBeds;

    public BedRoom(){}
    public BedRoom(String id, String name, double baseCost, int numberOfBeds) {
        super(id, name, baseCost);
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }
    
    @Override
    public void addRoom(){
        super.addRoom();
        System.out.println("---------------NHAP THONG TIN----------------");
        System.out.print("- Nhap so giuong ngu: ");
        setNumberOfBeds(Integer.parseInt(kb.nextLine()));
    }
    
    @Override
    public void updateRoom(){
        System.out.println("---------------NHAP THONG TIN----------------");
        System.out.print("- Nhap ten phong: ");
        setName(kb.nextLine());
        System.out.print("- Nhap id: ");
        setId(kb.nextLine());
        System.out.print("- Nhap gia ban dau: ");
        setBaseCost(Double.parseDouble(kb.nextLine()));
        System.out.print("- Nhap so giuong ngu: ");
        setNumberOfBeds(Integer.parseInt(kb.nextLine()));
    }
    
    @Override
    public void displayDetails(){
        super.displayDetails(); 
        System.out.println("---------------XUAT THONG TIN----------------");
        System.out.println("-> So giuong ngu: " + getNumberOfBeds());
    }
    
    @Override
    public double calculateCost(){
        double kq = getBaseCost();
        if(getNumberOfBeds() >= 3){
            return kq * 1.1;
        }
        return kq;
    }
    
}
