package PromedioVectores;

public class Vector {
    private int Numero;

    public Vector() {
        this.Numero = 0;
    }

    public Vector(int numero) {
        this.Numero = numero;
    }

    public int getNumero() {
        return Numero;
    }

    public void setNumero(int numero) {
        Numero = numero;
    }

    @Override
    public String toString() {
        return "" + Numero;
    }
}
