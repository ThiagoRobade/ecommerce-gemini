package br.com.alura.ecommerce;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class ProductClassifier {
    static void main() {

        var key = System.getenv("GOOGLE_API_KEY");

        Client client = Client.builder().apiKey(key).build();
        var user = "Celular";

        var system = """
        Você é um categorizador de produtos e deve responder apenas o nome da categoria do produto informado.
        
        Escolha uma categoria dentro da lista abaixo:
        
        1. Higiene pessoal
        2. Eletrônicos
        3. Esportes
        4. Outros
        
        ###### Exemplo de uso:
        Pergunta: Bola de futebol
        Resposta: Esportes
        """;

        for (int i = 1; i <= 5; i++) {
            IO.println("- - - Resposta " + i + " - - -");


            String fullPrompt = system + "\n\nUsuário: " + user;
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-3.5-flash-lite",
                    fullPrompt,
                    null
            );

            IO.println(response.text());

            if (i < 5) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }
    }
}

