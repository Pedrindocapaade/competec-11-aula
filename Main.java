import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu nome:");
        String nome = sc.nextLine();
        
        System.out.print("Digite sua 1ºnota: ");
        double nota1 = sc.nextDouble();
        
        System.out.print("Digite sua 2ºnota: ");
        double nota2 = sc.nextDouble();
        
        Nota legal =  new Nota(nome,nota1,nota2); 
        legal.media();
        
    
}}