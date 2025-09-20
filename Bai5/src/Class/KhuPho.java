package Class;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class KhuPho {
	// thuoc tinh
	private ArrayList<HoDan> dshd_116;

	// phuong thuc
	// ham khoi tao
	public KhuPho() {
		dshd_116 = new ArrayList<HoDan>(10);
	}

	// ham them 1 ho dan
	public void themHoDan(HoDan hoDan_116) {
		dshd_116.add(hoDan_116);
	}

	// ham nhap vao danh sach ho dan
	public void nhapDanhSach(Scanner sc_116) {
		HoDan hoDan_116;

		System.out.print("Nhap vao so ho dan: ");
		int soHoDan_116 = sc_116.nextInt();
		sc_116.nextLine();

		System.out.println("Nhap vao thong tin cho tung ho dan:");
		for (int i = 0; i < soHoDan_116; i++) {
			System.out.println("Ho dan thu " + (i + 1) + " la:");
			hoDan_116 = new HoDan();
			hoDan_116.nhapThongTin(sc_116);
			themHoDan(hoDan_116);
		}
	}

	// ham hien thi danh sach
	public void hienThiDanhSach() {
		int n_116 = dshd_116.size();

		for (int i = 0; i < n_116; i++) {
			System.out.println("Ho dan thu " + (i + 1) + " la:");
			dshd_116.get(i).hienThiThongTin();
		}
	}

	// ham tim kiem thong tin
	public void timKiemThongTin() {
		// lay ra duoc nam hien tai
		Date now_116 = new Date();
		int namHienTai_116 = now_116.getYear() + 1900;

		Nguoi[] dstv_116 = null;

		for (HoDan hoDan_116 : dshd_116) {
			dstv_116 = hoDan_116.getList_116();
			for (int i = 0; i < hoDan_116.getSoNguoi_116(); i++) {
				if (namHienTai_116 - (dstv_116[i].getNgaySinh().getYear() + 1900) == 80) {
					hoDan_116.hienThiThongTin();
				}
			}
		}
	}
}
