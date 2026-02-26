package polymorhism;

public interface vehicle1  {
    void start();
}
 class bus  implements  vehicle1{

    @Override
    public void start() {
        System.out.println("vehicle is starting");
    }

    public static void main(String[] args) {
        vehicle1 v= new bus() ;
        bus b = new bus();
        v.start();
        b.start();

    }
}
