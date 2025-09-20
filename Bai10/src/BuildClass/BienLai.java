package BuildClass;

import java.util.Scanner;

public class BienLai extends KhachHang {
	// Thuoc tinh
	private int chiSoMoi_116;
	private int chiSoCu_116;
	private double tien_116;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public BienLai() {

	}

	// Ham khoi tao co doi so
	public BienLai(int chiSoMoi_116, int chiSoCu_116, double tien_116) {
		this.chiSoMoi_116 = chiSoMoi_116;
		this.chiSoCu_116 = chiSoCu_116;
		this.tien_116 = tien_116;
	}

	public BienLai(String tenChuHo_116, int chiSoMoi_116, int chiSoCu_116, double tien_116) {
		this.tenChuHo_116 = tenChuHo_116;
		this.chiSoMoi_116 = chiSoMoi_116;
		this.chiSoCu_116 = chiSoCu_116;
		this.tien_116 = tien_116;
	}

	// Ham nhap
	public void nhapThongTin(Scanner sc_116) {
		super.nhapThongTin(sc_116);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi_116 = sc_116.nextInt();
		sc_116.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu_116 = sc_116.nextInt();
		sc_116.nextLine();
		tien_116 = (chiSoMoi_116 - chiSoCu_116) * 750;
	}

	// Ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi_116);
		System.out.println("\tChi so cu: " + chiSoCu_116);
		System.out.println("\tTien: : " + tien_116);
	}
}
