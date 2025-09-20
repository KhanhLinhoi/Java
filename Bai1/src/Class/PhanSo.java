package Class;

import java.util.Scanner;

public class PhanSo {
	// thuoc tinh
	private int tuSo_116;
	private int mauSo_116;

	// phuong thuc
	// ham khoi tao khong doi so
	public PhanSo() {
		tuSo_116 = 0;
		mauSo_116 = 1;
	}

	// ham khoi tao co doi so
	public PhanSo(int tuSo_116, int mauSo_116) {
		this.tuSo_116 = tuSo_116;
		this.mauSo_116 = mauSo_116;
	}

	// ham nhap phan so
	public void nhapPS(Scanner sc_116) {
		int a_116;
		int b_116;

		do {
			System.out.print("\tNhap vao tu so: ");
			a_116 = sc_116.nextInt();

			System.out.print("\tNhap vao mau so: ");
			b_116 = sc_116.nextInt();

			// kiem tra
			if (b_116 == 0) {
				System.out.println("Mau so khong duoc bang 0. Hay nhap lai!");
			} else {
				tuSo_116 = a_116;
				mauSo_116 = b_116;
			}
		} while (b_116 == 0);
	}

	// ham hien thi
	public void hienThiPS() {
		if (tuSo_116 * mauSo_116 < 0) {
			System.out.println("\t-" + Math.abs(tuSo_116) + "/" + Math.abs(mauSo_116));
		} else {
			System.out.println("\t" + Math.abs(tuSo_116) + "/" + Math.abs(mauSo_116));
		}
	}

	// ham cong
	public PhanSo congPS(PhanSo ps2_116) {
		int a_116 = tuSo_116 * ps2_116.mauSo_116 + ps2_116.tuSo_116 * mauSo_116;
		int b_116 = mauSo_116 * ps2_116.mauSo_116;

		return new PhanSo(a_116, b_116);
	}

	// ham tru
	public PhanSo truPS(PhanSo ps2_116) {
		int a_116 = tuSo_116 * ps2_116.mauSo_116 - ps2_116.tuSo_116 * mauSo_116;
		int b_116 = mauSo_116 * ps2_116.mauSo_116;

		return new PhanSo(a_116, b_116);
	}

	// ham nhan
	public PhanSo nhanPS(PhanSo ps2_116) {
		int a_116 = tuSo_116 * ps2_116.tuSo_116;
		int b_116 = mauSo_116 * ps2_116.mauSo_116;

		return new PhanSo(a_116, b_116);
	}

	// ham chia
	public PhanSo chiaPS(PhanSo ps2_116) {
		int a_116 = tuSo_116 * ps2_116.mauSo_116;
		int b_116 = mauSo_116 * ps2_116.tuSo_116;

		return new PhanSo(a_116, b_116);
	}

	// ham tim uscln
	private int timUSCLN(int a_116, int b_116) {
		int r_116 = a_116 % b_116;

		while (r_116 != 0) {
			a_116 = b_116;
			b_116 = r_116;
			r_116 = a_116 % b_116;
		}

		return b_116;
	}

	// ham kiem tra phan so toi gian hay chua
	public boolean kiemTraToiGian() {
		if (timUSCLN(tuSo_116, mauSo_116) == 1) {
			return true;
		}
		return false;
	}

	// ham toi gian
	public void toiGianPS() {
		int x_116 = timUSCLN(tuSo_116, mauSo_116);

		tuSo_116 /= x_116;
		mauSo_116 /= x_116;
	}
}
