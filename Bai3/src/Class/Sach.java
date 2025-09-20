package Class;

import java.util.Scanner;

public class Sach extends TaiLieu {
	// thuoc tinh
	private String tacGia116;
	private int soTrang116;

	// phuong thuc
	// ham khoi tao khong doi so
	public Sach() {

	}

	// ham khoi tao co doi so
	public Sach(String maTaiLieu116, String tenNXB116, int soBanPhatHanh116, String tacGia116, int soTrang116) {
		super(maTaiLieu116, tenNXB116, soBanPhatHanh116);
		this.tacGia116 = tacGia116;
		this.soTrang116 = soTrang116;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc116) {
		super.nhapThongTin(sc116);
		System.out.print("\tNhap tac gia: ");
		tacGia116 = sc116.nextLine();
		System.out.print("\tNhap so trang: ");
		soTrang116 = sc116.nextInt();
		sc116.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\ttac gia: " + tacGia116);
		System.out.println("\tSo trang: " + soTrang116);
	}
}
