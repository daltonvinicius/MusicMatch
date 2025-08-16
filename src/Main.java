import br.com.musicmatch.modelos.*;

public class Main {
    public static void main(String[] args) {

        Podcast podcast = new Podcast();

        podcast.setTitulo("Entrevista com Neiff Nuber one");
        podcast.setHost("PodPah");
        podcast.setDescricao("Bate papo com o artista de brega funk recifense");
        podcast.setDuracao(120);

        //simulacao de curtidas e reproduções
        for (int i = 0; i < 200; i++) {
            podcast.curtir();
        }
        for (int i = 0; i < 490; i++) {
            podcast.reproduzir();
        }

        podcast.play();



        Musica musica = new Musica();

        musica.setTitulo("Californication");
        musica.setArtista("RedHot");
        musica.setGenero("rock");
        musica.setAubum("Relaxando");

        //simulacao de curtidas e reproduções
        for (int i = 0; i < 290; i++) {
            musica.curtir();
        }
        musica.setDuracao(5);

        for (int i = 0; i < 1500; i++) {
            musica.reproduzir();
        }

        musica.play();


        Ruidos ruido = new Ruidos();
        ruido.setTitulo("Ruido escuro");
        ruido.setDuracao(200);

        //simulacao de curtidas e reproduções
        for (int i = 0; i < 5; i++) {
            ruido.curtir();
        }
        for (int i = 0; i < 8; i++) {
            ruido.reproduzir();
        }

        ruido.play();

        SomAmbiente somAmbiente = new SomAmbiente();
        somAmbiente.setTitulo("Classic music elevator");
        somAmbiente.setLocal("Elevador");
        somAmbiente.setDuracao(150);

        //simulacao de curtidas e reproduções
        for (int i = 0; i < 6; i++) {
            somAmbiente.curtir();
        }
        for (int i = 0; i < 900; i++) {
            somAmbiente.reproduzir();
        }

        somAmbiente.play();

        ListaDeEspera lista = new ListaDeEspera();
        lista.incluirLista(podcast);
        lista.incluirLista(musica);
        lista.incluirLista(ruido);
        lista.incluirLista(somAmbiente);

        lista.showLista();

    }
}
