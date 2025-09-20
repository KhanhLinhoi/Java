package Class;

import java.util.Scanner;

public class CBGV extends Nguoi {
	// thuoc tinh
	private double luongCung_116;
	private double thuong_116;
	private double phat_116;
	private double luongThucLinh_116;

	// phuong thuc
	// ham khoi tao khong doi so
	public CBGV() {

	}

	// ham nhap
	public void nhapThongTin_116(Scanner sc_116) {
		super.nhapThongTin_116(sc_116);

		System.out.print("\tNhap luong cung: ");
		luongCung_116 = sc_116.nextDouble();
		sc_116.nextLine();

		System.out.print("\tNhap thuong: ");
		thuong_116 = sc_116.nextDouble();
		sc_116.nextLine();

		System.out.print("\tNhap phat: ");
		phat_116 = sc_116.nextDouble();
		sc_116.nextLine();

		// tinh luong
		luongThucLinh_116 = luongCung_116 + thuong_116 - phat_116;
	}

	// ham hien thi thong tin
	public void hienThiThongTin_116() {
		super.hienThiThongTin_116();

		System.out.println("\tLuong cung: " + luongCung_116);
		System.out.println("\tThuong: " + thuong_116);
		System.out.println("\tPhat: " + phat_116);
		System.out.println("\tLuong thuc linh: " + luongThucLinh_116);
	}

	// ham lay ra thong tin ve luong thuc linh
	public double getLuongThucLinh_116() {
		return luongThucLinh_116;
	}
}
