public class Nota{
    public String nome;
    public double nota1;
    public double nota2;
    
    public Nota(String nome, double nota1, double nota2){
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    public double media(){
        double mediana = (nota1+nota2) / 2;
        System.out.println("Seu nome é "+ nome + " e sua média é de "+mediana);
        return mediana;
        
    }
}