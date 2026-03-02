import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConsultaCep consultaCep = new ConsultaCep();

        System.out.println("Digite o CEP: ");
        var cep = leitura.nextLine();

        try {
            Endereco endereco = consultaCep.buscarEndereco(cep);
            System.out.println(endereco);
            GeradorDeArquivo gerador = new GeradorDeArquivo();
            gerador.salvaJson(endereco);
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando a aplicação");
        }
        leitura.close();

    }


//    public static void main(String[] args) throws IOException, InterruptedException {
//        Scanner sc = new Scanner(System.in);
//        var cep = "";
//        var continuar = true;
//        while (continuar == true) {
//            System.out.println("Digite o CEP:");
//            cep = sc.nextLine();
//            if (cep != null && cep.length() != 8){
//                System.out.println("Digite um cep valido!");
//            } else {
//                continuar = false;
//            }
//        }
//        sc.close();
//
//        String enderecoApi = "https://viacep.com.br/ws/" + cep + "/json/";
//
//        HttpClient client = HttpClient.newHttpClient();
//        HttpRequest request = HttpRequest.newBuilder()
//                .uri(URI.create(enderecoApi))
//                .build();
//
//        HttpResponse<String> response = client
//                .send(request, HttpResponse.BodyHandlers.ofString());
//
//        System.out.println(response.body());
//
//        FileWriter fw = new FileWriter("dados.txt");
//        fw.write(response.body());
//        fw.close();
//    }
}
