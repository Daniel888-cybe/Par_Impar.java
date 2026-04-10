import java.util.Scanner;
public class ParImpar{
    public static boolean ehpar(int numero){
        return (numero % 2==0);
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite um numero:");
        int N = leitor.nextInt();

        if (ehpar(N)){
            System.out.println(N+" e par.");
        
    }else{
        System.out.println(N+"e par");
    }
    leitor.close();
}

}


