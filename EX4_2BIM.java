//Crie uma função chamada par_impar() que receba um número inteiro e retorne um texto informando 
//se ele é par ou ímpar. Depois, no corpo do programa crie um vetor de 20 posições e preencha-o 
//com números aleatórios. Depois, use a função par_impar() para verificar e exibir cada 
//posição, número e se ele é par ou ímpar. 
import java.util.Random;
class EX4_2BIM{
    public static void main(String[] args){
        Random random = new Random();
int[] numeros= new int[20];


for(int i = 0; i < 20; i++){
numeros[i] = random.nextInt(101);
}



for(int i = 0; i < 20; i++){
int numeronovo =  numeros[i];
String resultado = par_impar(numeronovo);
System.out.println("Posição " + i + ": Número " + numeronovo + " é " + resultado );
}

    }

    public static String par_impar(int n1){
if(n1 % 2 == 0){
    return ("O número informado é par");
}else{
   return ("O número informado é impar");
}
         
    }
}