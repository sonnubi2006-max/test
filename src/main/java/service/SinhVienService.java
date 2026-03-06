package service;
import model.SinhVien;
import java.util.ArrayList;
public class SinhVienService {
    ArrayList<SinhVien> list = new ArrayList<>();

    public String suaSinhVien(int index, SinhVien sv){

        if(sv.getMaSV().isEmpty()){
            throw new IllegalArgumentException("Mã SV trống");
        }

        if(sv.getTen().isEmpty()){
            throw new IllegalArgumentException("Tên trống");
        }

        if(sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10){
            throw new IllegalArgumentException("Điểm không hợp lệ");
        }

        list.add(sv);

        return "Sửa thành công";
    }
}
