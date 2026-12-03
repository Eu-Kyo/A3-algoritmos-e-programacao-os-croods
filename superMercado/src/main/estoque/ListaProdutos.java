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
        p.setIdProd(proximoId());
        lista[qntd] = p;
        qntd++;
    }
    private int proximoId(){    // Percorre toda a lista(baseado na quantidade), verificando se o indice atual é maior que o anterior.
        int maior = 0;          // Se for maior, retorna o indice maior + 1, o que permite definir o proximo ID
        for (int i = 0; i < qntd; i++){
            if (lista[i].getIdProd() > maior){
                maior = lista[i].getIdProd();
            }
        }
        return maior + 1;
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

    public void alterar(){}

    public void remover(){          // Interação com usuário para escolher o produto a ser removido
        System.out.println("Tchau Produto");
        AcessarMenuAdmin menuAdmin = new AcessarMenuAdmin();        // o certo é não precisar de senha, vou resolver isso depois
        menuAdmin.AdmMenu();

    }

    public void removerProduto(){   // Depois da escolhe do produto, ele é removido da lista

    }
    public void imprimirCod(){          // Cod variável, relacionado com a posição na sacola
        carregarDados();                // Carregar os dados antes de chamar qualquer método relacionado com a lista, senão mostra a lista desatualizada
        Screen.clear();
        System.out.println("=====| PRODUTOS NA SACOLA |=====");
        for(int i = 1; i < qntd; i++){
            lista[i].imprimirCod(i);
        }
        System.out.println("Digite (0) para sair");
    }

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
        System.out.println("> ERRO: Função não implementada no momento!");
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