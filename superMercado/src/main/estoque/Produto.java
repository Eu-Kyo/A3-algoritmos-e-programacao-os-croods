package src.main.estoque;
public class Produto {
    public String nome;
    double preco;
    private int idProd;

    public Produto(){}

    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }

    public int getIdProd(){
        return idProd;
    }
    public Double getPreco(){return preco;}
    public void setPreco(double preco){this.preco = preco;}
    public void setIdProd(int idProd){
        this.idProd = idProd;
    }
    public void imprimirID(){           // idProd é definido no próprio produto, diferente do codProd
        System.out.println("ID: "+ idProd + " | Nome: " + nome + " | Preço:" + preco);
    }
    public void imprimirCod(int codProd){
        System.out.println("COD: "+ codProd + " | Nome: " + nome + " | Preço:" + preco);
    }
}
