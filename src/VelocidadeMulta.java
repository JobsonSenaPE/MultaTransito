import java.util.Scanner;
public class VelocidadeMulta {

    public static void main(String[] args) {



        Scanner scan = new Scanner(System.in);
        int velocidade;
        int multa =0;
        int n =80;
        System.out.println("Qual a velocidade do carro?");
        velocidade = scan.nextInt();

        if(velocidade > n) {
            System.out.println("O motorista foi multado.");
            multa = (velocidade -80) *5;
            System.out.printf("O valor da multa é de R$ %d",multa);
        } else {
            System.out.println("Velocidade permitida. Siga respeitando as leis de trânsito!");
        }



    }

}
