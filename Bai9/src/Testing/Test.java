package Testing;

import java.util.Scanner;
import Class.QuanLy;

public class Test {
	public static void main(String[] args) {
		Scanner sc_116 = new Scanner(System.in);

		QuanLy ql_116 = new QuanLy();

		ql_116.nhapDanhSach(sc_116);

		System.out.println("Danh sach sinh vien tra sach vao cuoi thang:");
		ql_116.hienThiDanhSachTraCuoiThang();

		sc_116.close();
	}
}
