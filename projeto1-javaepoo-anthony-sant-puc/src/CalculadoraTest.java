import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {
    Calculadora calc = new Calculadora ();

    @BeforeEach
    public void SetUp(){
        calc.entrarValor(10);
        calc.entrarValor(30);
        calc.escolherOperacao('+');
    }
    @Test
    public void criaUmaCalculadoraComOperacaoPadrao(){
        calc.escolherOperacao('+');
        Calculadora calc = new Calculadora();
        assertEquals(0D, calc.calcular(), 0.01);
    }
    @Test
    public void realizaUmaOperacaoCorreta(){
        assertEquals(40D, calc.calcular(), 0.01);
    }
    @Test
    public void realizaUmaOperacaoIncorreta(){
        calc.escolherOperacao('w');
        assertEquals(40D, calc.calcular(), 0.01);
    }
    @Test
    public void realizaUmaOperacaoAcumulativa(){
        calc.escolherOperacao('+');
        calc.calcular();
        calc.entrarValor(10);
        calc.escolherOperacao('*');
        assertEquals(400D, calc.calcular(), 0.01);
    }
    @Test
    public void limpaCalculadora(){
        calc.escolherOperacao('+');
        calc.calcular();
        calc.limpar();
        calc.entrarValor(10);
        calc.escolherOperacao('+');
        assertEquals(10D, calc.calcular(), 0.01);
    }
}
