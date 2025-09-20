package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
	// thuoc tinh
	private ArrayList<TaiLieu> dstl116;

	// phuong thuc
	// ham khoi tao
	public QuanLySach() {
		dstl116 = new ArrayList<TaiLieu>(10);
	}

	// them moi 1 tai lieu
	public void themTaiLieu(TaiLieu tl116) {
		dstl116.add(tl116);
	}

	// nhap danh sach tai lieu
	public void nhapDanhSachTL(Scanner sc116) {
		int chon116;
		String stop116;
		TaiLieu tl116;

		do {
			System.out.print("Chon loai tai lieu (1-Sach; 2-TapChi; 3-Bao): ");
			chon116 = sc116.nextInt();
			sc116.nextLine();

			switch (chon116) {
			case 1:
				tl116 = new Sach();
				break;
			case 2:
				tl116 = new TapChi();
				break;
			case 3:
				tl116 = new Bao();
				break;

			default:
				tl116 = new Sach();
				break;
			}

			tl116.nhapThongTin(sc116);
			themTaiLieu(tl116);

			System.out.print("\nBan co muon nhap vao nua hay khong (c/k): ");
			stop116 = sc116.nextLine();
		} while (stop116.equals("c"));
	}

	// tim kiem theo ma tai lieu
	public void timMaTL(String maTL116) {
		for (TaiLieu tl116 : dstl116) {
			if (maTL116.equals(tl116.getMaTaiLieu())) {
				tl116.hienThiThongTin();
			}
		}
	}

	// tim kiem theo loai tai lieu
	public void timLoaiTL(String loai116) {
		for (TaiLieu tl116 : dstl116) {
			if (loai116.equals("Sach") && (tl116 instanceof Sach)) {
				tl116.hienThiThongTin();
			} else if (loai116.equals("TapChi") && (tl116 instanceof TapChi)) {
				tl116.hienThiThongTin();
			} else if (loai116.equals("Bao") && (tl116 instanceof Bao)) {
				tl116.hienThiThongTin();
			}
		}
	}
}
