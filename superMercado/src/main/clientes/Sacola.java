package src.main.clientes;
/*  
    Classe pra separar o controle do Estoque (admin) com o controle da Sacola(cliente)
*/
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import src.main.CsvUtil;
import src.main.Screen;
import src.main.estoque.ListaProdutos;
import src.main.estoque.Produto;

public class Sacola {
    public Produto sacola[];
    public double precoFinal;
    static int qntd;
    ListaProdutos listaProd = new ListaProdutos();      // Carrego os dados direto no construtor

    public Sacola(){
        sacola = new Produto[1000];
        qntd = 0;
        precoFinal = 0;
        listaProd.carregarDados();
        carregarSacola();
    }

    public void adicionar(){
        Screen.clear();
        listaProd.carregarDados();
        carregarSacola();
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
        carregarSacola();
        if (qntd <= 1) {
            System.out.println("\nSacola vazia! Adicione alguns produtos para começar. ^~^\n");
        }else {
            System.out.println("\n======| SACOLA |======");
            for (int i = 1; i < qntd; i++) {
                sacola[i].imprimirCod(i);   // Alternativa pra nn precisar definir o for como 0
            }
        }
        System.out.println("======================");
    }

    public void remover(){
        Scanner sc = new Scanner(System.in);
        do{
            Screen.clear();
            if(qntd <= 1) {
                Screen.clear();
                System.out.println("ERRO! A sacola está vazia! >:0\n");
                break;
            }
            else {
                imprimir();
                System.out.println("\n> Qual item deseja remover? (COD)");
                System.out.println("===================================");
                int codProd = sc.nextInt();
                //System.out.println("> " + sacola[codProd].nome + " foi removido!");
                removerSacola(codProd);
                salvarSacola();
            }

        }while (true);
    }

    public void removerSacola(int codProd){
        for(int i = codProd; i < qntd; i++){
            sacola[i] = sacola[i+1];
        }
        qntd--;
        salvarSacola();
    }

    public void salvarSacola() {

        Produto sacolaProd[] = new Produto[qntd];
        for (int i = 0; i < qntd; i++){
            sacolaProd[i] = sacola[i];
        }
        CsvUtil.salvar(sacolaProd, "./superMercado/src/main/csv/sacola.csv");
    }

    public void carregarSacola(){
        Produto[] sacolaProd = CsvUtil.ler("./superMercado/src/main/csv/sacola.csv", Produto.class);
        for (int i = 0; i < sacolaProd.length; i++){
            sacola[i] = sacolaProd[i];
        }
        qntd = sacolaProd.length;
    }

    public double calcularTotal() {
        for (int i = 0; i < qntd; i++) {
            double precoProd = sacola[i].getPreco();
            precoFinal += precoProd;
        }
        return precoFinal;
    }

    public void imprimirFinal(){
        Screen.clear();
        do{
            System.out.println("\n> Compra finalizada! :D");
            imprimir();
            System.out.println("> TOTAL: "+ precoFinal);
            System.out.println("> Quantidade: "+ qntd);

            break;
        }while (true);

    }

    public void finalizar(){
        Screen.clear();
        System.out.println("============================");
        System.out.println("> Deseja finalizar a compra?");
        do{
            System.out.println("1. Sim");
            System.out.println("0. Sair");
            Scanner sc = new Scanner(System.in);
            int opcao = sc.nextInt();
            switch (opcao){
                case 1 -> {
                    System.out.println("> Compra finalizada! :D");
                    calcularTotal();
                    imprimirFinal();
                    return;
                }
            }
            if(opcao==0){break;}
        }
        while (true);
    }
}
