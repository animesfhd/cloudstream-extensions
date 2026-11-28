// Use an integer for version numbers
version = 2

cloudstream {
    description = "Animes legendados e dublados em português (PT-BR) pelo AnimesFHD."
    authors = listOf("animesfhd")

    /**
     * Status int as one of the following:
     * 0: Down
     * 1: Ok
     * 2: Slow
     * 3: Beta-only
     **/
    status = 1

    tvTypes = listOf("Anime", "AnimeMovie")
    language = "pt-br"
    iconUrl = "https://animesfhd.net/stremio/logo.png"
}
