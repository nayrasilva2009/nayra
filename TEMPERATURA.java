import java.util.Scanner;

public class TEMPERATURA {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        //DADOS
        System.out.println("23.0°C: ");
        double celsius = entrada.nextDouble();

        //CONVERSÃO
        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;
        // saida formatada
        System.out.println("/ntemperatura em celsius: " + celsius + "°c");
        System.out.println("temperatura em fahrenheit: " + fahrenheit + " °f");
        System.out.println("temperatura em kevin: " + kelvin + "k");

    }

}

