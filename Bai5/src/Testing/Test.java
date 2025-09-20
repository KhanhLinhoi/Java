package Testing;

import java.util.Scanner;

import Class.KhuPho;

public class Test {

	public static void main(String[] args) {
		Scanner sc_116 = new Scanner(System.in);

		KhuPho qlkp_116 = new KhuPho();

		qlkp_116.nhapDanhSach(sc_116);

		System.out.println("Danh sach ho dan co nguoi 80 tuoi la:");
		qlkp_116.timKiemThongTin();
	}

}
