package service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    Calculator cal = new Calculator();

    // Test bình thường
    @Test
    void testTong1(){
        assertEquals(5, cal.tinhTong(2,3));
    }

    // Test giá trị nhỏ
    @Test
    void testTong2(){
        assertEquals(2, cal.tinhTong(1,1));
    }

    // Test giá trị lớn
    @Test
    void testTong3(){
        assertEquals(1000, cal.tinhTong(500,500));
    }

}
