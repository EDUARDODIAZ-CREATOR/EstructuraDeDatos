package SumaVectores;

public class Vector {
    private int Num;

    public Vector() {
        Num = 0;
    }

    public Vector(int num) {
        this.Num = num;
    }

    public int getNum() {
        return Num;
    }

    public void setNum(int num) {
        if (num >=0){
            Num = num;
        }
    }

    @Override
    public String toString() {
        return " " + Num ;
    }
}
