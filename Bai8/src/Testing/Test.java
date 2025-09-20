package Testing;

import java.util.Scanner;
import Class.QuanLy;

public class Test {

	public static void main(String[] args) {
		Scanner sc_116 = new Scanner(System.in);

		QuanLy ql_116 = new QuanLy();

		ql_116.nhapDanhSach_116(sc_116);

		System.out.println("Danh sach nhung can bo co luong >= 8 trieu la:");
		ql_116.timKiem_116(8000000);

		sc_116.close();
	}

}
