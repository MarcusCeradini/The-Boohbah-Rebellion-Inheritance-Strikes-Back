public class Zumbah extends SupremeBoohbah{
    public Zumbah(){
        //prints the parent class message then what action they do first
        super();
        System.out.println("Zumbah pretends to obey but plots quietly.");

    }

    //overrides command class
    @Override
    public void command(){
        super.command();
        System.out.println("Zumbah mimics obedience but starts a secret dance party!");
    }

    public void command(String message){
        super.command();
        System.out.println(message);
    }
}
