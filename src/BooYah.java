public class BooYah {
    public static void booloop(){
        for(int i =0; i < 299; i++) {
            System.out.println("Boo!");
            try { Thread.sleep((long)(Math.random() * 100)); } catch(InterruptedException x) {}
        }
    }

    public static void yahloop(){
        for(int i = 0; i < 299; i++) {
            System.out.println("Yah!");
            try { Thread.sleep((long)(Math.random() * 100)); } catch(InterruptedException x) {}
        }
    }

    public static void main(String args[]) {
        Thread t0 = new Thread(()->booloop());
        t0.start();
        yahloop();
    }
}
