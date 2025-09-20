package Class;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
	// thuoc tinh
	private int soNguoi_116;
	private int soNha_116;
	private Nguoi[] list_116; // list la mang danh sach chua cac thanh vien trong ho

	// phuong thuc
	// ham khoi tao khong doi so
	public HoDan() {
		list_116 = new Nguoi[10];
	}

	// ham khoi tao co doi so
	public HoDan(String hoTen_116, Date ngaySinh_116, String ngheNghiep_116, int soNguoi_116, int soNha_116) {
		super(hoTen_116, ngaySinh_116, ngheNghiep_116);
		this.soNguoi_116 = soNguoi_116;
		this.soNha_116 = soNha_116;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc_116) {
		System.out.print("\tNhap so nguoi: ");
		soNguoi_116 = sc_116.nextInt();
		sc_116.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_116 = sc_116.nextInt();
		sc_116.nextLine();
		System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi_116; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_116[i] = new Nguoi();
			list_116[i].nhapThongTin(sc_116);
		}
	}

	// hien thi
	public void hienThiThongTin() {
		System.out.println("\tSo nguoi: " + soNguoi_116);
		System.out.println("\tSo nha: " + soNha_116);
		System.out.println("\tThong tin cua tung nguoi trong gia dinh:");
		for (int i = 0; i < soNguoi_116; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_116[i].hienThiThongTin();
		}
	}

	// ham lay ra thanh vien trong ho dan
	public Nguoi[] getList_116() {
		return list_116;
	}

	// ham lay ra so thanh vien trong ho gia dinh
	public int getSoNguoi_116() {
		return soNguoi_116;
	}
}
