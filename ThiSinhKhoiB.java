package thisinh;

public class ThiSinhKhoiB extends ThiSinh {
    private final String[] monThi248 = {"Toán", "Hoá", "Sinh"};

    public ThiSinhKhoiB(String soBaoDanh248, String hoTen248, String diaChi248, String uuTien248) {
        super(soBaoDanh248, hoTen248, diaChi248, uuTien248);
    }

    @Override
    public void hienThiThongTin248() {
        super.hienThiThongTin248();
        System.out.println("Khối B, Môn thi: " + String.join(", ", monThi248));
    }
}
