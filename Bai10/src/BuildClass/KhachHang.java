package BuildClass;

import java.util.Scanner;

public class KhachHang {
	// Thuoc tinh
	protected String tenChuHo_116;
	protected int soNha_116;
	protected String maCongTo_116;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public KhachHang() {

	}

	// Ham khoi tao co doi so
	public KhachHang(String tenChuHo_116, int soNha_116, String maCongTo_116) {
		this.tenChuHo_116 = tenChuHo_116;
		this.soNha_116 = soNha_116;
		this.maCongTo_116 = maCongTo_116;
	}

	// Ham nhap
	public void nhapThongTin(Scanner sc_116) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo_116 = sc_116.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_116 = sc_116.nextInt();
		sc_116.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo_116 = sc_116.nextLine();
	}

	// Hm hien thi
	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo_116);
		System.out.println("\tSo nha: " + soNha_116);
		System.out.println("\tMa cong to: " + maCongTo_116);
	}
}
