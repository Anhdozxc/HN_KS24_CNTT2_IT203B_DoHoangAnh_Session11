package Bai6;
import Bai6.model.Appointment;
import Bai6.repository.AppointmentRepository;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm lịch khám");
            System.out.println("2. Cập nhật");
            System.out.println("3. Xóa");
            System.out.println("4. Xem tất cả");
            System.out.println("5. Tìm theo ID");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Tên bệnh nhân: ");
                    String name = sc.nextLine();

                    System.out.print("Ngày (yyyy-mm-dd): ");
                    String date = sc.nextLine();

                    System.out.print("Bác sĩ: ");
                    String doctor = sc.nextLine();

                    System.out.print("Trạng thái: ");
                    String status = sc.nextLine();

                    Appointment a = new Appointment(name, date, doctor, status);
                    AppointmentRepository.addAppointment(a);
                    break;

                case 2:
                    System.out.print("ID cần sửa: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Tên mới: ");
                    String name2 = sc.nextLine();

                    System.out.print("Ngày mới: ");
                    String date2 = sc.nextLine();

                    System.out.print("Bác sĩ mới: ");
                    String doctor2 = sc.nextLine();

                    System.out.print("Trạng thái mới: ");
                    String status2 = sc.nextLine();

                    Appointment a2 = new Appointment(idUpdate, name2, date2, doctor2, status2);
                    AppointmentRepository.updateAppointment(a2);
                    break;

                case 3:
                    System.out.print("ID cần xóa: ");
                    int idDel = sc.nextInt();
                    AppointmentRepository.deleteAppointment(idDel);
                    break;

                case 4:
                    AppointmentRepository.getAllAppointments();
                    break;

                case 5:
                    System.out.print("Nhập ID: ");
                    int idFind = sc.nextInt();
                    AppointmentRepository.getAppointmentById(idFind);
                    break;

                case 6:
                    System.out.println("Thoát!");
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}