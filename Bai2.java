class TaiKhoan {
    String soTK;
    String chuTK;
    double soDu;

    static double laiSuat = 0.05; // 5%

    TaiKhoan(String soTK, String chuTK, double soDu) {
        this.soTK = soTK;
        this.chuTK = chuTK;
        this.soDu = soDu;
    }

    void napTien(double soTien) {
        soDu = soDu + soTien;
        System.out.println("Đã nạp " + soTien + " vào tài khoản " + soTK);
    }

    void rutTien(double soTien) {
        if (soTien <= soDu) {
            soDu = soDu - soTien;
            System.out.println("Đã rút " + soTien + " từ tài khoản " + soTK);
        } else {
            System.out.println("Số dư không đủ để rút!");
        }
    }

    void tinhLaiMotThang() {
        double tienLai = soDu * (laiSuat / 12);
        soDu = soDu + tienLai;
    }

    void hienThi() {
        System.out.println("Số TK: " + soTK + " | Chủ TK: " + chuTK + " | Số dư: " + soDu);
    }

    static void doiLaiSuat(double ls) {
        laiSuat = ls;
    }

    static void hienThiLaiSuat() {
        System.out.println("Lãi suất năm hiện tại: " + laiSuat);
    }
}

public class Bai2 {
    public static void main(String[] args) {
        TaiKhoan tk1 = new TaiKhoan("001", "Nguyen Van A", 5000);
        TaiKhoan tk2 = new TaiKhoan("002", "Tran Thi B", 10000);
        TaiKhoan tk3 = new TaiKhoan("003", "Le Van C", 2000);

        tk1.napTien(2000);
        tk2.rutTien(3000);
        tk3.tinhLaiMotThang();

        System.out.println("\n--- Danh sách tài khoản ---");
        tk1.hienThi();
        tk2.hienThi();
        tk3.hienThi();

        TaiKhoan.doiLaiSuat(0.06);
        TaiKhoan.hienThiLaiSuat();
    }
}
