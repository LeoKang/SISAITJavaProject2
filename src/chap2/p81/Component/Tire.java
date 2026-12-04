package chap2.p81.Component;

public class Tire {
    private int size;

    public Tire() {
        System.out.println("Tire Constructor");
        size = 50;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
