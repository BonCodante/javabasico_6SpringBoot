import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EX08 {

    public int soma(int a, int b) {
        return a + b;
    }

    @Test
    void deveSomarDoisNumerosCorretamente() {
        int resultado = soma(10, 15);
        assertEquals(25, resultado);
    }
}