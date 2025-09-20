package Class;

import java.util.Scanner;

public class TaiLieu {
	// thuoc tinh
	private String maTaiLieu116;
	private String tenNXB116;
	private int soBanPhatHanh116;

	// phuong thuc
	// ham khoi tao khong doi so
	public TaiLieu() {

	}

	// ham khoi tao co doi so
	public TaiLieu(String maTaiLieu116, String tenNXB116, int soBanPhatHanh116) {
		this.maTaiLieu116 = maTaiLieu116;
		this.tenNXB116 = tenNXB116;
		this.soBanPhatHanh116 = soBanPhatHanh116;
	}

	// nhap
	public void nhapThongTin(Scanner sc116) {
		System.out.print("\tNhap ma tai lieu: ");
		maTaiLieu116 = sc116.nextLine();
		System.out.print("\tNhap ten nha xuat ban: ");
		tenNXB116 = sc116.nextLine();
		System.out.print("\tNhap so ban phat hanh: ");
		soBanPhatHanh116 = sc116.nextInt();
		sc116.nextLine();
	}

	// hien thi
	public void hienThiThongTin() {
		System.out.println("\tMa tai lieu: " + maTaiLieu116);
		System.out.println("\tTen nha xuat ban: " + tenNXB116);
		System.out.println("\tSo ban phat hanh: " + soBanPhatHanh116);
	}

	// ham lay ra ma tai lieu
	public String getMaTaiLieu() {
		return maTaiLieu116;
	}
}
