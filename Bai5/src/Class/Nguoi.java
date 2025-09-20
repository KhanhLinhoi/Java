package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	private String hoTen_116;
	private Date ngaySinh_116;
	private String ngheNghiep_116;

	// phuong thuc
	// ham khoi tao khong doi so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen_116, Date ngaySinh_116, String ngheNghiep_116) {
		this.hoTen_116 = hoTen_116;
		this.ngaySinh_116 = ngaySinh_116;
		this.ngheNghiep_116 = ngheNghiep_116;
	}

	// nhap cac thong tung nguoi trong ho gia dinh
	public void nhapThongTin(Scanner sc_116) {
		System.out.print("\tNhap ho ten: ");
		hoTen_116 = sc_116.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate_116 = sc_116.nextLine();
		ngaySinh_116 = strToDate_116(strDate_116);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep_116 = sc_116.nextLine();
	}

	// ham thuc hien chuyen string sang date
	private Date strToDate_116(String strDate_116) {
		Date date_116 = null;

		SimpleDateFormat sdf_116 = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date_116 = sdf_116.parse(strDate_116);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date_116;
	}

	// hien thi ra tung nguoi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_116);
		System.out.println("\tNgay sinh: " + dateToString_116(ngaySinh_116));
		System.out.println("\tNghe nghiep: " + ngheNghiep_116);
	}

	// ham chuyen dinh dang tu date sang String
	private String dateToString_116(Date date_116) {
		SimpleDateFormat sdf_116 = new SimpleDateFormat("dd-MM-yyyy");

		String strDate_116 = sdf_116.format(date_116);

		return strDate_116;
	}

	// ham lay thong tin ve ngay sinh
	public Date getNgaySinh() {
		return ngaySinh_116;
	}
}
