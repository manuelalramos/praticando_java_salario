package br.com.fiap.bean;

/**
 * Classe que representa um Vigia Noturno.
 * Possui cálculo de salário com adicional noturno.
 *
 * @author Manuela Ramos
 */

public class VigiaNoturno implements Funcionario {

    //atributos
    private String nome;
    private float valorHoraTrabalho;
    private float adicionalNoturno;

    /**
     * Construtor vazio
     */
    //construtore vazio
    public VigiaNoturno() {}

    /**
     * Construtor com passagem de parâmetros.
     *
     * @param nome nome do vigia
     * @param valorHoraTrabalho valor da hora trabalhada
     * @param adicionalNoturno valor adicional noturno
     */

    //construtor com passagem
    public VigiaNoturno(String nome, float valorHoraTrabalho, float adicionalNoturno) {
        this.nome = nome;
        this.valorHoraTrabalho = valorHoraTrabalho;
        this.adicionalNoturno = adicionalNoturno;
    }

    //get e set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getValorHoraTrabalho() {
        return valorHoraTrabalho;
    }

    public void setValorHoraTrabalho(float valorHoraTrabalho) {
        this.valorHoraTrabalho = valorHoraTrabalho;
    }

    public float getAdicionalNoturno() {
        return adicionalNoturno;
    }

    public void setAdicionalNoturno(float adicionalNoturno) {
        this.adicionalNoturno = adicionalNoturno;
    }

    /**
     * Calcula o salário do vigia noturno.
     *
     * Fórmula:
     * ((valorHoraTrabalho * 40) * 4 + adicionalNoturno)
     *
     * @return salário calculado
     */

    //metodo
    public float calcularSalario() {

        return ((valorHoraTrabalho*40)*4) + adicionalNoturno;
    }
}
