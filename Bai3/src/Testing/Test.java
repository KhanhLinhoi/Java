package Testing;

import java.util.Scanner;

import Class.QuanLySach;

public class Test {

	public static void main(String[] args) {
		Scanner sc116 = new Scanner(System.in);

		QuanLySach qls116 = new QuanLySach();

		qls116.nhapDanhSachTL(sc116);

		System.out.print("\n\nNhap vao loai tai lieu can tim: ");
		String loai116 = sc116.nextLine();
		qls116.timLoaiTL(loai116);

		System.out.print("\n\nNhap vao ma tai lieu can tim: ");
		String maTL116 = sc116.nextLine();
		qls116.timMaTL(maTL116);

		sc116.close();
	}

}
