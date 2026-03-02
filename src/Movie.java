class Movie {
    private final int id;
    private final String title;
    private final int durationMinutes;
    private final String genre;
    private final String language;

    public Movie(int id, String title, int durationMinutes, String genre, String language) {
        this.id = id;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.genre = genre;
        this.language = language;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getLanguage() { return language; }

    @Override
    public String toString() {
        return String.format("Movie: %s (%s, %s, %d mins)", title, language, genre, durationMinutes);
    }
}
