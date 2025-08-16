package br.com.musicmatch.modelos;

public class Podcast extends Audio implements Reproducao{
    private String host;
    private String descricao;

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void play() {
        reproduzir();
        gerarClassificacao();
        System.out.printf("""
                
                *************************************************
                Reproduzindo...
                
                %s
                %s
                Duração: %d min
                Total de Reproduções: %d
                Curtidas: %d
                Classificação: %s
                
                Descrição:
                %s
                
                """,getTitulo(),host,getDuracao(),getTotalReproducoes(),getCurtidas(),getClassificacao(),descricao);

        }
        @Override
        public void gerarClassificacao(){
            if (getCurtidas() < 50){
                classificacao = "1 estrela - Ruim";
            } else if (getCurtidas() <=200) {
                classificacao = "2 estrelas - Bom";
            } else {
                classificacao = "3 estrelas - Excelente";
            }
        }
}
