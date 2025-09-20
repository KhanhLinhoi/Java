package BuildClass;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	// Thuoc tinh
	private ArrayList<BienLai> ds_116;

	// Phuong thuc
	// Ham khoi tao
	public QuanLy() {
		ds_116 = new ArrayList<BienLai>(10);
	}

	// Ham them bien lai vao danh sach
	public void themBienLai(BienLai bienLai_116) {
		ds_116.add(bienLai_116);
	}

	// Ham nhap danh sach
	public void nhapDanhSach(Scanner sc_116) {
		BienLai bienLai_116;
		System.out.print("Nhap vao so luong bien lai: ");
		int n_116 = sc_116.nextInt();
		sc_116.nextLine();
		System.out.println("Nhap vao danh sach bien lai:");
		for (int i_116 = 0; i_116 < n_116; i_116++) {
			System.out.println("Bien lai thu " + (i_116 + 1) + " la:");
			bienLai_116 = new BienLai();
			bienLai_116.nhapThongTin(sc_116);

			themBienLai(bienLai_116);
		}
	}

	// Ham hien thi danh sach
	public void hienThiDanhSach() {
		for (int i_116 = 0; i_116 < ds_116.size(); i_116++) {
			System.out.println("Bien lai thu " + (i_116 + 1) + " la:");
			ds_116.get(i_116).hienThiThongTin();
			System.out.println();
		}
	}
}
