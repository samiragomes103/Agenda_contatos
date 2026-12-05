package br.edu.Principal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dao.ContatoDAO;
import modelo.Contato;
import serviço.Agenda;
import uteis.Uteis;

public class principal {
	
	public static void main(String[] args) {

		List<Contato> contatos = new ArrayList<>();

		ContatoDAO.carregarContatos(contatos);
        
        int opcao;
        
        Scanner sc = new Scanner(System.in);
        
        Uteis.mostraInicializacao(); 

        while (true) {
        	Uteis.mostraMenu();
            opcao = Uteis.selecionaOpcao(sc);

            switch (opcao) {
                case 1-> Agenda.adicionar(sc, contatos);           	
                case 2-> Agenda.listar(contatos);
                case 3-> Agenda.pesquisar(sc, contatos);
                case 4-> Agenda.atualizar(sc, contatos);           	
                case 5-> Agenda.excluir(sc, contatos);          	
                case 6-> {
                	ContatoDAO.salvarContatos(contatos);
                	Uteis.sair();
                	sc.close();
                	return;
                }
                case 7-> Uteis.sobre();
                default -> System.out.println("Opção Inválida!");
            }
        }
    }	
}