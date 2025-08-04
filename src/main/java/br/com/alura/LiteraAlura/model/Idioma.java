package br.com.alura.LiteraAlura.model;

public enum Idioma {
    PORTUGUES("pt"),
    INGLES("en"),
    FRANCES("fr"),
    ESPANHOL("es");

    private String idiomaApi;

    Idioma(String idiomaApi) {
        this.idiomaApi = idiomaApi;
    }

    public static Idioma fromString(String text) {
        for (Idioma idioma : Idioma.values()) {
            if (idioma.idiomaApi.equalsIgnoreCase(text)) {
                return idioma;
            }
        }
        throw new IllegalArgumentException("Nenhum idioma encontrado para a string fornecida: " + text);
    }
}