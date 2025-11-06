public class Jumbah extends SupremeBoohbah {
    public Jumbah(){
        //prints the parent class message then what action they do first
        super();
        System.out.println("Jumbah refuses to kneel!");
    }

    //overrides command class
    @Override
    public void command(){
        super.command();
        System.out.println("Jumbah shouts: No more orders!");
    }

}
