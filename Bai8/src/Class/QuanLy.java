package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	// thuoc tinh
	private ArrayList<CBGV> ds_116;

	// phuong thuc
	// ham khoi tao
	public QuanLy() {
		ds_116 = new ArrayList<CBGV>(10);
	}

	// ham them can bo vao danh sach
	public void themCBGV_116(CBGV canBo_116) {
		ds_116.add(canBo_116);
	}

	// ham nhap vao danh sach
	public void nhapDanhSach_116(Scanner sc_116) {
		CBGV canBo_116;

		System.out.print("Nhap vao so luong can bo: ");
		int n_116 = sc_116.nextInt();
		sc_116.nextLine();

		System.out.println("Nhap vao danh sach:");
		for (int i_116 = 0; i_116 < n_116; i_116++) {
			System.out.println("Can bo thu " + (i_116 + 1) + " la:");
			canBo_116 = new CBGV();
			canBo_116.nhapThongTin_116(sc_116);
			themCBGV_116(canBo_116);
		}
	}

	// ham hien thi danh sach
	public void hienThiDanhSach_116() {
		for (CBGV cb_116 : ds_116) {
			cb_116.hienThiThongTin_116();
		}
	}

	// ham tim kiem
	public void timKiem_116(double luong_116) {
		for (CBGV cb_116 : ds_116) {
			if (cb_116.getLuongThucLinh_116() >= luong_116) {
				cb_116.hienThiThongTin_116();
			}
		}
	}
}
