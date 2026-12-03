package src.main.clientes;
/*  
    Classe pra separar o controle do Estoque (admin) com o controle da Sacola(cliente)
*/
import java.util.Scanner;

import src.main.Screen;
import src.main.estoque.ListaProdutos;
import src.main.estoque.Produto;

public class Sacola {
    public Produto sacola[];
    static int qntd;
    ListaProdutos listaProd = new ListaProdutos();      // Carrego os dados direto no construtor

    public Sacola(){
        sacola = new Produto[1000];
        qntd = 0;
        listaProd.carregarDados();
    }

    public void adicionar(){
        Screen.clear();
        listaProd.carregarDados();
        Scanner sc = new Scanner(System.in);
        int codProd;

        do {
            listaProd.imprimirID();
            System.out.println("> Qual produto deseja adicionar na sacola? (ID)");
            System.out.println("===================================================");
            codProd = sc.nextInt();

            if(codProd== 0){break;}     // Caso seja 0, volta pro menu
            //sc.nextLine();      // buffer wow

            Produto p = listaProd.buscarPorId(codProd);

            if (p == null){
                System.out.println("ERRO: Produto não encontrado! :(");
            } else if(qntd >= sacola.length){
                System.out.println("ERRO: A Sacola está cheia! >:0");
            } else {
                sacola[qntd] = p;
                qntd++;
                System.out.println("> " + p.nome + " foi adicionado à Sacola! ;)");
            }
            salvarSacola();
            imprimir();
        }
        while(true);
    }
    
    public void imprimir(){
        Screen.clear();
        System.out.println("======| SACOLA |======");
        for (int i = 0; i < qntd; i++){
            sacola[i].imprimirCod(i + 1);   // Alternativa pra nn precisar definir o for como 0
        }
        System.out.println("======================");
    }

    public void remover(){}

    public void salvarSacola() {      // salvar e finalizar são os mesmos? (não são)
        // Aqui vai funcionar que nem o salvamento dos produtos criados
        // Quando for chamado, vai ser criada um arquivo csv com a sacola

    }

    public void carregarSacola(){}

    public void finalizar(){}
}
