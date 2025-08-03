package academy.devdojo.maratonajava.javacore.ZZKjunit.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeveloperTest {


    @Test
    public void instanceOf_ExecutesChildClassMethod_WhenObjectIsOfChildType(){
        Employee eploydeveloper = new Developer(1, "Java");
        if (eploydeveloper instanceof Developer){
            Developer developer = (Developer) eploydeveloper;
            Assertions.assertEquals("Java", developer.getMainLangue());
        }

        if (eploydeveloper instanceof Developer developer){
            Assertions.assertEquals("Java", developer.getMainLangue());
        }
    }

}