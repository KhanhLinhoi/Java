package Class;

import java.util.Scanner;

public class Bao extends TaiLieu {
	// thuoc tinh
	private String ngayPhatHanh116;

	// phuong thuc
	// ham khoi tao khong doi so
	public Bao() {

	}

	// ham khoi tao co doi so
	public Bao(String maTaiLieu116, String tenNXB116, int soBanPhatHanh116, String ngayPhatHanh116) {
		super(maTaiLieu116, tenNXB116, soBanPhatHanh116);
		this.ngayPhatHanh116 = ngayPhatHanh116;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc116) {
		super.nhapThongTin(sc116);
		System.out.print("\tNhap ngay phat hanh: ");
		ngayPhatHanh116 = sc116.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tNgay phat hanh: " + ngayPhatHanh116);
	}
}
