class Animal{
    public void sound(String s){
//        System.out.println(s);
    }
}
class Tiger extends Animal{
    @Override
    public void sound(String s){
        System.out.println(s);
    }
}
class Client{
    private Animal A;
    public void showMsg(Animal B){
        this.A = B;
        this.A.sound("Garr");
    }
}
public class Main{
    public static void main(String[] args){
        Animal A = new Animal();
        Tiger T = new Tiger();
        Client c = new Client();
        c.showMsg(T);
    }
}