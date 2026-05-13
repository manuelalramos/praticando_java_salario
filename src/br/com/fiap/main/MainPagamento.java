package br.com.fiap.main;

import br.com.fiap.bean.Freelancer;
import br.com.fiap.bean.Vendedor;
import br.com.fiap.bean.VigiaNoturno;

import javax.swing.*;

public class MainPagamento {

    public static void main(String[] args) {

        int opcao, continuar = 0;

        do {

            try {

                opcao = Integer.parseInt(
                        JOptionPane.showInputDialog("Escolha o tipo de funcionário:\n1. Vigia Noturno\n2. Vendedor\n3. Freelancer\n4. Sair")
                );

                switch (opcao) {

                    case 1:

                        VigiaNoturno vigiaNoturno = new VigiaNoturno();

                        vigiaNoturno.setNome(JOptionPane.showInputDialog("Digite o nome do vigia"));

                      vigiaNoturno.setValorHoraTrabalho(Float.parseFloat(JOptionPane.showInputDialog("Digite o valor da hora do vigia")));

                      vigiaNoturno.setAdicionalNoturno(Float.parseFloat(JOptionPane.showInputDialog("Digite o adicional noturno do vigia")));

                        JOptionPane.showMessageDialog(null,String.format("Vigia Noturno: %s\nValor da hora: %.2f\nAdicional noturno: %.2f\n\nSalário: %.2f", vigiaNoturno.getNome(), vigiaNoturno.getValorHoraTrabalho(), vigiaNoturno.getAdicionalNoturno(), vigiaNoturno.calcularSalario()),"Resultado", JOptionPane.INFORMATION_MESSAGE);

                        break;

                    case 2:
                        Vendedor vendedor = new Vendedor();

                        vendedor.setNome(JOptionPane.showInputDialog("Digite o nome do vendedor"));
                        vendedor.setValorHoraTrabalho(Float.parseFloat(JOptionPane.showInputDialog("Digite o valor da hora do vendedor")));
                        vendedor.setComissao(Float.parseFloat(JOptionPane.showInputDialog("Digite o valor da comissão")));
                        JOptionPane.showMessageDialog(null, String.format("Vendedor(a): %s\nValor da hora: %.2f\nValor comissão: %.2f\n\nSálario: %.2f", vendedor.getNome(), vendedor.getValorHoraTrabalho(), vendedor.getComissao(), vendedor.calcularSalario()),"Resultado", JOptionPane.INFORMATION_MESSAGE);
                        break;

                    case 3:
                        Freelancer  freelancer = new Freelancer();
                        freelancer.setNome(JOptionPane.showInputDialog("Digite o nome do freelancer"));
                        freelancer.setValorHoraTrabalho(Float.parseFloat(JOptionPane.showInputDialog("Digite o valor da hora do freelancer")));
                        freelancer.setCnpj(Integer.parseInt(JOptionPane.showInputDialog("\"Digite o CPNJ do Freelancer")));

                        JOptionPane.showMessageDialog(null, String.format("Vendedor(a): %s\nValor da hora: %.2f\nValor comissão: %.2f\n\nSálario: %.2f", freelancer.getNome(), freelancer.getValorHoraTrabalho(), freelancer.getCnpj(), freelancer.calcularSalario()),"Resultado", JOptionPane.INFORMATION_MESSAGE);
                        break;

                   case 4:
                       JOptionPane.showMessageDialog(null, "Programa Encerrado");
                       System.exit(0);
                       break;

                    default:
                        JOptionPane.showMessageDialog(null, "Escolha uma opção válida!", "ERRO", JOptionPane.ERROR_MESSAGE);
                }

                continuar = JOptionPane.showConfirmDialog(
                        null,
                        "Deseja continuar?",
                        "Continuação",
                        JOptionPane.YES_NO_OPTION
                );

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Digite apenas números válidos!\n" + "Use ponto invés de virgula.\nSe quiser sair, volte para o menu e digite 4.", "ERRO", JOptionPane.ERROR_MESSAGE
                );
            }

        } while (continuar == JOptionPane.YES_OPTION);

        JOptionPane.showMessageDialog(null, "Programa encerrado!", "Fim", JOptionPane.WARNING_MESSAGE);
    }
}