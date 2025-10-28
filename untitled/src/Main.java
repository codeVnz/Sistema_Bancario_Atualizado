import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static Map<String, ContaBancaria> bancoDeContas = new HashMap<>();

    public static void main(String[] args) {
        criarContaDeTeste();
        exibirTelaInicial();
    }

    private static void criarContaDeTeste() {
        ContaBancaria contaTeste = new ContaBancaria();
        contaTeste.setCliente("Maria Souza");
        contaTeste.setCPF("111.111.111-11");
        contaTeste.setAGC("0001");
        contaTeste.setConta(54321);
        contaTeste.setSaldo(500);
        bancoDeContas.put("11111111111", contaTeste);
    }

    public static void exibirTelaInicial() {
        JFrame janelaInicial = new JFrame("Bem-Vindo ao Banco Digital");
        janelaInicial.setSize(400, 200);
        janelaInicial.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaInicial.setLayout(null);
        janelaInicial.setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Seja bem-vindo! O que deseja fazer?");
        titulo.setBounds(80, 20, 300, 25);
        janelaInicial.add(titulo);

        JButton botaoLogin = new JButton("Fazer Login");
        botaoLogin.setBounds(40, 70, 150, 40);
        janelaInicial.add(botaoLogin);

        JButton botaoAbrirConta = new JButton("Abrir Nova Conta");
        botaoAbrirConta.setBounds(200, 70, 150, 40);
        janelaInicial.add(botaoAbrirConta);

        botaoLogin.addActionListener(e -> {
            janelaInicial.dispose();
            exibirTelaDeLogin();
        });

        botaoAbrirConta.addActionListener(e -> {
            janelaInicial.dispose();
            exibirTelaDeAberturaConta();
        });

        janelaInicial.setVisible(true);
    }

    public static void exibirTelaDeAberturaConta() {
        JFrame janelaAbertura = new JFrame("Abertura de Conta");
        janelaAbertura.setSize(400, 420);
        janelaAbertura.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaAbertura.setLayout(null);
        janelaAbertura.setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Preencha seus dados para abrir a conta");
        titulo.setBounds(70, 10, 300, 25);
        janelaAbertura.add(titulo);

        JLabel labelNome = new JLabel("Nome Completo:");
        labelNome.setBounds(30, 50, 100, 25);
        janelaAbertura.add(labelNome);
        JTextField campoNome = new JTextField();
        campoNome.setBounds(140, 50, 200, 25);
        janelaAbertura.add(campoNome);

        JLabel labelCpf = new JLabel("CPF:");
        labelCpf.setBounds(30, 90, 100, 25);
        janelaAbertura.add(labelCpf);
        JFormattedTextField campoCpf = null;
        try {
            MaskFormatter mascaraCpf = new MaskFormatter("###.###.###-##");
            mascaraCpf.setPlaceholderCharacter('_');
            campoCpf = new JFormattedTextField(mascaraCpf);
        } catch (java.text.ParseException e) { e.printStackTrace(); }
        campoCpf.setBounds(140, 90, 200, 25);
        janelaAbertura.add(campoCpf);

        JLabel labelStatusCpf = new JLabel();
        labelStatusCpf.setBounds(140, 115, 200, 25);
        labelStatusCpf.setFont(new Font("Arial", Font.ITALIC, 12));
        janelaAbertura.add(labelStatusCpf);

        JLabel labelAgencia = new JLabel("Agência:");
        labelAgencia.setBounds(30, 150, 100, 25);
        janelaAbertura.add(labelAgencia);
        JTextField campoAgencia = new JTextField();
        campoAgencia.setBounds(140, 150, 200, 25);
        janelaAbertura.add(campoAgencia);

        JLabel labelConta = new JLabel("Conta:");
        labelConta.setBounds(30, 190, 100, 25);
        janelaAbertura.add(labelConta);
        JTextField campoConta = new JTextField();
        campoConta.setBounds(140, 190, 200, 25);
        janelaAbertura.add(campoConta);

        JButton botaoCriarConta = new JButton("Criar Conta");
        botaoCriarConta.setBounds(150, 270, 120, 30);
        janelaAbertura.add(botaoCriarConta);

        final JFormattedTextField finalCampoCpf = campoCpf;
        finalCampoCpf.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                String cpf = finalCampoCpf.getText();
                if (new ContaBancaria().isCpfValido(cpf)) {
                    labelStatusCpf.setText("✓ CPF Válido");
                    labelStatusCpf.setForeground(new Color(0, 128, 0));
                } else {
                    if (!cpf.contains("_")) {
                        labelStatusCpf.setText("✗ CPF Inválido");
                        labelStatusCpf.setForeground(Color.RED);
                    } else {
                        labelStatusCpf.setText("");
                    }
                }
            }
        });

        botaoCriarConta.addActionListener(e -> {
            String status = labelStatusCpf.getText();
            String cpf = finalCampoCpf.getText();
            String cpfNumeros = cpf.replaceAll("[^0-9]", "");

            if (!status.contains("Válido")) {
                JOptionPane.showMessageDialog(janelaAbertura, "Não é possível abrir a conta. O CPF informado é inválido.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (bancoDeContas.containsKey(cpfNumeros)) {
                JOptionPane.showMessageDialog(janelaAbertura, "Este CPF já possui uma conta em nosso banco.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ContaBancaria novaConta = new ContaBancaria();
            novaConta.setCliente(campoNome.getText());
            novaConta.setCPF(cpf);
            novaConta.setAGC(campoAgencia.getText());
            novaConta.setConta(Integer.parseInt(campoConta.getText()));
            novaConta.setSaldo(0);

            bancoDeContas.put(cpfNumeros, novaConta);

            JOptionPane.showMessageDialog(janelaAbertura, "Conta criada com sucesso! Por favor, faça o login para continuar.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            janelaAbertura.dispose();
            exibirTelaInicial();
        });

        janelaAbertura.setVisible(true);
    }

    public static void exibirTelaDeLogin() {
        JFrame janelaLogin = new JFrame("Login");
        janelaLogin.setSize(400, 300);
        janelaLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaLogin.setLayout(null);
        janelaLogin.setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Acesse sua conta");
        titulo.setBounds(140, 20, 200, 25);
        janelaLogin.add(titulo);

        JLabel labelCpf = new JLabel("Digite seu CPF:");
        labelCpf.setBounds(30, 70, 100, 25);
        janelaLogin.add(labelCpf);
        JFormattedTextField campoCpf = null;
        try {
            MaskFormatter mascaraCpf = new MaskFormatter("###.###.###-##");
            mascaraCpf.setPlaceholderCharacter('_');
            campoCpf = new JFormattedTextField(mascaraCpf);
        } catch (java.text.ParseException e) { e.printStackTrace(); }
        campoCpf.setBounds(140, 70, 200, 25);
        janelaLogin.add(campoCpf);

        JButton botaoEntrar = new JButton("Entrar");
        botaoEntrar.setBounds(140, 110, 100, 30);
        janelaLogin.add(botaoEntrar);

        JButton botaoAbrirConta = new JButton("Ainda não tenho conta");
        botaoAbrirConta.setBounds(110, 160, 180, 30);
        janelaLogin.add(botaoAbrirConta);

        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.setBounds(140, 200, 100, 30);
        janelaLogin.add(botaoVoltar);

        final JFormattedTextField finalCampoCpf = campoCpf;
        botaoEntrar.addActionListener(e -> {
            String cpf = finalCampoCpf.getText();
            String cpfNumeros = cpf.replaceAll("[^0-9]", "");

            if (bancoDeContas.containsKey(cpfNumeros)) {
                ContaBancaria contaLogada = bancoDeContas.get(cpfNumeros);

                JOptionPane.showMessageDialog(janelaLogin, "Login efetuado com sucesso!");
                janelaLogin.dispose();
                exibirTelaPrincipal(contaLogada);
            } else {
                JOptionPane.showMessageDialog(janelaLogin, "CPF não encontrado. Por favor, abra uma conta primeiro.", "Erro de Login", JOptionPane.ERROR_MESSAGE);
            }
        });

        botaoAbrirConta.addActionListener(e -> {
            janelaLogin.dispose();
            exibirTelaDeAberturaConta();
        });

        botaoVoltar.addActionListener(e -> {
            janelaLogin.dispose();
            exibirTelaInicial();
        });

        janelaLogin.setVisible(true);
    }

    public static void exibirTelaPrincipal(ContaBancaria contaLogada) {
        JFrame janelaPrincipal = new JFrame("Caixa Eletrônico");
        janelaPrincipal.setSize(500, 500);
        janelaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaPrincipal.setLayout(null);
        janelaPrincipal.setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Olá, " + contaLogada.getCliente() + "! O que deseja fazer?");
        titulo.setBounds(50, 20, 400, 25);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        janelaPrincipal.add(titulo);

        JLabel labelSaldo = new JLabel();
        atualizarSaldo(labelSaldo, contaLogada);
        labelSaldo.setBounds(50, 60, 300, 25);
        labelSaldo.setFont(new Font("Arial", Font.ITALIC, 14));
        janelaPrincipal.add(labelSaldo);

        JButton botaoDepositar = new JButton("Depositar");
        botaoDepositar.setBounds(50, 120, 180, 40);
        janelaPrincipal.add(botaoDepositar);

        JButton botaoSacar = new JButton("Sacar");
        botaoSacar.setBounds(250, 120, 180, 40);
        janelaPrincipal.add(botaoSacar);

        JButton botaoTransferir = new JButton("Transferir");
        botaoTransferir.setBounds(50, 180, 180, 40);
        janelaPrincipal.add(botaoTransferir);

        JButton botaoVerDados = new JButton("Ver Dados da Conta");
        botaoVerDados.setBounds(250, 180, 180, 40);
        janelaPrincipal.add(botaoVerDados);

        JButton botaoEmitirCartao = new JButton("Emitir Cartão");
        botaoEmitirCartao.setBounds(50, 240, 180, 40);
        janelaPrincipal.add(botaoEmitirCartao);

        JButton botaoMensalidade = new JButton("Mensalidade");
        botaoMensalidade.setBounds(250, 240, 180, 40);
        janelaPrincipal.add(botaoMensalidade);

        JButton botaoFecharConta = new JButton("Fechar Conta");
        botaoFecharConta.setBounds(50, 300, 180, 40);
        janelaPrincipal.add(botaoFecharConta);

        JButton botaoSair = new JButton("Logout / Sair da Conta");
        botaoSair.setBounds(250, 300, 180, 40);
        janelaPrincipal.add(botaoSair);

        botaoDepositar.addActionListener(e -> {
            String valorStr = JOptionPane.showInputDialog(janelaPrincipal, "Digite o valor para depositar:");
            try {
                double valor = Double.parseDouble(valorStr);
                if (valor > 0) {
                    contaLogada.setSaldo(contaLogada.getSaldo() + valor);
                    atualizarSaldo(labelSaldo, contaLogada);
                    JOptionPane.showMessageDialog(janelaPrincipal, "Depósito realizado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(janelaPrincipal, "Valor de depósito inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                if (valorStr != null) JOptionPane.showMessageDialog(janelaPrincipal, "Valor inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        botaoSacar.addActionListener(e -> {
            String valorStr = JOptionPane.showInputDialog(janelaPrincipal, "Digite o valor para sacar:");
            try {
                double valor = Double.parseDouble(valorStr);
                if (valor > contaLogada.getSaldo()) {
                    JOptionPane.showMessageDialog(janelaPrincipal, "Saldo insuficiente.", "Erro", JOptionPane.ERROR_MESSAGE);
                } else if (valor <= 0){
                    JOptionPane.showMessageDialog(janelaPrincipal, "Valor de saque inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
                else {
                    contaLogada.setSaldo(contaLogada.getSaldo() - valor);
                    atualizarSaldo(labelSaldo, contaLogada);
                    JOptionPane.showMessageDialog(janelaPrincipal, "Saque realizado com sucesso!");
                }
            } catch (Exception ex) {
                if (valorStr != null) JOptionPane.showMessageDialog(janelaPrincipal, "Valor inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        botaoTransferir.addActionListener(e -> {
            exibirTelaDeTransferencia(contaLogada, labelSaldo);
        });

        botaoVerDados.addActionListener(e -> {
            String dados = "DADOS DO CLIENTE\n\n" +
                    "NOME: " + contaLogada.getCliente() + "\n" +
                    "CPF: " + contaLogada.getCPF() + "\n" +
                    "AGÊNCIA: " + contaLogada.getAGC() + "\n" +
                    "CONTA: " + contaLogada.getConta() + "\n\n" +
                    String.format("SALDO: R$ %.2f", contaLogada.getSaldo());
            JOptionPane.showMessageDialog(janelaPrincipal, dados, "Informações da Conta", JOptionPane.INFORMATION_MESSAGE);
        });

        botaoFecharConta.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(janelaPrincipal,
                    "Olá " + contaLogada.getCliente() + ", deseja realmente encerrar sua conta?",
                    "Confirmação de Encerramento",
                    JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {
                bancoDeContas.remove(contaLogada.getCPF().replaceAll("[^0-9]",""));
                JOptionPane.showMessageDialog(janelaPrincipal, "Sua conta foi encerrada. O aplicativo será fechado.");
                System.exit(0);
            } else {
                JOptionPane.showMessageDialog(janelaPrincipal, "Operação cancelada.");
            }
        });

        botaoEmitirCartao.addActionListener(e -> {
            exibirTelaEmissaoCartao(contaLogada);
        });

        botaoMensalidade.addActionListener(e -> {
            String mensagemPergunta = "Para manter seu cartão ativo, é necessário o pagamento da taxa mensal de R$ 10,00.\nDeseja efetuar o pagamento agora?";
            int resposta = JOptionPane.showConfirmDialog(janelaPrincipal,
                    mensagemPergunta,
                    "Pagamento de Mensalidade",
                    JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {
                String resultado = contaLogada.mensalidade();
                JOptionPane.showMessageDialog(janelaPrincipal, resultado);
                atualizarSaldo(labelSaldo, contaLogada);
            } else {
                JOptionPane.showMessageDialog(janelaPrincipal, "Pagamento da mensalidade cancelado.");
            }
        });

        botaoSair.addActionListener(e -> {
            janelaPrincipal.dispose();
            exibirTelaInicial();
        });

        janelaPrincipal.setVisible(true);
    }

    public static void exibirTelaEmissaoCartao(ContaBancaria contaLogada) {
        JDialog janelaCartao = new JDialog();
        janelaCartao.setTitle("Emissão de Cartão de Crédito");
        janelaCartao.setSize(450, 400);
        janelaCartao.setLayout(null);
        janelaCartao.setLocationRelativeTo(null);
        janelaCartao.setModal(true);
        JLabel titulo = new JLabel("Endereço de Entrega");
        titulo.setBounds(150, 10, 200, 25);
        janelaCartao.add(titulo);
        JLabel labelCep = new JLabel("CEP:");
        labelCep.setBounds(30, 50, 80, 25);
        janelaCartao.add(labelCep);
        JFormattedTextField campoCep = null;
        try {
            MaskFormatter mascaraCep = new MaskFormatter("#####-###");
            mascaraCep.setPlaceholderCharacter('_');
            campoCep = new JFormattedTextField(mascaraCep);
        } catch (java.text.ParseException e) { e.printStackTrace(); }
        campoCep.setBounds(140, 50, 130, 25);
        janelaCartao.add(campoCep);
        JButton botaoBuscarCep = new JButton("Buscar");
        botaoBuscarCep.setBounds(280, 50, 100, 25);
        janelaCartao.add(botaoBuscarCep);
        JLabel labelRua = new JLabel("Rua/Logradouro:");
        labelRua.setBounds(30, 90, 100, 25);
        janelaCartao.add(labelRua);
        JTextField campoRua = new JTextField();
        campoRua.setBounds(140, 90, 240, 25);
        campoRua.setEnabled(false);
        janelaCartao.add(campoRua);
        JLabel labelBairro = new JLabel("Bairro:");
        labelBairro.setBounds(30, 130, 100, 25);
        janelaCartao.add(labelBairro);
        JTextField campoBairro = new JTextField();
        campoBairro.setBounds(140, 130, 240, 25);
        campoBairro.setEnabled(false);
        janelaCartao.add(campoBairro);
        JLabel labelCidade = new JLabel("Cidade:");
        labelCidade.setBounds(30, 170, 100, 25);
        janelaCartao.add(labelCidade);
        JTextField campoCidade = new JTextField();
        campoCidade.setBounds(140, 170, 240, 25);
        campoCidade.setEnabled(false);
        janelaCartao.add(campoCidade);
        JLabel labelNumero = new JLabel("Número:");
        labelNumero.setBounds(30, 210, 100, 25);
        janelaCartao.add(labelNumero);
        JTextField campoNumero = new JTextField();
        campoNumero.setBounds(140, 210, 100, 25);
        janelaCartao.add(campoNumero);
        JButton botaoConfirmar = new JButton("Confirmar Emissão");
        botaoConfirmar.setBounds(140, 270, 160, 30);
        janelaCartao.add(botaoConfirmar);
        final JFormattedTextField finalCampoCep = campoCep;
        botaoBuscarCep.addActionListener(e -> {
            String cep = finalCampoCep.getText().replaceAll("[^0-9]", "");
            if (cep.length() == 8) {
                Endereco enderecoEncontrado = contaLogada.buscarEndereco(cep);
                if (enderecoEncontrado != null && enderecoEncontrado.logradouro() != null) {
                    campoRua.setText(enderecoEncontrado.logradouro());
                    campoBairro.setText(enderecoEncontrado.bairro());
                    campoCidade.setText(enderecoEncontrado.localidade());
                    campoRua.setEnabled(true);
                    campoBairro.setEnabled(true);
                    campoCidade.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(janelaCartao, "CEP não encontrado ou inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(janelaCartao, "CEP inválido. Digite 8 números.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        botaoConfirmar.addActionListener(e -> {
            String logradouroCompleto = campoRua.getText() + ", Nº " + campoNumero.getText() + ", " + campoBairro.getText() + " - " + campoCidade.getText();
            String mensagem = contaLogada.emitirCartao(logradouroCompleto);
            JOptionPane.showMessageDialog(janelaCartao, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            janelaCartao.dispose();
        });
        janelaCartao.setVisible(true);
    }

    public static void exibirTelaDeTransferencia(ContaBancaria contaOrigem, JLabel labelSaldoParaAtualizar) {
        JDialog janelaTransferencia = new JDialog();
        janelaTransferencia.setTitle("Transferência Bancária");
        janelaTransferencia.setSize(400, 280);
        janelaTransferencia.setLayout(null);
        janelaTransferencia.setLocationRelativeTo(null);
        janelaTransferencia.setModal(true);

        JLabel titulo = new JLabel("Realizar Transferência");
        titulo.setBounds(130, 10, 200, 25);
        janelaTransferencia.add(titulo);

        JLabel labelCpfDestino = new JLabel("CPF do Destinatário:");
        labelCpfDestino.setBounds(30, 50, 120, 25);
        janelaTransferencia.add(labelCpfDestino);
        JFormattedTextField campoCpfDestino = null;
        try {
            MaskFormatter mascaraCpf = new MaskFormatter("###.###.###-##");
            mascaraCpf.setPlaceholderCharacter('_');
            campoCpfDestino = new JFormattedTextField(mascaraCpf);
        } catch (java.text.ParseException e) { e.printStackTrace(); }
        campoCpfDestino.setBounds(160, 50, 200, 25);
        janelaTransferencia.add(campoCpfDestino);

        JLabel labelValor = new JLabel("Valor da Transferência:");
        labelValor.setBounds(30, 90, 130, 25);
        janelaTransferencia.add(labelValor);
        JTextField campoValor = new JTextField();
        campoValor.setBounds(160, 90, 200, 25);
        janelaTransferencia.add(campoValor);

        JButton botaoConfirmar = new JButton("Confirmar");
        botaoConfirmar.setBounds(150, 150, 100, 30);
        janelaTransferencia.add(botaoConfirmar);

        final JFormattedTextField finalCampoCpf = campoCpfDestino;
        botaoConfirmar.addActionListener(e -> {
            String cpfDestino = finalCampoCpf.getText();
            String valorStr = campoValor.getText();

            try {
                double valor = Double.parseDouble(valorStr);
                String resultado = contaOrigem.transferir(bancoDeContas, cpfDestino, valor);

                JOptionPane.showMessageDialog(janelaTransferencia, resultado);

                if (resultado.contains("sucesso")) {
                    atualizarSaldo(labelSaldoParaAtualizar, contaOrigem);
                    janelaTransferencia.dispose();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janelaTransferencia, "Por favor, digite um valor numérico válido.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
            }
        });

        janelaTransferencia.setVisible(true);
    }

    private static void atualizarSaldo(JLabel labelSaldo, ContaBancaria conta) {
        labelSaldo.setText(String.format("Saldo disponível: R$ %.2f", conta.getSaldo()));
    }

}

