package src.main.estoque;
import src.main.administracao.AcessarMenuAdmin;
/* 
    Lista Clientes e Lista Produtos tem, basicamente falando, os mesmos métodos, só mudando o contexto 
*/
import java.util.Scanner;

import src.main.CsvUtil;
import src.main.MenuPrincipal;
import src.main.Screen;

public class ListaProdutos{
    public Produto lista[];
    public int qntd;

    public ListaProdutos(){
        lista = new Produto[100];
        qntd = 0;
    }

    public void cadastrar(){
        carregarDados();
        Screen.clear();
        Scanner sc = new Scanner(System.in);
        System.out.println("====| CADASTRO DE PRODUTOS |====");
        System.out.println("- - - - - - - - - - - - - - - -");
        System.out.println("> Qual o nome do Produto?");
        String nome = sc.nextLine();
        System.out.println("> Qual o preço do Produto?");
        Double preco = sc.nextDouble();

        Produto p = new Produto(nome, preco);
        adicionar(p);
        salvar();
    } 

    public void adicionar(Produto p){        // Adiciona o produto à lista de produtos(ADM)
        if (qntd >= lista.length){
            System.out.println("\n> ERRO: Estoque cheio! x0\n");
            return;
        }
        p.setIdProd(proximoId());
        int pos = 1;    // o indice 0 fica pra um objeto vazio(que nem na sacola)
        while (pos < qntd && lista[pos].getIdProd() < p.getIdProd()){
            pos++;      // Repete enquanto a posição e o id do produto atual forem menores que o produto criado
        }
        for (int i = qntd; i > pos; i--){
            lista[i] = lista[i-1];
        }
        lista[pos] = p;
        qntd++;
    }
    private int proximoId(){    // Percorre to do o array verificando se o ID está disponível
        int id = 1;             // Caso esteja, ele retorna e consigo adicionar um produto no lugar
        while (buscarPorId(id) != null){
            id++;
        }
        return id;              // Fazendo assim, ele consegue "preencher" os buracos livres
    }

    public Produto buscarPorId(int id){
        for (int i = 1; i < qntd; i++){
            if(lista[i].getIdProd() == id){
                return lista[i];
            }
        }
        return null;
    }

    public int indicePorId(int id){     // Percorre a lista e retorna o indice do produto correspondente
        for (int i = 1; i < qntd; i++){
            if (lista[i].getIdProd() == id){
                return i;
            }
        }
        return 0;           // 0 para exibir o menu (por isso o Csv e o for começam em 1)
    }

    public void alterar(){
        Scanner sc = new Scanner(System.in);
        imprimirID();
        System.out.println("> Qual produto deseja alterar?");
        int id = sc.nextInt();
        System.out.println("> Qual o novo preço?");
        double novoPreco = sc.nextDouble();

        if(alterarProd(id, novoPreco)){
            System.out.println("Alterado com sucesso! XD");
        }else{
            System.out.println("Produto não encontrado D:");
        }
    }
    public boolean alterarProd(int id, double novoPreco){
        Produto p = buscarPorId(id);
        if(p == null || novoPreco < 0){return false;}
        p.setPreco(novoPreco);
        salvar();
        return true;
    }

    public void remover(){          // Interação com usuário para escolher o produto a ser removido
        Scanner sc = new Scanner(System.in);
        do {
            Screen.clear();
            carregarDados();

            int op = sc.nextInt();
            if (op == 0){break;}

            if (qntd <= 1){
                Screen.clear();
                System.out.println("\n ERRO! O Estoque está sem produtos... :/");
                return;
            }else{
                imprimirID();
                System.out.println("\nQual produto deseja remover do Estoque? (COD)");
                System.out.println("===============================================");
                int idProd = sc.nextInt();
                removerProduto(idProd);
                salvar();
            }
        }while (true);
    }

    public void removerProduto(int idProd){   // Depois da escolhe do produto, ele é removido da lista
        int indice = -1;
        if (idProd > 0){
            indice = indicePorId(idProd);
        }
        if (indice == -1){
            System.out.println("ERRO! Produto não encontrado. :x");
            return;
        }
        for (int i = indice; i < qntd-1; i++){
            lista[i] = lista[i+1];
        }
        lista[qntd-1] = null;                   // Serve pra limpar o último produto depois da remoção
        qntd--;
        salvar();
    }
//    public void imprimirCod(){          // Cod variável, relacionado com a posição na sacola
//        carregarDados();                // Carregar os dados antes de chamar qualquer méto do relacionado com a lista, senão mostra a lista desatualizada
//        Screen.clear();
//        System.out.println("=====| PRODUTOS NA SACOLA |=====");
//        for(int i = 1; i < qntd; i++){
//            lista[i].imprimirCod(i);
//        }
//        System.out.println("Digite (0) para sair");
//    }

    public void imprimirID(){           // ID único relativo à ordem de criação. Mostra apenas os produtos criados
        carregarDados();
        Screen.clear();
        do {
            System.out.println("=====| PRODUTOS EM ESTOQUE |=====");
            for (int i = 1; i < qntd; i++) {
                lista[i].imprimirID();
            }
            Scanner sc = new Scanner(System.in);
            // RESOLVER:
            // talvez de pra arrumar e tirar essa repetição dos menus
            System.out.println("Digite (0) para sair");

            int opcao = sc.nextInt();
            if (opcao == 0) {break;}
            else {return;}
        }while (true);
    }
    public void buscar(){
        carregarDados();
        Scanner sc = new Scanner(System.in);
        System.out.println("> Qual ID deseja procurar?");
        int id = sc.nextInt();

        Produto p = buscarPorId(id);
        if (p == null){System.out.println("ERRO: Produto não encontado.");}
        else {p.imprimirID();}
    }

    public void salvar(){
        Produto prods[] = new Produto[qntd];
        for(int i = 0; i < qntd; i++){
            prods[i] = lista[i];
        }
        CsvUtil.salvar(prods, "./superMercado/src/main/csv/listaProdutos.csv");
    }

    public void carregarDados(){
        Produto[] prods = CsvUtil.ler("./superMercado/src/main/csv/listaProdutos.csv", Produto.class);
        for(int i = 0; i < prods.length; i++){
            lista[i] = prods[i];
        }
        qntd = prods.length;
    }
}