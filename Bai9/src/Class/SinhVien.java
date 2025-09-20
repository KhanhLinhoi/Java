package Class;

import java.util.Scanner;

public class SinhVien {
	// thuộc tính
	protected String hoTen_116;
	protected String maSV_116;
	protected String ngaySinh_116;
	protected String lop_116;

	// constructor
	public SinhVien() {}

	public SinhVien(String hoTen_116, String maSV_116, String ngaySinh_116, String lop_116) {
		this.hoTen_116 = hoTen_116;
		this.maSV_116 = maSV_116;
		this.ngaySinh_116 = ngaySinh_116;
		this.lop_116 = lop_116;
	}

	// nhập
	public void nhapThongTin(Scanner sc_116) {
		System.out.print("\tNhap ho ten: ");
		hoTen_116 = sc_116.nextLine();

		System.out.print("\tNhap ma sinh vien: ");
		maSV_116 = sc_116.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_116 = sc_116.nextLine();

		System.out.print("\tNhap lop: ");
		lop_116 = sc_116.nextLine();
	}

	// hiển thị
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_116);
		System.out.println("\tNgay sinh: " + ngaySinh_116);
		System.out.println("\tMa sinh vien: " + maSV_116);
		System.out.println("\tLop: " + lop_116);
	}
}
