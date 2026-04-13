/*import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int anoNascimento,anoAtual,idade;
        System.out.println("Digite o ano de nascimento: ");
        anoNascimento = sc.nextInt();
        System.out.println("Digite o ano atual: ");
        anoAtual = sc.nextInt();
        
        if( anoNascimento < anoAtual){
            idade = anoAtual - anoNascimento;
            System.out.println("A Idade da pessoa é "+idade+ " anos");
        
        }else{
            System.out.println("Idade Invalida");
        }
    }
}*/

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
       
        int anoNascimento,anoAtual,idade;
        
        anoNascimento = Integer.parseInt(JOptionPane.showInputDialog(" Digite o ano de nascimento: "));
        anoAtual = Integer.parseInt(JOptionPane.showInputDialog(" Digite o ano atual: "));
        
        idade = anoAtual - anoNascimento;
        
        if( anoNascimento < anoAtual){
           
         JOptionPane.showMessageDialog(null," A idade da pessoa é "+idade+" anos.");
        
        }else{
            JOptionPane.showMessageDialog(null,"Idade Inválida");
        
        }
    }
}
