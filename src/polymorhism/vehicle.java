package polymorhism;

abstract class vehicle {
abstract void drive();
    void start(){
        System.out.println("vehicle is starting");
    }
}
class car extends vehicle{

    @Override
    void drive() {
        System.out.println("driving");
    }

    public static void main(String[] args) {
        vehicle v = new car();
        car c = new car();
        c.drive();
        c.start();
        v.drive();
        v.start();


    }
}
