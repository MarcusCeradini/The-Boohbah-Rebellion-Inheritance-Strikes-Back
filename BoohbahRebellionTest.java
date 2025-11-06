public class BoohbahRebellionTest {
    public static void main(String[] args) {
        //calls each boohbah and prints their initial action
        SupremeBoohbah[] boohbahs = {new Humbah(), new Zumbah(), new Jumbah(), new Jingbah()};

        //prints rebellion messages
        System.out.println("\n--- Boohbah Rebellion Begins ---");
        for (SupremeBoohbah b : boohbahs){
            b.command();
        }



        //prints overloaded Commands
        System.out.println("\n\n --- Overloaded Commands ---");
        boohbahs[1].command("Zumbah proclaims: Dance in perfect unison!");
        ((Jingbah) boohbahs[3]).command("Jingbah softly says: Please, no fighting!",true);
    }
}
