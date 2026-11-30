package br.com.alura.ecommerce;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import java.util.Scanner;

public class ProductClassifier {
    static void main() {

        var reader = new Scanner(System.in);
        IO.println("Digite as categorias válidas: ");
        var categories = reader.nextLine();

        IO.println("Digite o nome do produto: ");
        var user = reader.nextLine();

        var system = """
        Você é um categorizador de produtos e deve responder apenas o nome da categoria do produto informado.

        Escolha uma categoria dentro da lista abaixo:

        %s

        ###### Exemplo de uso:
        Pergunta: Bola de futebol
        Resposta: Esportes

        ###### Regras a serem seguidas:
        Caso o usuário pergunte algo que não seja de categorização de produtos, você deve responder que não pode ajudar, pois o seu papel é apenas responder a categoria dos produtos.
        """.formatted(categories);

        sendRequest(user, system);
    }

    public static void sendRequest(String user, String system) {
        var apiKey = System.getenv("GOOGLE_API_KEY");
        Client client = Client.builder().apiKey(apiKey).build();

        String fullPrompt = system + "\n\nProduto: " + user;

        GenerateContentResponse response = client.models.generateContent(
                "gemini-3.5-flash-lite",
                fullPrompt,
                null
        );
        IO.println("Categoria: " + response.text());
    }
}