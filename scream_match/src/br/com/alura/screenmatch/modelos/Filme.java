package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.calculos.Classificavel;

public class Filme extends Titulo implements Classificavel {
    private String ditetor;

    public Filme(String nome, int anoDeLancamento) {
        super(nome, anoDeLancamento);
    }

    public String getDitetor() {
        return ditetor;
    }

    public void setDitetor(String ditetor) {
        this.ditetor = ditetor;
    }

    @Override
    public int getClassificacao() {
        return (int) pegaMedia() / 2;
    }

    @Override
    public String toString() {
        return "Filmes: "+ this.getNome() + " ("+ this.getAnoDeLancamento()+ ")";
    }
}
