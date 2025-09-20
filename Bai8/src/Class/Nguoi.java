package Class;

import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	protected String hoTen_116;
	protected String ngaySinh_116;
	protected String queQuan_116;

	// phuong thuc
	// ham khoi tao khong so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen_116, String ngaySinh_116, String queQuan_116) {
		this.hoTen_116 = hoTen_116;
		this.ngaySinh_116 = ngaySinh_116;
		this.queQuan_116 = queQuan_116;
	}

	// ham nhap thong tin
	public void nhapThongTin_116(Scanner sc_116) {
		System.out.print("\tNhap ho ten: ");
		hoTen_116 = sc_116.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_116 = sc_116.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan_116 = sc_116.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin_116() {
		System.out.println("\tHo ten: " + hoTen_116);
		System.out.println("\tNgay sinh: " + ngaySinh_116);
		System.out.println("\tQue quan: " + queQuan_116);
	}
}
