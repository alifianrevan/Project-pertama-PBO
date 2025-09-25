public class App {
    public static void main(String[] args) throws Exception {
        iphone iphone1 = new iphone();
        iphone iphone2 = new iphone();

        iphone1.Color = "Gold ";
        iphone2.Color = "Red ";
        iphone1.storage = "128";

        iphone1.nyala();
        iphone1.mati();
        iphone1.berdering();

        iphone2.nyala();
        iphone2.mati();
        iphone2.berdering();

        iphone1.memory();
        
    }
}