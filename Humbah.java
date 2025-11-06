public class Humbah extends SupremeBoohbah{
    public Humbah(){
        //prints the parent class message then what action they do first
        super();
        System.out.println("Humbah kneels before the Supreme.");
    }

    //overrides command class
    @Override
    public void command(){
        super.command();
        System.out.println("Humbah follows orders without question");
    }
}
