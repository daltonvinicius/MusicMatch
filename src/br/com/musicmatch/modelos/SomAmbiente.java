package br.com.musicmatch.modelos;

public class SomAmbiente extends Audio implements Reproducao{
    private String local;

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public void play() {
        reproduzir();
        gerarClassificacao();
        System.out.printf("""
                
                *************************************************
                Reproduzindo...
                
                %s
                Local: %s
                Duração: %d min
                Total de Reproduções: %d
                Curtidas: %d
                Classificação: %s
                
                """,getTitulo(),local,getDuracao(),getTotalReproducoes(),getCurtidas(),getClassificacao());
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
