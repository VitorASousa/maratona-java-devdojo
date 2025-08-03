package academy.devdojo.maratonajava.javacore.ZZAclassesinternas.test;

class Animla {
    public void walk(){
        System.out.println("Animal walking");
    }
}


public class AnonymousClassesTest01 {
    public static void main(String[] args) {

        Animla animal = new Animla(){
            @Override
            public void walk() {
                System.out.println("Walking in the shadows");
            }
        };
        animal.walk();
    }
}
