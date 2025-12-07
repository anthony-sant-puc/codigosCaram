import java.util.Scanner;

public class ExercCifra {
	
     static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    static int menu(Scanner teclado){
        limparTela();
        System.out.println("CIFRA LPM");
        System.out.println("1 - Cifrar");
        System.out.println("2 - Decifrar");
        System.out.println("0 - Sair");
        System.out.print("Digite sua opção: ");
        return Integer.parseInt(teclado.nextLine());
    }

    static String completarEspacos(String mensagem) {
        StringBuilder comEspacos = new StringBuilder(mensagem);
        int quantEspacos = 5 - (mensagem.length() % 5);
        for (int i = 0; i < quantEspacos; i++) {
            comEspacos.append(" ");
        }
        return comEspacos.toString();
    }

    static String[] gerarLinhas(String mensagem){
        mensagem = completarEspacos(mensagem);
        int quantLinhas = mensagem.length() / 5;
        String[] linhas = new String[quantLinhas];
        for (int i = 0; i < quantLinhas; i++) {
            linhas[i] = mensagem.substring(i*5, (i+1)*5);
        }
        return linhas;
    }
	
    static String cifrar(String mensagem) {
        StringBuilder cifra = new StringBuilder();
        String[] linhas = gerarLinhas(mensagem);
        for (int i = 0; i < 5; i++) {
            
            for (int j = 0; j < linhas.length; j++) {
                cifra.append(linhas[j].charAt(i)) ;
            }
            cifra.append("*");
        }
        return cifra.toString();
	}

    static int quantidadeTrechos(String mensagemCifrada){
        char[] mensagemArray = mensagemCifrada.toCharArray();
        int cont = 0;
        for (int i = 0; i < mensagemArray.length; i++) {
            if(mensagemArray[i]=='*')
            cont++;
        }
        return cont;
    }
	static String decifrar(String mensagemCifrada) {
        StringBuilder mensagem = new StringBuilder();
        String[] trechos = mensagemCifrada.split("\\*");
        int tamLinha = trechos[0].length();
        for (int i = 0; i < tamLinha; i++) {
            for (int j = 0; j < trechos.length; j++) {
                mensagem.append(trechos[j].charAt(i));
            }
        }
        return mensagem.toString().trim();
	}

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String mensagemOriginal, mensagemCifrada;

        int opcao = menu(teclado);
        while(opcao!=0){
            switch (opcao) {
                case 1: 
                    limparTela();
                    System.out.print("Digite uma mensagem para cifrar: ");
                    mensagemOriginal = teclado.nextLine();
                    mensagemCifrada = cifrar(mensagemOriginal);
                    System.out.println("A cifra é "+mensagemCifrada);            
                    teclado.nextLine();
                    break;
                case 2:
                    limparTela();
                    System.out.print("Digite a mensagem para decifrar: ");
                    mensagemCifrada = teclado.nextLine();
                    mensagemOriginal = decifrar(mensagemCifrada);
                    System.out.println("A mensagem é '"+mensagemOriginal+"'");
                    teclado.nextLine();            
                    break;
            
                
            }
            opcao = menu(teclado);
        }
        System.out.println("Até mais!");
        
        
        
        teclado.close();

    }

}
