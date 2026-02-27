public class BooYah {
    public static void booloop(){
        for(int i =0; i < 9999; i++) {
            System.out.println("Boo!");
        }
    }

    public static void yahloop(){
        for(int i = 0; i < 9999; i++) {
            System.out.println("Yah!");
        }
    }

    public static void main(String args[]) {
        Thread t0 = new Thread(()->booloop());
        t0.start();
        yahloop();
    }
}
