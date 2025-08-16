package br.com.musicmatch.modelos;
//Super Class
public class Audio {
    private String titulo;
    private int duracao;
    private int totalReproducoes;
    private int curtidas;
    protected String classificacao;



    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public int getTotalReproducoes() {
        return totalReproducoes;
    }


    public int getCurtidas() {
        return curtidas;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void gerarClassificacao() {
        //estrelinhas de 1 a 3

    }



    //metodos
    public void reproduzir(){
        totalReproducoes++;
    }
    public void curtir(){
        curtidas++;

    }

}
