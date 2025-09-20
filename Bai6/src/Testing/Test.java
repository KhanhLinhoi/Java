package Testing;

import java.util.Scanner;

import Class.KhachSan;

public class Test {

	public static void main(String[] args) {
		Scanner sc_116 = new Scanner(System.in);

		KhachSan ql_116 = new KhachSan();

		ql_116.nhapDanhSach(sc_116);

		System.out.print("Nhap vao khach tro can tinh tien: ");
		int cmnd_116 = sc_116.nextInt();

		System.out.println("==> Tong tien la: " + ql_116.tinhTien(cmnd_116));

		sc_116.close();
	}

}
