import static org.junit.jupiter.api.Assertions.*;

import org.junit.Assert;
import org.junit.jupiter.api.Test;
public class UtilidadesTest {
 @Test
 public void sumarTest() {
    Assert.assertEquals(7, Utilidades.sumar(3, 4));
    Assert.assertEquals(0, Utilidades.sumar(-5,5));
 }

 @Test
 public void sumarDecimalesTest() {
    assertEquals(0.3, Utilidades.sumarDecimales(0.1, 0.2), 0.0000001);
    //Assert.assertEquals(0, Utilidades.sumar(-5,5));
 }
}

