package academy.devdojo.maratonajava.javacore.ZZAclassesinternas.test;

import org.w3c.dom.ls.LSOutput;

public class OuterClassesTest03 {

    private String name = " Vitor";

    static class Nested{
        private String lastName = "Alves";

        void print(){
            System.out.println(new OuterClassesTest03().name + " " + lastName);
        }
    }

    public static void main(String[] args) {
        Nested nested = new Nested();
        nested.print();
    }
}
