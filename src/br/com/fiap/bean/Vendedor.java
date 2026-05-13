package br.com.fiap.bean;

/**
 * Classe que representa um vendedor.
 * O salário possui comissão.
 *
 * @author Manuela Ramos
 */

public class Vendedor implements Funcionario{
    private String nome;
    private float valorHoraTrabalho;
    private float comissao;

    /**
     * Consrutor vazio
      */
    public Vendedor(){}

    /**
     * Construtor com parâmetros.
     *
     * @param nome nome do vendedor
     * @param valorHoraTrabalho valor da hora trabalhada
     * @param comissao porcentagem da comissão
     */

    public Vendedor(String nome, float valorHoraTrabalho, float comissao){
        this.nome = nome;
        this.valorHoraTrabalho = valorHoraTrabalho;
        this.comissao = comissao;
    }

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

    public float getComissao() {
        return comissao;
    }

    public void setComissao(float comissao) {
        this.comissao = comissao;
    }

    /**
     * Calcula o salário do vendedor.
     *
     * Fórmula:
     * (((valorHoraTrabalho * 40) * 4) * (1 + comissao/100))
     *
     * @return salário calculado
     */

    public float calcularSalario(){
        return (((valorHoraTrabalho * 40)*4)*(1+comissao/100));
    }
}
