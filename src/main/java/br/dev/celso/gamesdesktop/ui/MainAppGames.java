package br.dev.celso.gamesdesktop.ui;

import br.dev.celso.gamesdesktop.model.ContextoAtual;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MainAppGames extends Application {

    private ContextoAtual contextoAtivo = ContextoAtual.JOGOS;
    private BorderPane raiz;
    private TableView tabela = new TableView<>();;
    private Label lblTitulo = new Label();

    // Cores constantes para facilitar a manutenção
    private static final String COR_PADRAO = "#2c4e50";
    private static final String COR_SELECIONADO = "#2E65CCFF";
    private static final String COR_HOVER = "#2E65CCFF";
    private static final String TEXTO_BRANCO = "-fx-text-fill: white;";

    @Override
    public void start(Stage stage) throws Exception {

        raiz = new BorderPane();

        // PASSO 01 - CRIAR O MENU LATERAL
        VBox menuLateral = criarMenuLateral(stage);
        raiz.setLeft(menuLateral);

        // PASSO 02 - CRIAR O PAINEL BOAS VINDAS
        VBox painelBoasVindas = criarPainelBoasVindas();
        raiz.setCenter(painelBoasVindas);

        // PASSO FINAL - INICIALIZA A TELA COM BOAS VINDAS
        Scene cena = new Scene(raiz, 900, 600);
        stage.setTitle("Sistema de Gestão de Games");
        stage.setScene(cena);
        stage.setMaximized(true);
        stage.show();
    }

    private VBox criarMenuLateral(Stage stage) {
        // PASSO 01 - CRIAR MENU LATERAL ESQUERDO
        VBox menuLateral = new VBox(5);
        menuLateral.setPadding(new Insets(10));
        menuLateral.setStyle("-fx-background-color: #2c3e50");
        menuLateral.setPrefWidth(150);

        Button btnBoasVindas = criarBotaoMenu("Página inicial");
        Button btnJogos = criarBotaoMenu("Jogos");
        Button btnEstudios = criarBotaoMenu("Estúdios");
        Button btnPlataformas = criarBotaoMenu("Plataformas");

        btnBoasVindas.setOnAction(e -> {
                    trocarContexto(ContextoAtual.BOAS_VINDAS, stage);
                }
        );

        btnJogos.setOnAction(e -> trocarContexto(ContextoAtual.JOGOS, stage));
        btnEstudios.setOnAction(e -> trocarContexto(ContextoAtual.ESTUDIO, stage));
        btnPlataformas.setOnAction(e -> trocarContexto(ContextoAtual.PLATAFORMA, stage));

        // Aplicar efeitos nos botões laterais
        aplicarEfeitoHover(btnBoasVindas, btnJogos, btnEstudios, btnPlataformas);

        // Adicionar os botões no menu lateral
        menuLateral.getChildren().addAll(btnBoasVindas, btnJogos, btnEstudios, btnPlataformas);
        return menuLateral;
    }

    private void trocarContexto(ContextoAtual novoContexto, Stage stage){
        this.contextoAtivo = novoContexto;

        if (tabela != null){
            tabela.getColumns().clear();
        }

        switch (novoContexto){
            case BOAS_VINDAS:
                raiz.setCenter(criarPainelBoasVindas());
                break;
            case JOGOS:
                raiz.setCenter(criarPainelCentral(stage));
                lblTitulo.setText("Listagem de Jogos");
                tabela.getColumns().addAll(
                        new TableColumn<>("ID"),
                        new TableColumn<>("TÍTULO"),
                        new TableColumn<>("VALOR")
                );
                break;
            case ESTUDIO:
                raiz.setCenter(criarPainelCentral(stage));
                lblTitulo.setText("Listagem de Estúdios");
                tabela.getColumns().addAll(
                        new TableColumn<>("ID"),
                        new TableColumn<>("NOME")
                );
                break;
            case PLATAFORMA:
                raiz.setCenter(criarPainelCentral(stage));
                lblTitulo.setText("Listagem de Plataformas");
                tabela.getColumns().addAll(
                        new TableColumn<>("ID"),
                        new TableColumn<>("NOME")
                );
                break;
        }

    }

    private Button criarBotaoComIcone(String texto, String caminhoIcone) {
        Image img = new Image(getClass().getResourceAsStream(caminhoIcone));
        ImageView iv = new ImageView(img);
        iv.setFitHeight(16);
        iv.setFitWidth(16);
        Button btn = new Button(texto, iv);
        btn.setPrefWidth(100);
        btn.setPrefHeight(50);
        btn.setContentDisplay(ContentDisplay.TOP);
        btn.setTooltip(new Tooltip(texto));
        return btn;
    }

    private Button criarBotaoMenu(String texto){
        Button btn = new Button(texto);
        btn.setPadding(new Insets(10));
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle("-fx-background-color: transparent;-fx-text-fill: white; -fx-cursor: hand; -fx-alignment: center-right");
        return btn;
    }

    private void aplicarEfeitoHover(Button... botoes) {
        for (Button btn : botoes) {
            // Define o estilo inicial
            btn.setStyle("-fx-background-color: " + COR_PADRAO + "; " + TEXTO_BRANCO);

            // Evento: Mouse Entrou
            btn.setOnMouseEntered(e -> {
                btn.setStyle("-fx-background-color: " + COR_HOVER + "; " + TEXTO_BRANCO + " -fx-cursor: hand;");
            });

            // Evento: Mouse Saiu (Volta ao normal)
            btn.setOnMouseExited(e -> {
                btn.setStyle("-fx-background-color: " + COR_PADRAO + "; " + TEXTO_BRANCO);
            });
        }
    }

    private VBox criarPainelCentral(Stage stage){
        // PASSO 2 - MENU CENTRAL - TABELA
        VBox areaCentral = new VBox(10);
        areaCentral.setPadding(new Insets(15));
        lblTitulo.setText("Seja Bem-vindo!");
        lblTitulo.setStyle("-fx-font-size: 22;-fx-font-weight: bold;");

//        tabela = new TableView<>();
        VBox.setVgrow(tabela, Priority.ALWAYS);

        HBox painelAcoes = new HBox(15);
        painelAcoes.setPadding(new Insets(15));
        painelAcoes.setAlignment(Pos.CENTER_RIGHT);
        painelAcoes.setStyle("-fx-background-color: #ecf0f1;");

        // Botões de ação
        Button btnNovo = criarBotaoComIcone(
                "Novo",
                "/images/add64.png"
        );

        btnNovo.setOnAction(e -> {
            System.out.println("Abrindo cadastro...");
            GamesForm gamesForm = new GamesForm();
            gamesForm.exibir(stage);
        });

        Button btnDetalhes = criarBotaoComIcone(
                "Detalhes",
                "/images/show64.png"
        );

        Button btnEditar = criarBotaoComIcone(
                "Editar",
                "/images/edit64.png"
        );

        Button btnExcluir = criarBotaoComIcone(
                "Excluir",
                "/images/delete64.png"
        );

        painelAcoes.getChildren().addAll(btnNovo, btnDetalhes, btnEditar, btnExcluir);

        areaCentral.getChildren().addAll(lblTitulo, tabela, painelAcoes);
        return areaCentral;
    }

    private VBox criarPainelBoasVindas() {
        // 1. Container Principal Centrado
        VBox painel = new VBox(20); // Espaçamento de 20px entre elementos
        painel.setPadding(new Insets(50));
        painel.setAlignment(Pos.CENTER);
        painel.setStyle("-fx-background-color: #ecf0f1;"); // Fundo cinza claro

        // 2. O Logotipo (Simulado com Texto Grande e Ícone)
        Label lblLogoIcone = new Label("🎮"); // Ícone de Gamepad (Unicode)
        lblLogoIcone.setFont(Font.font("Segoe UI Symbol", FontWeight.BOLD, 80));
        lblLogoIcone.setTextFill(Color.web("#34495e")); // Cor escura do menu

        Label lblLogoTexto = new Label("MEUS JOGOS v1.0");
        lblLogoTexto.setStyle("-fx-font-size: 28;-fx-font-weight: bold;-fx-text-fill: #094ae8");

        VBox containerLogo = new VBox(5, lblLogoIcone, lblLogoTexto);
        containerLogo.setAlignment(Pos.CENTER);

        // 3. Separador Visual
        Separator separador = new Separator();
        separador.setMaxWidth(300);

        // 4. Informações de Suporte
        VBox containerSuporte = new VBox(8);
        containerSuporte.setAlignment(Pos.CENTER);

        Label lblTituloSuporte = new Label("Informações de Suporte");
        lblTituloSuporte.setFont(Font.font("System", FontWeight.BOLD, 16));

        Label lblTelefone = new Label("📞 Telefone: (11) 9999-9999");
        Label lblSite = new Label("🌐 Site: www.seufabricante.com.br");
        Label lblEmpresa = new Label("© 2026 Seu Fabricante LTDA");
        lblEmpresa.setFont(Font.font("System", 12));
        lblEmpresa.setTextFill(Color.GRAY);

        containerSuporte.getChildren().addAll(lblTituloSuporte, lblTelefone, lblSite, lblEmpresa);

        // 5. Mensagem de Boas-Vindas
        Label lblMensagem = new Label("Utilize o menu lateral para navegar no sistema.");
        lblMensagem.setFont(Font.font("System", FontPosture.ITALIC, 14));
        lblMensagem.setTextFill(Color.web("#7f8c8d"));
        VBox.setMargin(lblMensagem, new Insets(30, 0, 0, 0)); // Margem superior

        // Adiciona tudo ao painel principal
        painel.getChildren().addAll(containerLogo, separador, containerSuporte, lblMensagem);

        return painel;
    }
}
