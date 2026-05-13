package br.com.fiap.bean;

/**
 * Classe que representa um freelancer.
 * O salário recebe adicional de 50%.
 *
 * @author Manuela Ramos
 */

public class Freelancer implements Funcionario{
    private String nome;
    private float valorHoraTrabalho;
    private long cnpj;

    /**
     * Construtor vazio
     */

    public Freelancer(){}

    /**
     * Construtor com parâmetros.
     *
     * @param nome nome do freelancer
     * @param valorHoraTrabalho valor da hora trabalhada
     */

    public Freelancer(String nome, float valorHoraTrabalho) {
        this.nome = nome;
        this.valorHoraTrabalho = valorHoraTrabalho;
        this.cnpj = cnpj;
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

    public long getCnpj() {
        return cnpj;
    }

    public void setCnpj(long cnpj) {
        this.cnpj = cnpj;
    }

    /**
     * Calcula o salário do freelancer.
     *
     * Fórmula:
     * ((valorHoraTrabalho * 40) * 4) * 1.5
     *
     * @return salário calculado
     */

    public float calcularSalario(){
        return ((valorHoraTrabalho * 40)*4)*1.5f;
    }
}
