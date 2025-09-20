package Class;

import java.util.Scanner;

public class KhachTro extends Nguoi {
	// thuoc tinh
	private int soNgayTro_116;
	private String loaiPhong_116;
	private double giaPhong_116;

	// phuong thuc
	// ham khoi tao khong doi so
	public KhachTro() {

	}

	// ham khoi tao co doi so
	public KhachTro(String hoTen_116, int CMND_116, int soNgayTro_116, String loaiPhong_116, double giaPhong_116) {
	    this.hoTen_116 = hoTen_116;
	    this.CMND_116 = CMND_116;
	    this.soNgayTro_116 = soNgayTro_116;
	    this.loaiPhong_116 = loaiPhong_116;
	    this.giaPhong_116 = giaPhong_116;
	}


	// ham nhap
	public void nhapThongTin(Scanner sc_116) {
		super.nhapThongTin(sc_116);

		System.out.print("\tNhap so ngay tro: ");
		soNgayTro_116 = sc_116.nextInt();
		sc_116.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong_116 = sc_116.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong_116 = sc_116.nextDouble();
		sc_116.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo ngay tro: " + soNgayTro_116);
		System.out.println("\tLoai phong: " + loaiPhong_116);
		System.out.println("\tGia phong: " + giaPhong_116);
	}

	// ham lay ra thong tin so ngay tro
	public int getSoNgayTro() {
		return soNgayTro_116;
	}

	// ham lay thong tin gia phong
	public double getGiaPhong() {
		return giaPhong_116;
	}
}
