package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
	// thuoc tinh
	private ArrayList<KhachTro> ds_116;

	// phuong thuc
	// ham khoi tao
	public KhachSan() {
		ds_116 = new ArrayList<KhachTro>(10);
	}

	// ham them khach tro vao khach san
	public void themKhachTro(KhachTro kt_116) {
		ds_116.add(kt_116);
	}

	// ham nhap danh sach
	public void nhapDanhSach(Scanner sc_116) {
		KhachTro khach_116;

		System.out.print("Nhap vao so luong khach: ");
		int n_116 = sc_116.nextInt();
		sc_116.nextLine();

		System.out.println("Nhap vao thong tin khach tro:");
		for (int i = 0; i < n_116; i++) {
			System.out.println("Khach tro thu " + (i + 1) + " la:");
			khach_116 = new KhachTro();
			khach_116.nhapThongTin(sc_116);
			themKhachTro(khach_116);
		}
	}

	// ham hien thi
	public void hienThiDanhSach() {
		for (KhachTro khach_116 : ds_116) {
			khach_116.hienThiThongTin();
		}
	}

	// ham tinh tien
	public double tinhTien(int CMND_116) {
		double tien_116 = 0;

		for (KhachTro khach_116 : ds_116) {
			if (khach_116.getCMND() == CMND_116) {
				tien_116 = khach_116.getSoNgayTro() * khach_116.getGiaPhong();
			}
		}

		return tien_116;
	}
}
