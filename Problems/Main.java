//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     Dog a=new Dog();
     a.Breed="daburman";
     a.date_of_Birth=2019;
     String result=a.getBreed()+" the date of the birth of a dog is "+a.date_of_Birth;
     System.out.println(result);

    }
}
class Dog{
    int date_of_Birth;
    String name;
    String Breed;
    int barking(){
        return date_of_Birth;
    }
    String getBreed(){
        return Breed;
    }
}