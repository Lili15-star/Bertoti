package org.example;

import io.github.ollama4j.Ollama;
import io.github.ollama4j.models.generate.OllamaGenerateRequest;
import io.github.ollama4j.models.response.OllamaResult;


public class Prompt {
    public static void main(String[] args) throws Exception {

        String model = "gemma3:270m";


        Ollama ollama = new Ollama("http://127.0.0.1:11434/");

        StringBuilder promptBuilder = new StringBuilder();
        promptBuilder.append("\n");
        promptBuilder.append("---\n");
        promptBuilder.append("How I calculate the hypotenuse of triangle? I need the steps and the formula\n");



        String prompt = promptBuilder.toString();

        boolean raw = false;
        OllamaResult response =
                ollama.generate(
                        OllamaGenerateRequest.builder()
                                .withModel(model)
                                .withPrompt(prompt)
                                .withRaw(raw)
                                .build(),
                        null);
        System.out.println(response.getResponse());
    }
}
