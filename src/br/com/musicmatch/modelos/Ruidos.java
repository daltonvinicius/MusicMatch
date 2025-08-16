package br.com.musicmatch.modelos;

public class Ruidos extends Audio implements Reproducao{

    public void play() {
        reproduzir();
        gerarClassificacao();
        System.out.printf("""
                
                *************************************************
                Reproduzindo...
                
                %s
                Duração: %d min
                Total de Reproduções: %d
                Curtidas: %d
                Classificação: %s
                
                """,getTitulo(),getDuracao(),getTotalReproducoes(),getCurtidas(),getClassificacao());
    }

    @Override
    public void gerarClassificacao(){
        if (getTotalReproducoes() < 50){
            classificacao = "1 estrela - Ruim";
        } else if (getTotalReproducoes() <=100) {
            classificacao = "2 estrelas - Bom";
        } else {
            classificacao = "3 estrelas - Excelente";
        }
    }
}
