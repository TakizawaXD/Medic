package com.example.demo.servicio;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.model.Media;
import org.springframework.ai.model.user.UserMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;

import java.util.List;

@Service
public class GeminiServicio {

    private final ChatClient chatClient;

    @Autowired
    public GeminiServicio(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * Genera una respuesta de texto a partir de una instrucción de texto.
     * @param prompt La instrucción de texto.
     * @return El contenido de texto generado.
     */
    public String generarTexto(String prompt) {
        // Utiliza ChatClient para llamar al modelo de IA y obtener la respuesta.
        ChatResponse response = chatClient.prompt()
                .user(prompt)
                .call()
                .chatResponse();

        // Devuelve el contenido del primer resultado.
        return response.getResult().getOutput().getContent();
    }

    /**
     * Genera una respuesta de texto a partir de una instrucción multimodal (texto e imagen).
     * @param promptText La parte de texto de la instrucción.
     * @param imageBytes Los datos de la imagen como un array de bytes.
     * @return El contenido de texto generado.
     */
    public String generarTextoDesdeImagen(String promptText, byte[] imageBytes) {
        // Crea un UserMessage con contenido multimodal.
        UserMessage userMessage = new UserMessage(
                promptText,
                List.of(new Media(MimeTypeUtils.IMAGE_JPEG, imageBytes))
        );

        // Construye una instrucción con el mensaje de usuario.
        Prompt prompt = new Prompt(userMessage);

        // Llama al modelo de IA con la instrucción.
        ChatResponse response = chatClient.prompt(prompt)
                .call()
                .chatResponse();
        
        return response.getResult().getOutput().getContent();
    }
}
