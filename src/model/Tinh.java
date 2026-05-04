package model;

import java.util.ArrayList;
import java.util.Objects;

public class Tinh {
private int maTinh;
private String tenTinh;
public Tinh(int maTinh, String tenTinh) {
	this.maTinh = maTinh;
	this.tenTinh = tenTinh;
}
public int getMaTinh() {
	return maTinh;
}
public void setMaTinh(int maTinh) {
	this.maTinh = maTinh;
}
public String getTenTinh() {
	return tenTinh;
}
public void setTenTinh(String tenTinh) {
	this.tenTinh = tenTinh;
}
@Override
public String toString() {
	return "Tinh [maTinh=" + maTinh + ", tenTinh=" + tenTinh + "]";
}
@Override
public int hashCode() {
	return Objects.hash(maTinh, tenTinh);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Tinh other = (Tinh) obj;
	return maTinh == other.maTinh && Objects.equals(tenTinh, other.tenTinh);
}
public static ArrayList<Tinh> getDSTinh(){
	String[] arr_tinh = {"Hà Nội",
						"Hà Giang",
						"Cao Bằng",
						"Bắc Kạn",
						"Tuyên Quang",
						"Lào Cai",
						"Yên Bái",
						"Thái Nguyên",
						"Lạng Sơn",
						"Quảng Ninh",
						"Bắc Giang",
						"Phú Thọ",
						"Vĩnh Phúc",
						"Bắc Ninh",
						"Hải Dương",
						"Hải Phòng",
						"Hưng Yên",
						"Thái Bình",
						"Hà Nam",
						"Nam Định",
						"Ninh Bình",
						"Thanh Hóa",
						"Nghệ An",
						"Hà Tĩnh",
						"Quảng Bình",
						"Quảng Trị",
						"Thừa Thiên Huế",
						"Đà Nẵng",
						"Quảng Nam",
						"Quảng Ngãi",
						"Bình Định",
						"Phú Yên",
						"Khánh Hòa",
						"Ninh Thuận",
						"Bình Thuận",
						"Kon Tum",
						"Gia Lai",
						"Đắk Lắk",
						"Đắk Nông",
						"Lâm Đồng",
						"Bình Phước",
						"Tây Ninh",
						"Bình Dương",
						"Đồng Nai",
						"Bà Rịa - Vũng Tàu",
						"TP Hồ Chí Minh",
						"Long An",
						"Tiền Giang",
						"Bến Tre",
						"Trà Vinh",
						"Vĩnh Long",
						"Đồng Tháp",
						"An Giang",
						"Kiên Giang",
						"Cần Thơ",
						"Hậu Giang",
						"Sóc Trăng",
						"Bạc Liêu",
						"Cà Mau"};
	
	ArrayList<Tinh> listTinh = new ArrayList<Tinh>();
	int i = 0;
	for (String tenTinh : arr_tinh) {
		Tinh t = new Tinh(i, tenTinh);
		listTinh.add(t);
	}
	return listTinh;
}
public static Tinh getTinhById(int queQuan) {
    return Tinh.getDSTinh().get(queQuan);
}

public static Tinh getTinhByTen(String ten) {
    ArrayList<Tinh> listTinh = Tinh.getDSTinh();
    for (Tinh tinh : listTinh) {
        if (tinh.getTenTinh().equals(ten)) {
            return tinh;
        }
    }
    return null;
}
	}
	


