package atividade.bonus;

public class Numero {
    private int num;

    public Numero() {
    }

    public Numero(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return ""+getNum();
    }
}
