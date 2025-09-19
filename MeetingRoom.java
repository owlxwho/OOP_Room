
package Baitap_OOP_Room;

import java.util.*;
public class MeetingRoom extends Room{
    Scanner kb = new Scanner(System.in);
    private int capacity;
    
    public MeetingRoom(){}
    public MeetingRoom(int capacity, String id, String name, double baseCost) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }
    

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    @Override
    public void addRoom(){
        super.addRoom();
        System.out.println("---------------NHAP THONG TIN----------------");
        System.out.print("- Nhap suc chua cua phong: ");
        setCapacity(Integer.parseInt(kb.nextLine()));
    }
    
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("---------------XUAT THONG TIN----------------");
        System.out.println("-> Suc chua cua phong: " + getCapacity());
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
        System.out.print("- Nhap suc chua cua phong: ");
        setCapacity(Integer.parseInt(kb.nextLine()));
    }
    
    @Override
    public double calculateCost(){
        double kq = getBaseCost();
        if(getCapacity() > 50){
            return kq * 1.2;
        }
        return kq;
    }
    
}
