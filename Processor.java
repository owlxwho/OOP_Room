
package Baitap_OOP_Room;

import java.util.*;
public class Processor {
    public static void main(String[] args) {
        RoomList roomList = new RoomList();
        Scanner kb = new Scanner(System.in);
        int cnt = 0;
        
        do{
            System.out.println("--------------Menu--------------");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("1. Them phong hop");
            System.out.println("2. Them phong ngu");
            System.out.println("3. Cap nhap phong bang ID");
            System.out.println("4. Xoa phong bang ID");
            System.out.println("5. Tim kiem phong bang ID");
            System.out.println("6. Xuat danh sach phong");
            System.out.println("7. Tim kiem phong dat nhat");
            System.out.println("8. Dem so luong phong cua Phong hop va Phong ngu");
            System.out.print("- Chon chuc nang: ");
            cnt = Integer.parseInt(kb.nextLine());
            switch(cnt){
                case 1:
                    MeetingRoom mr = new MeetingRoom();
                    roomList.addRoom(mr);
                    break;
                case 2:
                    BedRoom br = new BedRoom();
                    roomList.addRoom(br);
                    break;
                case 3:
                    System.out.print("- Nhap id phong can cap nhap: ");
                    String id = kb.nextLine();
                    roomList.updateRoomById(id);
                    break;
                case 4:
                    System.out.print("- Nhap id phong can xóa: ");
                    id = kb.nextLine();
                    roomList.deleteRoomById(id);
                    break;
                case 5:
                    System.out.print("- Nhap id phong can tim: ");
                    id = kb.nextLine();
                    roomList.findRoomById(id);
                    break;
                case 6:
                    roomList.displayAllRooms();
                    break;
                case 7:
                    roomList.findMostExpensiveRoom();
                    break;
                case 8:
                    roomList.countRooms();
                    break;
                default:
                    System.out.println("Loi!");
                    break;
            }
            System.out.println("-> 1-Tiep tuc, 0-Thoat");
            cnt = Integer.parseInt(kb.nextLine());
        }while(cnt != 0);
    }
}
