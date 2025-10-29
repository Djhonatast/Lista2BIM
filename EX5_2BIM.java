import java.util.Scanner;
class EX5_2BIM{
    public static void main(String[] args){
Scanner s = new Scanner(System.in);
double num1, num2;
String resultado;
System.out.println("Insira o primeiro número: ");
num1 = s.nextDouble();
System.out.println("Insira o segundo número: ");
num2 = s.nextDouble();
resultado = maior(num1,num2);
System.out.print(resultado);

    }

    public static String maior(double n1, double n2){
        if (n1>n2){
            return ("O número " + n1 + " é maior");
        }else{
            return("O número " + n2 + " é maior");
        }

    }
}
