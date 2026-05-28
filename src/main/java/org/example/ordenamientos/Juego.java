package org.example.ordenamientos;

public class Juego {
    // Atributos de tipo Texto (String)
    private String title;
    private String releaseDate;
    private String team;
    private String genres;
    private String summary;
    private String reviews; // Si viene como texto largo/comentario

    // Atributo decimal para calificaciones (e.g., 4.2, 3.8)
    private double rating;

    // Atributos numéricos enteros para estadísticas y métricas
    private int timesListed;
    private int numberOfReviews;
    private int plays;
    private int playing;
    private int backlogs;
    private int wishlist;

    // CONSTRUCTOR
    public Juego(String title, String releaseDate, String team, double rating,
                      int timesListed, int numberOfReviews, String genres, String summary,
                      String reviews, int plays, int playing, int backlogs, int wishlist) {
        this.title = title;
        this.releaseDate = releaseDate;
        this.team = team;
        this.rating = rating;
        this.timesListed = timesListed;
        this.numberOfReviews = numberOfReviews;
        this.genres = genres;
        this.summary = summary;
        this.reviews = reviews;
        this.plays = plays;
        this.playing = playing;
        this.backlogs = backlogs;
        this.wishlist = wishlist;
    }

    public static int limpiarNumeroEntero(String cadena) {
        if (cadena == null || cadena.trim().isEmpty()) {
            return 0;
        }

        cadena = cadena.trim().toUpperCase();

        try {
            if (cadena.endsWith("K")) {
                // Quita la K, convierte a decimal y multiplica por 1,000
                String valor = cadena.substring(0, cadena.length() - 1);
                return (int) (Double.parseDouble(valor) * 1000);
            } else if (cadena.endsWith("M")) {
                // Quita la M, convierte a decimal y multiplica por 1,000,000
                String valor = cadena.substring(0, cadena.length() - 1);
                return (int) (Double.parseDouble(valor) * 1000000);
            }
            // Si es un número normal (ej: "452"), lo convierte directamente
            return Integer.parseInt(cadena);
        } catch (NumberFormatException e) {
            // En caso de que contenga caracteres inesperados o texto inválido
            return 0;
        }
    }

    public String getTitle() { return title; }
    public String getReleaseDate() { return releaseDate; }
    public String getTeam() { return team; }
    public double getRating() { return rating; }
    public int getTimesListed() { return timesListed; }
    public int getNumberOfReviews() { return numberOfReviews; }
    public String getGenres() { return genres; }
    public String getSummary() { return summary; }
    public String getReviews() { return reviews; }
    public int getPlays() { return plays; }
    public int getPlaying() { return playing; }
    public int getBacklogs() { return backlogs; }
    public int getWishlist() { return wishlist; }
}