import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

class ContaBancaria {
    Scanner sc = new Scanner(System.in);
    Scanner dados = new Scanner(System.in);
    Scanner val = new Scanner(System.in);

    //CLIENTE
    private String cliente;
    private int idade;
    private String CPF;
    private String AGC;
    private String logradouro;
    private double mensal;
    private double transfer;
    private String dataTransfer;
    private String dataExtrato;
    int opt;

    // GETTERS
    public String getDataExtrato(){
        return this.dataExtrato;
    }

    public String getDataTransfer(){
        return this.dataTransfer;
    }

    public double getTransfer(){
        return this.transfer;
    }

    public double getMensal(){
        return this.mensal;
    }

    public String getLogradouro(){
        return this.logradouro; }

    public String getCliente() {
        return this.cliente; }

    public int getIdade() {
        return this.idade; }

    public String getCPF() {
        return this.CPF; }

    public String getAGC() {
        return this.AGC; }

    //SETTERS
    public String setDataExtrato(){
        return this.dataExtrato = dataExtrato;
    }

    public String setDataTransfer(String dataTransfer){
        return this.dataTransfer = dataTransfer;
    }

    public double setTransfer(double transfer){
        return this.transfer = transfer;
    }

    public double setMensal(double mensal){
        return this.mensal = mensal;}

    public String setLogradouro(String logradouro){
        return this.logradouro = logradouro; }

    public String setCliente(String cliente) {
        return this.cliente = cliente; }

    public int setIdade(int idade) {
        return this.idade = idade; }

    public String setCPF(String CPF) {
        return this.CPF = CPF; }

    public String setAGC(String AGC) {
        return this.AGC = AGC; }

    private int conta;
    private double saldo;
    private String tipo;
    private double depositar;
    private double sacar;

    // Getters da classe ContaBancaria
    public double getSacar(){
        return this.sacar; }

    public double getDepositar(){
        return this.depositar; }

    public int getConta() {
        return this.conta; }

    public double getSaldo() {
        return this.saldo; }

    public String getTipo() {
        return this.tipo; }

    //Setters da classe ContaBancaria
    public double setDepositar(double depositar){
        return this.depositar = depositar; }

    public int setConta(int Conta) {
        return this.conta = Conta; }

    public double setSaldo(double saldo) {
        return this.saldo = saldo; }

    public String setTipo(String tipo) {
        return this.tipo = tipo; }

    public double setSacar(double sacar){
        return this.sacar = sacar; }

    public boolean isCpfValido(String cpf) {
        String cpfNumeros = cpf.replaceAll("[^0-9]", "");
        if (cpfNumeros.length() != 11) return false;
        if (cpfNumeros.matches("(\\d)\\1{10}")) return false;
        try {
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += Integer.parseInt(String.valueOf(cpfNumeros.charAt(i))) * (10 - i);
            }
            int resto = soma % 11;
            int digito1 = (resto < 2) ? 0 : 11 - resto;
            if (digito1 != Integer.parseInt(String.valueOf(cpfNumeros.charAt(9)))) return false;
            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += Integer.parseInt(String.valueOf(cpfNumeros.charAt(i))) * (11 - i);
            }
            resto = soma % 11;
            int digito2 = (resto < 2) ? 0 : 11 - resto;
            return digito2 == Integer.parseInt(String.valueOf(cpfNumeros.charAt(10)));
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public Endereco buscarEndereco(String cep) {
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                String jsonBody = response.body();
                if (jsonBody.contains("\"erro\": true")) { return null; }
                return new Gson().fromJson(jsonBody, Endereco.class);
            } else {
                System.out.println("Erro na busca do CEP. Código de status: " + response.statusCode());
                return null;
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Ocorreu um erro ao buscar o CEP: " + e.getMessage());
            return null;
        }
    }

    public String emitirCartao(String endereco) {
        setLogradouro(endereco);
        return "Emitimos o seu cartão de crédito e ele está previsto para chegar em seu endereço: " + getLogradouro() + " em até 10 dias úteis.";
    }

    public void clientLogin() {
        System.out.println("Faça o login para entrar em sua conta e realizar operações" + System.lineSeparator());
        System.out.println("INSIRA O SEU NOME COMPLETO!");
        setCliente(dados.nextLine()) ;
        System.out.println("INSIRA SUA IDADE");
        setIdade(dados.nextInt()) ;
        System.out.println("INSIRA O SEU CPF");
        setCPF(dados.next());
        System.out.println("INSIRA A SUA AGÊNCIA");
        setAGC(dados.next()) ;
        System.out.println("INSIRA A SUA CONTA");
        setConta((dados.nextInt()));
    }

    public void cliente() {
        System.out.println("DADOS DO CLIENTE" + System.lineSeparator());
        System.out.println("NOME: " + getCliente());
        System.out.println("IDADE: " + getIdade() + " anos");
        System.out.println("CPF: " + getCPF());
        System.out.println("AGÊNCIA: " + getAGC());
        System.out.println("CONTA: " + getConta());
        System.out.println("TIPO: " + getTipo());
    }

    public void abrirConta() {
        System.out.println("Seja bem vindo ao nosso banco, pressione [1] para abrir uma nova conta!");
        int opt = sc.nextInt();
        sc.nextLine();
        if (opt == 1) {
            System.out.println("insira seu Nome completo..." );
            setCliente(dados.nextLine()) ;
            System.out.println("agora insira seu CPF...");
            setCPF(dados.next());
            System.out.println("Seja Bem-Vindo " + getCliente() + " sua conta foi criada com sucesso e conta corrente foi definido como padrão. Sua agencia é " + getAGC()
                    + " e sua conta é " + getConta() + System.lineSeparator());
            sc.nextLine();
        }
        System.out.println("agora que sua conta foi criada, liberamos a opção de abrir uma conta poupança em sua conta, se tiver interesse pressione [2]");
        opt = sc.nextInt();
        if (opt == 2) {
            System.out.println("Conta poupança criada com sucesso!");
        }
    }

    public void fecharConta() {
        System.out.println("Olá " + getCliente() + " Deseja encerrar sua conta? Se sim digite [1] se não digite [0] para sair");
        int opt = sc.nextInt();
        int opt2 = sc.nextInt();
        if (opt == 1) {
            System.out.println("Sua conta foi encerrada");
        } else if (opt == 0) {
            System.out.println("Operação cancelada, saindo...");
        } else {
            System.out.println("insira uma opção válida");
        }
    }

    public void saldo(){
        setSaldo(saldo);
        System.out.println("O seu saldo atual é: R$" + this.getSaldo());
    }

    public void saque(){
        System.out.println("Qual valor você deseja sacar " + getCliente() + "?");
        double valorSaque = sc.nextDouble();
        if (valorSaque > getSaldo()) {
            System.out.println("Operação falhou. Saldo insuficiente.");
        } else if (valorSaque <= 0) {
            System.out.println("Valor de saque inválido.");
        } else {
            setSaldo( getSaldo() - valorSaque );
            System.out.println("Saque de R$" + valorSaque + " realizado com sucesso.");
        }
    }

    public void depositar() {
        System.out.println("Qual valor você deseja depositar " + getCliente() + "?");
        double valor = val.nextDouble();
        if (valor > 0) {
            this.saldo += valor;
            setDepositar(valor);
            System.out.println("Depósito realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public String mensalidade() {
        double taxaMensal = 10.00;
        if(getSaldo() >= taxaMensal) {
            setSaldo(getSaldo() - taxaMensal);
            setMensal(taxaMensal);

            return  "Pagamento da mensalidade de R$ 10,00 realizado com sucesso!";

        }else {
            return "Saldo insuficiente, trabalhe mais para pagar a mensalidade!";
        }
    }
    public String transferir(Map<String, ContaBancaria> bancoDeContas, String cpfDestino, double valor) {
        String cpfDestinoNumeros = cpfDestino.replaceAll("[^0-9]", "");
        String cpfOrigemNumeros = this.getCPF().replaceAll("[^0-9]", "");

        if (valor <= 0) {
            return "O valor da transferência deve ser positivo.";
        }
        if (this.getSaldo() < valor) {
            return "Saldo insuficiente para realizar a transferência.";
        }
        if (cpfDestinoNumeros.equals(cpfOrigemNumeros)) {
            return "Você não pode transferir dinheiro para sua própria conta.";
        }
        if (!bancoDeContas.containsKey(cpfDestinoNumeros)) {
            return "A conta de destino com o CPF informado não foi encontrada.";
        }

        ContaBancaria contaDestino = bancoDeContas.get(cpfDestinoNumeros);

        this.setSaldo(this.getSaldo() - valor);
        contaDestino.setSaldo(contaDestino.getSaldo() + valor);

        setTransfer(valor);
        setDataTransfer(cpfDestino);

        return String.format("Transferência de R$ %.2f realizada com sucesso para %s!", valor, contaDestino.getCliente());
    }
    public String transferencia() {
        double transfer = val.nextDouble();
        System.out.println("Insira o CPF da pessoa que deseja realizar uma transferência");
        String dataTransfer = dados.nextLine();


        if (getSaldo() >= transfer) {
            setSaldo(getSaldo() - transfer);
            setTransfer(transfer);
            return "Transferencia realizada com sucesso no valor de R$" + getTransfer() + "para o CPF " + getDataTransfer() ;


        }else {
            return "Error, tente novamente mais tarde!";
        }
    }

    public double extrato(){
        double showExtract = this.transfer - this.saldo;

     return showExtract;

    }


    public void options() {
        System.out.println("Seja bem vindo " + getCliente() + " ! Qual serviço bancário o senhor(a) gostaria de realizar? ");
        System.out.println("=======================================================");
        System.out.println("|[1] para consultar saldo                             |");
        System.out.println("|[2] para realizar um saque                           |");
        System.out.println("|[3] para realizar um depósito                        |");
        System.out.println("|[4] para Transferências bancárias                    |");
        System.out.println("|[5] para emitir uma nova senha do cartão de crédito  |");
        System.out.println("=======================================================");
        opt = sc.nextInt();
        if (opt == 1) {
            System.out.println("O saldo atual é de: R$" + getSaldo());
        } else if (opt == 2) {
            System.out.println("Qual valor você deseja sacar?");
            double valorSaque = sc.nextDouble();
            if (valorSaque > getSaldo()) {
                System.out.println("Operação falhou. Saldo insuficiente.");
            } else if (valorSaque <= 0) {
                System.out.println("Valor de saque inválido.");
            } else {
                setSaldo( getSaldo() - valorSaque );
                System.out.println("Saque de R$" + valorSaque + " realizado com sucesso.");
            }
        } else if (opt ==3 ) {
            System.out.println("Para realizar um deposito, primeiro insira o valor desejado");
            depositar();
            System.out.println("O valor realizado em deposito é de : R$" + getDepositar());
        }
    }
}