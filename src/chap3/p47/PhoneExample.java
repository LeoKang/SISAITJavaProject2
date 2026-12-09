package chap3.p47;

public class PhoneExample {
    public static void main(String[] args) {
//        Phone phone = new Phone("강승진");

        Phone phone2 = new SmartPhone("홍길동");

        SmartPhone smartPhone = new SmartPhone("홍길동");
        smartPhone.turnOn();
        smartPhone.internetSearch();
        smartPhone.turnOff();
    }
}
