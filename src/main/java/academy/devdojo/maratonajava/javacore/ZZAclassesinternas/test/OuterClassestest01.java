package academy.devdojo.maratonajava.javacore.ZZAclassesinternas.test;

public class OuterClassestest01 {

    private String name = "Vitor Alves";

    class Inner {

        public void printOuterClassAtrribute(){
            System.out.println(name);
            System.out.println(this);
            System.out.println(OuterClassestest01.this);
        }
    }

    public static void main(String[] args) {
        OuterClassestest01 outerClass = new OuterClassestest01();
        Inner inner1 = outerClass.new Inner();
        Inner inner2 = new OuterClassestest01().new Inner();
        inner1.printOuterClassAtrribute();
        inner2.printOuterClassAtrribute();
    }
}
