public class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;

    private static int soLuong = 0;

    public SinhVien() {
        soLuong++;
    }

    public void setThongTin(String maSV, String hoTen, int tuoi) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
    }

    public void hienThiThongTin() {
        System.out.println("Mã SV: " + maSV);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Tuổi: " + tuoi);
    }

    public static void hienThiSoLuong() {
        System.out.println("Tổng số sinh viên: " + soLuong);
    }
}

class Main {
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien();
        sv1.setThongTin("SV001", "Vuong Sy Tuyen", 19);

        SinhVien sv2 = new SinhVien();
        sv2.setThongTin("SV002", "Nguyen Thi Van Trinh", 19);

        sv1.hienThiThongTin();
        sv2.hienThiThongTin();

        SinhVien.hienThiSoLuong();
    }
}
