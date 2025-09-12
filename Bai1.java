class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public void hienThi() {
        System.out.println("Hình chữ nhật:");
        System.out.println("Chiều dài: " + chieuDai);
        System.out.println("Chiều rộng: " + chieuRong);
        System.out.println("Chu vi: " + tinhChuVi());
        System.out.println("Diện tích: " + tinhDienTich());
    }
}

public class Bai1 {
    public static void main(String[] args) {
        HinhChuNhat h1 = new HinhChuNhat(4, 3);
        HinhChuNhat h2 = new HinhChuNhat(5.5, 2.5);
        HinhChuNhat h3 = new HinhChuNhat(10, 7);
        h1.hienThi();
        h2.hienThi();
        h3.hienThi();
    }
}
