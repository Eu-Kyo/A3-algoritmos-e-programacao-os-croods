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
    Map<Integer, Produto> mapQntProd = new HashMap<>();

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

            Map<Integer, Produto> mapQntProd = new HashMap<>();

            if (p == null){
                System.out.println("ERRO: Produto não encontrado! :(");
            } else if(qntd >= sacola.length){
                System.out.println("ERRO: A Sacola está cheia! >:0");
            } else {
                sacola[qntd] = p;
                mapQntProd.put(p.getIdProd(), p);
                qntd++;
                System.out.println("> " + p.nome + " foi adicionado à Sacola! ;)");
                System.out.println("DEBUG: " + mapQntProd.get(codProd).nome);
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
            if(mapQntProd.containsValue(sacola[i].getIdProd())){
                System.out.println("Se repete: " + sacola[i]);
            }
        }
        return precoFinal;
    }

    public void imprimirFinal(){
        Screen.clear();
        do{
            System.out.println("> Compra finalizada! :D");
            System.out.println("=======================");
            imprimir();
            System.out.println("Preço final: "+ precoFinal);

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
