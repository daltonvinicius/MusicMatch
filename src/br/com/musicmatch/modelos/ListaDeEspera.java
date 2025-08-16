package br.com.musicmatch.modelos;

public class ListaDeEspera {
    private double tempoTotal;


    public void incluirLista(Audio audio) {
        tempoTotal+= audio.getDuracao();
    }


    public void showLista() {
        if (tempoTotal>60){
            tempoTotal = tempoTotal/60;
            System.out.printf("O tempo total que você irá levar para escutar tudo será de: %.2f horas",tempoTotal);
        } else
            System.out.printf("O tempo total que você irá levar para escutar tudo será de: %.0f minutos",tempoTotal);
    }
}
