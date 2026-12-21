import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // Muda a regra de virgula para ponto
        Scanner sc = new Scanner(System.in); //Cria o objeto Scanner para ler o teclado

        System.out.print("Quantos litros tem?");
        double litros = sc.nextDouble();

        System.out.print("qual é o diametro?");
        double diametro = sc.nextDouble();

        double raio = diametro /2;
        double volume = litros / 1000;
        double areaBase = Math.PI * Math.pow(raio, 2);
        double altura = volume / areaBase;
        double pressaoRecomendada = 5; // pressao confortavel padrão, em mca
        double alturaDeInstalacao = pressaoRecomendada - altura;
        System.out.println("---Resultados---");
        System.out.printf("Raio: %.2f metros%n", raio);
        System.out.printf("Volume: %.2f metros cúbicos%n", volume);
        System.out.printf("Área da base: %.2f metros quadrados%n", areaBase);
        System.out.printf("A altura da caixa (tamanho dela) é %.2f metros%n", altura);
        System.out.printf("A altura de instalação (distancia do chão) é %.2f metros%n", alturaDeInstalacao);
        System.out.printf("Pressao recomendada usada: %.0f mca%n", pressaoRecomendada);



    }
}