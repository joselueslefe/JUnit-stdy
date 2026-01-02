package ValidadorTest;

import org.junit.Test;
import org.junit.Assert.*;
import org.junit.jupiter.api.Assertions;

import static org.junit.Assert.*;

public class ValidaTest {

    @Test
    public void ValidaTeste(){
        ValidadorAge v = new ValidadorAge();
        boolean r = v.ValidaTest(18);
        if (r = true){
            System.out.println("True! ");
        }
        assertEquals(true,r);
    }

    @Test
    public void ValidaTeste2(){
        ValidadorAge v = new ValidadorAge();
        assertTrue(v.ValidaTest2(17));
        assertFalse(v.ValidaTest2(22));
    }


}
