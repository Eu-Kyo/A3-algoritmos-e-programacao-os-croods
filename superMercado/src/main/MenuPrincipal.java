package src.main;
import java.util.Scanner;

import src.main.administracao.AcessarMenuAdmin;
import src.main.clientes.ListaClientes;
import src.main.clientes.MenuClientes;
import src.main.clientes.Sacola;
import src.main.estoque.*;

public class MenuPrincipal {
    public MenuPrincipal(){
        ListaProdutos listaProd = new ListaProdutos();
        listaProd.carregarDados();
    }

    public void exibirMenu() {
        Scanner sc = new Scanner(System.in);
        int opcao;

        AcessarMenuAdmin menuAdm = new AcessarMenuAdmin();
        ListaProdutos listaProd = new ListaProdutos();      // Eu já chamei o listaprodutos no construtor.. eu posso remover daqui?
        MenuClientes menuCli = new MenuClientes();          // Se sim, então eu posso adicionar tudo isso no construtor
        MenuProdutos menuProd = new MenuProdutos();
        ListaClientes listaCli = new ListaClientes();
        Sacola sacola = new Sacola();
        

        do {    
            System.out.println("=======| Menu Principal |=======");
            System.out.println("================================");
            System.out.println("1. Ver Produtos");          // ListaProdutos
            System.out.println("2. Menu do Cliente");       // MenuClientes
            System.out.println("3. Realizar Compra");       // Sacola
            System.out.println("4. Menu Admin");            // MenuADM
            System.out.println("0. Sair");
            System.out.println("Escolha uma opção:");
            
            opcao = sc.nextInt();
            sc.nextLine();
            
            switch (opcao) {
                case 1 -> listaProd.imprimirID();
                case 2 -> menuCli.menu();
                case 3 -> menuProd.menu();
                case 4 -> menuAdm.AdmMenu();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
            
        } while (opcao != 0);
        sc.close();

    }
}