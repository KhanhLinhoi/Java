package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien {
	// thuộc tính
	private int soMuon_116;
	private Date ngayMuon_116;
	private Date hanTra_116;
	private String soHieu_116;

	// constructor
	public TheMuon() {}

	public TheMuon(int soMuon_116, Date ngayMuon_116, String soHieu_116) {
		this.soMuon_116 = soMuon_116;
		this.ngayMuon_116 = ngayMuon_116;
		this.soHieu_116 = soHieu_116;
	}

	// nhập
	public void nhapThongTin(Scanner sc_116) {
		super.nhapThongTin(sc_116);

		System.out.print("\tNhap so muon: ");
		soMuon_116 = sc_116.nextInt();
		sc_116.nextLine();

		System.out.print("\tNhap ngay muon (dd-MM-yyyy): ");
		String strNgayMuon_116 = sc_116.nextLine();
		ngayMuon_116 = strToDate(strNgayMuon_116);

		String strNgayTra_116 = "31-12-2020";
		hanTra_116 = strToDate(strNgayTra_116);

		System.out.print("\tNhap so hieu: ");
		soHieu_116 = sc_116.nextLine();
	}

	private Date strToDate(String strNgay_116) {
		Date date_116 = null;
		SimpleDateFormat sdf_116 = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date_116 = sdf_116.parse(strNgay_116);
		} catch (ParseException e_116) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date_116;
	}

	// hiển thị
	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo phieu muon: " + soMuon_116);
		System.out.println("\tNgay muon: " + ngayMuon_116);
		System.out.println("\tHan tra: " + hanTra_116);
		System.out.println("\tSo hieu: " + soHieu_116);
	}

	// getter
	public Date getHanTra() {
		return hanTra_116;
	}
}
