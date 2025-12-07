public class Calculadora {

    /** primeira parcela para operação de cálculo */
	private double valor1;      
	/** primeira parcela para operação de cálculo */
    private double valor2;      
    /** indica se a calculadora está esperando a primeira ou a segunda parcela */
	private int proximoValor;
	/** último resultado computado pela calculadora */
    private double resultado;
    /** operação selecionada atualmente pela calculadora */
	private char operacao;

    /**
     *  Cria uma nova calculadora. Os valores estarão como "0" e a operação será de adição.
    */
	public Calculadora() {
		limpar();
	}

    /**
     * Coloca um valor na calculadora. Lembre-se que este valor pode ser o primeiro ou o segundo
     * da operação, a depender do atributo "próximoValor". Qualquer valor é considerado válido.
     * @param valor O valor a armazenar na calculadora.
     * @return O valor armazenado
     */
	public double entrarValor(double valor) {
		if(proximoValor == 1){
            valor1 = valor;
            proximoValor = 2;
        }else{
            valor2 = valor;
            proximoValor = 1;
        }
        return valor;
	}

    /**
     * Deve escolher uma operação a ser realizada na calculadora, dentre as seguintes:
     * <ul>
     * <li> + adição </li>
     * <li> - subtração </li>
     * <li> * multiplicação </li>
     * <li> / divisão </li>
     * </ul>
     * Operações inválidas revertem para a adição.
     * @param operacao Operação a ser executada (+, -, *, /)
     * @return A operação configurada na calculadora.
     */
	public char escolherOperacao(char operacao) {
        switch (operacao) {
            case '+':
            case '-':
            case '*':
            case '/': this.operacao = operacao;
                break;
            default: this.operacao = '+';
                break;
        }
        return this.operacao;
		
	}

    /**
     * Calcula um resultado baseado na operação e nos valores atuais. O resultado será armazenado
     * e ficará, ainda, como o "valor1" da próxima operação.
     * @return O resultado obtido pela execução do cálculo.
     */
	public double calcular() {
		switch (operacao) {
            case '+' -> resultado = valor1 + valor2;
            case '-' -> resultado = valor1 - valor2;
            case '*' -> resultado = valor1 * valor2;
            case '/' -> resultado = valor1 / valor2;
        }
        valor1 = resultado;
        proximoValor = 2;
        return resultado;
	}

    /**
     * Limpa toda a calculadora, retornando para seu estado inicial (valores e resultado 0, 
     * operação de adição.)
     */
	public void limpar() {
		valor1 = valor2 = resultado = 0;
        operacao = '+';
        proximoValor = 1;
	}

}
