package thisinh;

public class ThiSinh {
    protected String soBaoDanh248;
    protected String hoTen248;
    protected String diaChi248;
    protected String uuTien248;

    public ThiSinh(String soBaoDanh248, String hoTen248, String diaChi248, String uuTien248) {
        this.soBaoDanh248 = soBaoDanh248;
        this.hoTen248 = hoTen248;
        this.diaChi248 = diaChi248;
        this.uuTien248 = uuTien248;
    }

    public String getSoBaoDanh248() {
        return soBaoDanh248;
    }

    public void hienThiThongTin248() {
        System.out.println("SBD: " + soBaoDanh248);
        System.out.println("Họ tên: " + hoTen248);
        System.out.println("Địa chỉ: " + diaChi248);
        System.out.println("Ưu tiên: " + uuTien248);
    }
}
