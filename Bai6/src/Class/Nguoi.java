package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	protected String hoTen_116;
	protected Date ngaySinh_116;
	protected int CMND_116;

	// phuong thuc
	// ham khoi tao khong doi so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen_116, Date ngaySinh_116, int CMND_116) {
		this.hoTen_116 = hoTen_116;
		this.ngaySinh_116 = ngaySinh_116;
		this.CMND_116 = CMND_116;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc_116) {
		System.out.print("\tNhap ho ten: ");
		hoTen_116 = sc_116.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate_116 = sc_116.nextLine();
		ngaySinh_116 = strToDate(strDate_116);
		System.out.print("\tNhap CMND: ");
		CMND_116 = sc_116.nextInt();
	}

	private Date strToDate(String strDate_116) {
		Date date_116 = null;
		SimpleDateFormat sdf_116 = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date_116 = sdf_116.parse(strDate_116);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date_116;
	}

	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_116);
		System.out.println("\tNgay sinh: " + ngaySinh_116);
		System.out.println("\tCMND: " + CMND_116);
	}

	// ham lay ra thong tin CMND
	public int getCMND() {
		return CMND_116;
	}
}
