package Class;

import java.util.Scanner;

public class TapChi extends TaiLieu {
	// thuoc tinh
	private int soPhatHanh116;
	private int thangPhatHanh116;

	// phuong thuc
	// ham khoi tao khong doi so
	public TapChi() {

	}

	// ham khoi tao co doi so
	public TapChi(String maTaiLieu116, String tenNXB116, int soBanPhatHanh116, int soPhatHanh116, int thangPhatHanh116) {
		super(maTaiLieu116, tenNXB116, soBanPhatHanh116);
		this.soPhatHanh116 = soPhatHanh116;
		this.thangPhatHanh116 = thangPhatHanh116;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc116) {
		super.nhapThongTin(sc116);
		System.out.print("\tNhap so phat hanh: ");
		soPhatHanh116 = sc116.nextInt();
		System.out.print("\tNhap thang phat hanh: ");
		thangPhatHanh116 = sc116.nextInt();
		sc116.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo phat hanh: " + soPhatHanh116);
		System.out.println("\tThang phat hanh: " + thangPhatHanh116);
	}
}
