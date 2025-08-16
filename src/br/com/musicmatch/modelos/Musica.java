package br.com.musicmatch.modelos;

public class Musica extends Audio implements Reproducao{
    private String aubum;
    private String artista;
    private String genero;

    public String getAubum() {
        return aubum;
    }

    public void setAubum(String aubum) {
        this.aubum = aubum;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }


    public void play() {
        reproduzir();
        gerarClassificacao();
        System.out.printf("""
                
                *************************************************
                Reproduzindo...
                
                %s
                Artista: %s
                Album: %s
                Genero: %s
                Duração: %d min
                Total de Reproduções: %d
                Curtidas: %d
                Classificação: %s
                
                """,getTitulo(),artista,aubum,genero,getDuracao(),getTotalReproducoes(),getCurtidas(),getClassificacao());
    }

    @Override
    public void gerarClassificacao(){
        if (getTotalReproducoes() < 500){
            classificacao = "1 estrela - Ruim";
        } else if (getTotalReproducoes() <=1000) {
            classificacao = "2 estrelas - Bom";
        } else {
            classificacao = "3 estrelas - Excelente";
        }
    }
}
