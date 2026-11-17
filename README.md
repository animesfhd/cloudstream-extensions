# AnimesFHD para CloudStream

Extensão oficial do [AnimesFHD](https://animesfhd.net) para o [CloudStream](https://github.com/recloudstream/cloudstream): animes legendados e dublados em português (PT-BR).

## Adicionar no CloudStream

1. Abra o CloudStream → **Configurações** → **Extensões** → **Adicionar repositório**.
2. Cole o endereço:

   ```
   https://raw.githubusercontent.com/animesfhd/cloudstream-extensions/main/builds/repo.json
   ```

3. Instale **AnimesFHD** na lista.

## O que tem

- Tela inicial: Lançamentos, Populares, Dublados e Filmes.
- Busca ordenada por relevância.
- Ficha com todos os episódios (título, data, imagem e sinopse). Quando o site tem a mesma temporada dublada e legendada, as duas aparecem juntas na troca **Dub/Sub**.
- Players diretos do site (HLS/MP4), com legenda em português nos legendados.

Os dados vêm da API JSON pública do site (`/api/series`, `/api/episodes`), sem raspagem de HTML.

## Compilar

Requer JDK 17 e o Android SDK (`local.properties` com `sdk.dir`).

```bash
./gradlew AnimesFHD:make
```

O pacote sai em `AnimesFHD/build/AnimesFHD.cs3`. Para testar num aparelho/emulador conectado por adb: `./gradlew AnimesFHD:deployWithAdb`.

## Licença

MIT. Veja [LICENSE](LICENSE).
