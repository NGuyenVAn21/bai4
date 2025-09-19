package thisinh;

import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
    private ArrayList<ThiSinh> dsThiSinh248 = new ArrayList<>();
    private Scanner sc248 = new Scanner(System.in);

    // Nhập thông tin thí sinh
    public void nhapThiSinh248() {
        System.out.println("Chọn khối dự thi: 1.Khối A  2.Khối B  3.Khối C");
        int loai = Integer.parseInt(sc248.nextLine());

        System.out.print("Nhập số báo danh: ");
        String sbd = sc248.nextLine();
        System.out.print("Nhập họ tên: ");
        String hoTen = sc248.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String diaChi = sc248.nextLine();
        System.out.print("Nhập diện ưu tiên: ");
        String uuTien = sc248.nextLine();

        switch (loai) {
            case 1:
                dsThiSinh248.add(new ThiSinhKhoiA(sbd, hoTen, diaChi, uuTien));
                break;
            case 2:
                dsThiSinh248.add(new ThiSinhKhoiB(sbd, hoTen, diaChi, uuTien));
                break;
            case 3:
                dsThiSinh248.add(new ThiSinhKhoiC(sbd, hoTen, diaChi, uuTien));
                break;
            default:
                System.out.println("Loại không hợp lệ!");
        }
    }

    // Hiển thị tất cả thí sinh
    public void hienThiTatCa248() {
        for (ThiSinh ts : dsThiSinh248) {
            ts.hienThiThongTin248();
            System.out.println("--------------------");
        }
    }

    // Tìm kiếm theo số báo danh
    public void timKiemTheoSBD248(String sbd) {
        for (ThiSinh ts : dsThiSinh248) {
            if (ts.getSoBaoDanh248().equalsIgnoreCase(sbd)) {
                ts.hienThiThongTin248();
                return;
            }
        }
        System.out.println("Không tìm thấy thí sinh có SBD: " + sbd);
    }

    public static void main(String[] args) {
        TuyenSinh ql = new TuyenSinh();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== MENU TUYỂN SINH =====");
            System.out.println("1. Nhập thí sinh");
            System.out.println("2. Hiển thị tất cả thí sinh");
            System.out.println("3. Tìm kiếm theo số báo danh");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    ql.nhapThiSinh248();
                    break;
                case 2:
                    ql.hienThiTatCa248();
                    break;
                case 3:
                    System.out.print("Nhập số báo danh: ");
                    String sbd = sc.nextLine();
                    ql.timKiemTheoSBD248(sbd);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
