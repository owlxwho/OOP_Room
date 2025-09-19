
package Baitap_OOP_Room;

import java.util.*;
public class RoomList {
    ArrayList<Room> roomList = new ArrayList<>();
    
    public void addRoom(Room room){
        room.addRoom();
        roomList.add(room);
        System.out.println("-> Da them thanh cong!");
    }
    
    public void displayAllRooms(){
        if(roomList.size() == 0){
            System.out.println("-> Danh sach rong!!");
        }else{
            for(int i = 0; i<roomList.size(); i++){
                roomList.get(i).displayDetails();
                System.out.println("-> Gia tien phong sau tinh toan: " + roomList.get(i).calculateCost());
            }
        }
    }
    
    public boolean updateRoomById(String id){
        Room room = findRoomById(id);
        if(room != null){
            room.updateRoom();
            System.out.println("-> Da cap nhap id phong thanh cong!");
            return true;
        }else{
            System.out.println("-> Khong tim thay id phong!");
            return false;
        }
    }
    
    public boolean deleteRoomById(String id){
        Room room = findRoomById(id);
        if(room != null){
            roomList.remove(room);
            System.out.println("-> Da xoa id phong!");
            return true;
        }else{
            System.out.println("-> Khong tim thay id phong!");
            return false;
        }
    }
    
    public Room findRoomById(String id){
        for(int i = 0; i<roomList.size(); i++){
            if(roomList.get(i).getId().equalsIgnoreCase(id)){
                roomList.get(i).displayDetails();
                return roomList.get(i);
            }else{
                System.out.println("-> Khong tim thay id phong!");
            }
        }
        return null;
    }
    
    public Room findMostExpensiveRoom(){
        int max = 0;
        for(int i = 0; i<roomList.size(); i++){
            if(roomList.get(i).calculateCost() > roomList.get(max).calculateCost()){
                max = i;
            }
        }
        System.out.println("-> Gia tien phong cua " + roomList.get(max).getName() + " cao nhat " + " voi gia tien la: " + roomList.get(max).calculateCost());
        return null;
    }
    
    public void countRooms(){
        int countMeetingRoom = 0;
        int countBedRoom = 0;
        for(int i = 0; i<roomList.size(); i++){
            if(roomList.get(i) instanceof MeetingRoom){
                countMeetingRoom++;
            }else if(roomList.get(i) instanceof BedRoom){
                countBedRoom++;
            }
        }
        System.out.println("-> Tong so phong hop la: " + countMeetingRoom);
        System.out.println("-> Tong so phong ngu la: " + countBedRoom);
    }
    
}
