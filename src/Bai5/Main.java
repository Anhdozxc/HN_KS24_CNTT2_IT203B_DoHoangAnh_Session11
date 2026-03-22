package Bai5;
import Bai5.dao.DoctorDAO;
import Bai5.model.Doctor;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n MENU ");
            System.out.println("1. Xem danh sách bác sĩ");
            System.out.println("2. Thêm bác sĩ");
            System.out.println("3. Thống kê chuyên khoa");
            System.out.println("4. Thoát");

            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    ArrayList<Doctor> list = DoctorDAO.getAll();
                    for (Doctor d : list) {
                        System.out.println(d.id + " - " + d.name + " - " + d.specialty);
                    }
                    break;

                case 2:
                    System.out.print("Nhập mã: ");
                    String id = sc.nextLine();

                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập chuyên khoa: ");
                    String sp = sc.nextLine();
                    Doctor d = new Doctor(id, name, sp);
                    DoctorDAO.insert(d);
                    break;
                case 3:
                    DoctorDAO.countBySpecialty();
                    break;
                case 4:
                    System.out.println("Thoát chương trình!");
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}