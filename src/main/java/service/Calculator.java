package service;

public class Calculator {
    public int tinhTong(int a, int b){

        if(a < 1 || b > 1000){
            throw new IllegalArgumentException("Ngoài phạm vi");
        }

        return a + b;
    }
}
