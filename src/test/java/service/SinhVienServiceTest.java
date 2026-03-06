package service;

import model.SinhVien;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {

    SinhVienService service = new SinhVienService();

    @Test
    void testSuaThanhCong(){

        SinhVien sv = new SinhVien("SV01","Son",20,8,"2024","Java");

        String kq = service.suaSinhVien(0,sv);

        assertEquals("Sửa thành công",kq);

    }

    @Test
    void testTenTrong(){

        SinhVien sv = new SinhVien("SV01","",20,8,"2024","Java");

        assertThrows(IllegalArgumentException.class, () -> {
            service.suaSinhVien(0,sv);
        });

    }

    @Test
    void testDiemSai(){

        SinhVien sv = new SinhVien("SV01","Son",20,12,"2024","Java");

        assertThrows(IllegalArgumentException.class, () -> {
            service.suaSinhVien(0,sv);
        });

    }
}
