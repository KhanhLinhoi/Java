package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	// thuộc tính
	private ArrayList<TheMuon> ds_116;

	// hàm khởi tạo
	public QuanLy() {
		ds_116 = new ArrayList<TheMuon>(10);
	}

	// hàm thêm thẻ mượn
	public void themTheMuon(TheMuon theMuon_116) {
		ds_116.add(theMuon_116);
	}

	// hàm nhập danh sách
	public void nhapDanhSach(Scanner sc_116) {
		TheMuon theMuon_116;

		System.out.print("Nhap vao so luong the muon: ");
		int n_116 = sc_116.nextInt();
		sc_116.nextLine();

		System.out.println("Nhap vao danh sach:");
		for (int i_116 = 0; i_116 < n_116; i_116++) {
			System.out.println("The muon thu " + (i_116 + 1) + " la:");
			theMuon_116 = new TheMuon();
			theMuon_116.nhapThongTin(sc_116);
			themTheMuon(theMuon_116);
		}
	}

	// hàm hiển thị danh sách trả cuối tháng
	public void hienThiDanhSachTraCuoiThang() {
		for (TheMuon the_116 : ds_116) {
			if (the_116.getHanTra().getDate() == 31 || the_116.getHanTra().getDate() == 30) {
				the_116.hienThiThongTin();
			}
		}
	}
}
