package Calculadora;

import org.junit.Test;
import org.junit.jupiter.api.Assertions.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class CalculadoraTest {

    @Test
    public void SomarTest(){
        assertEquals (2,1+1);
    }

    @Test
    public void SubtrairTest(){
        assertEquals(5, 15-10);
    }

}
