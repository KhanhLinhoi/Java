package Class;

import java.util.Scanner;

public class HocSinh extends Nguoi {
    private String lop_116;
    private String khoaHoc_116;
    private String kyHoc_116;

    public HocSinh() {
    }

    public HocSinh(String hoTen_116, String lop_116, String khoaHoc_116, String kyHoc_116) {
        this.hoTen_116 = hoTen_116;
        this.lop_116 = lop_116;
        this.khoaHoc_116 = khoaHoc_116;
        this.kyHoc_116 = kyHoc_116;
    }

    public void nhapThongTin(Scanner sc_116) {
        super.nhapThongTin(sc_116);

        System.out.print("\tNhap lop: ");
        lop_116 = sc_116.nextLine();

        System.out.print("\tNhap khoa hoc: ");
        khoaHoc_116 = sc_116.nextLine();

        System.out.print("\tNhap ky hoc: ");
        kyHoc_116 = sc_116.nextLine();
    }

    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("\tLop: " + lop_116);
        System.out.println("\tKhoa hoc: " + khoaHoc_116);
        System.out.println("\tKy hoc: " + kyHoc_116);
    }

    public String getLop() {
        return lop_116;
    }
}
