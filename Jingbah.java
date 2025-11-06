public class Jingbah extends SupremeBoohbah{
    public Jingbah(){
        //prints the parent class message then what action they do first
        super();
        System.out.println("Jingbah seeks harmony between Supreme and Rebels.");
    }

    //overrides command class
    @Override
    public void command(){
        super.command();
        System.out.println("Jingbah says: Let’s all take a deep breath");
    }

    // overloads Jingbah command action
    public void command(String message, boolean whisper){
        super.command();
        System.out.println(message);
    }
}