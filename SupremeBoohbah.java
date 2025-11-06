public class SupremeBoohbah {
    protected String name;
    public SupremeBoohbah() {
        this.name = "Zing Zing Zingbah";
        System.out.println("SupremeBoohbah awakens! All must obey Zing Zing Zingbah!");
    }

    // Initial command made by the Supreme
    public void command(){
        String command = "All must obey Zing Zing Zingbah!";
    }

    //
    public void command(String command){
        System.out.println(command);
    }

    @Override
    public String toString(){
        return super.toString();
    }
}