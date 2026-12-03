package src.main.clientes;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.io.BufferedReader;
import src.main.MenuPrincipal;

public class CadastrarClientes {
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    int opcao;
    Scanner sc = new Scanner(System.in);
    public void menu() {
        MenuPrincipal menuPrincipal = new MenuPrincipal();
        System.out.println("====| Menu de Cadastro de Clientes |====");
        System.out.println("========================================");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Checar Informação Própria");
        System.out.println("3. Listar Clientes");
        System.out.println("4. Sair para o Menu Principal");
        System.out.print("Escolha uma opção: ");

    do {
        int opcao = sc.nextInt();
        sc.nextLine();

    switch (opcao) {
        case 1 -> cadastrarCliente();
        case 2 -> checarInformacaoPropria();
        case 3 -> listarClientes();
        case 4 -> menuPrincipal.exibirMenu();

        default -> System.out.println("Opção inválida.");
    }
} while (opcao != 3);
    }

    private void cadastrarCliente() {
        Scanner sc = new Scanner(System.in);
        arrumarNome();
        arrumarCpf();
        arrumarTelefone();
        arrumarEmail();

        salvarCliente();
        System.out.println("Cliente cadastrado com sucesso!");
        menu();
    }
    private void checarInformacaoPropria() {
        MenuPrincipal menuPrincipal = new MenuPrincipal();
        do {
            Scanner sc = new Scanner(System.in);
            System.out.println("Qual informação você deseja checar?");
            System.out.println("1. Nome");
            System.out.println("2. CPF");
            System.out.println("3. Telefone");
            System.out.println("4. Email");
            System.out.println("5. Voltar");
            System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();
        sc.nextLine();
        switch (opcao) {
            case 1 -> System.out.println("Nome: " +this.nome);
            case 2 -> System.out.println("CPF: " + this.cpf);
            case 3 -> System.out.println("Telefone: " + this.telefone);
            case 4 -> System.out.println("Email: " + this.email);
            case 5 -> menuPrincipal.exibirMenu();
            default -> System.out.println("Opção inválida.");
        }
        }
        while (opcao < 1 || opcao > 5);
    }
    private String arrumarNome() {
        do {
            System.out.print("Digite o nome do cliente: ");
            this.nome = sc.nextLine();
            if (this.nome == null || this.nome.isEmpty()) {
                IO.println("O nome não pode ser nulo ou vazio.");
            }
            this.nome = this.nome.trim();
            this.nome = this.nome.replaceAll("\\s+", " ");
        }while (this.nome.isEmpty());
        IO.println("Nome Registrado com sucesso!");
        return this.nome;
    }
    private String arrumarCpf() {

        do {
            System.out.print("Digite o CPF do cliente: ");
            this.cpf = sc.nextLine().trim();

            this.cpf = this.cpf.replace(".", "").replace("-", "");

            if (this.cpf.isEmpty()) {
                IO.println("O CPF não pode estar vazio.");
            }
            else if (!this.cpf.matches("[0-9]{11}")) {
                IO.println("O CPF precisa conter exatamente 11 números.");
            }
            else if (temNumerosRepetidos()) {
                IO.println("CPF inválido: todos os dígitos são idênticos.");
            }
            else if (!validarCpf()) {
                IO.println("CPF inválido. Os dígitos verificadores não conferem.");
            }

        } while (!this.cpf.matches("[0-9]{11}") || temNumerosRepetidos() || !validarCpf());
        IO.println("CPF cadastrado com sucesso!");
        return this.cpf;
    }
    private boolean temNumerosRepetidos() {
        char primeiroDigito = this.cpf.charAt(0);

        for (int i = 1; i < this.cpf.length(); i++) {
            if (this.cpf.charAt(i) != primeiroDigito) {
                return false;
            }
        }
        return true;
    }
    private boolean validarCpf() {
        int soma = 0;

        for (int i = 0; i < 9; i++) {
            int digito = this.cpf.charAt(i) - '0';
            soma += digito * (10 - i);
        }

        int resto = soma % 11;
        int primeiroDigito = (resto < 2) ? 0 : 11 - resto;

        soma = 0;

        for (int i = 0; i < 10; i++) {
            int digito = this.cpf.charAt(i) - '0';
            soma += digito * (11 - i);
        }

        resto = soma % 11;
        int segundoDigito = (resto < 2) ? 0 : 11 - resto;

        return primeiroDigito == (this.cpf.charAt(9) - '0')
                && segundoDigito == (this.cpf.charAt(10) - '0');
    }

    private String arrumarTelefone() {
        do {
            IO.println("Digite seu telefone:");
            this.telefone = sc.nextLine().trim();

            this.telefone = this.telefone
                    .replace("(", "")
                    .replace(")", "")
                    .replace("-", "")
                    .replace(" ", "");

            if (!this.telefone.matches("[0-9]{10,11}")) {
                IO.println("Telefone inválido. Digite DDD + número");
            }

        } while (!this.telefone.matches("[0-9]{10,11}"));
        IO.println("Telefone Registrado com sucesso!");
        return this.telefone;
    }
    private String arrumarEmail() {
        do {
            IO.println("Digite seu email:");
            this.email = sc.nextLine().trim();

            if (!this.email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                IO.println("Email inválido. Tente novamente.");
            }

        } while (!this.email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"));
        IO.println("E-mail cadastrado com sucesso!");
        return this.email;
    }
    private void salvarCliente() {
        Path arquivo = Path.of("./superMercado/src/main/csv/cadastrarClientes.csv");

        try {
            boolean precisaCabecalho =
                    !Files.exists(arquivo) || Files.size(arquivo) == 0;

            try (BufferedWriter writer = Files.newBufferedWriter(
                    arquivo,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {

                if (precisaCabecalho) {
                    writer.write("nome;cpf;telefone;email");
                    writer.newLine();
                }

                writer.write(this.nome + ";" +
                        this.cpf + ";" +
                        this.telefone + ";" +
                        this.email);

                writer.newLine();
            }

            System.out.println("Cliente salvo no arquivo!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
        }
    }
    private void listarClientes() {
        Path arquivo = Path.of("cadastrarClientes.csv");

        if (!Files.exists(arquivo)) {
            System.out.println("Nenhum cadastro encontrado.");
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(arquivo)) {

            String linha;

            // Skip the header
            reader.readLine();

            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";", -1);

                System.out.println("-------------------------");
                System.out.println("Nome: " + dados[0]);
                System.out.println("CPF: " + dados[1]);
                System.out.println("Telefone: " + dados[2]);
                System.out.println("Email: " + dados[3]);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
    //IO.println ("hello world")
}