package baitapbuoi8;

import java.util.Scanner;

public class BaiTapTinhTienGrab {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập loại xe");
		String loaiXe = scanner.nextLine();
		System.out.println("Nhập số km");
		double km = scanner.nextDouble();
		System.out.println("Nhập thời gian chờ");
		double thoiGianCho = scanner.nextDouble();
		System.out.println("Tổng số tiền phải trả là: " + tinhTongSoTienPhaiTra(loaiXe, km, thoiGianCho));
	}
	
	public static double tinhTongSoTienPhaiTra(String loaiXe, double km, double thoiGianCho) {
		double kq = 0;
		double giaChoTren3Phut=0;
		switch(loaiXe) {
			case "CAR":
				giaChoTren3Phut = 2000; 
				if(km <= 1) kq = km*8000;
				else if(km > 1 && km < 19) kq = 8000 + 7500*(km-1);
				else kq = 8000 + 7500*18 + 7000*(km-19);
				break;
			case "SUV":
				giaChoTren3Phut = 3000;
				if(km <= 1) kq = km*9000;
				else if(km > 1 && km < 19) kq = 9000 + 8500*(km-1);
				else kq = 9000 + 8500*18 + 8000*(km-19);
				break;
			case "BLACK":
				giaChoTren3Phut = 3500;
				if(km <= 1) kq = km*10000;
				else if(km > 1 && km < 19) kq = 10000 + 9500*(km-1);
				else kq = 10000 + 9500*18 + 9000*(km-19);
				break;
			default:
				System.out.println("Lựa chọn không hợp lệ");
		}
		if(thoiGianCho > 3) kq += giaChoTren3Phut*(thoiGianCho/3) ;
		return kq;
	}
}
