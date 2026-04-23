package br.dev.celso.gamesdesktop.ui;

import br.dev.celso.gamesdesktop.data.dao.GameDao;
import br.dev.celso.gamesdesktop.model.Estudio;
import br.dev.celso.gamesdesktop.model.Game;
import br.dev.celso.gamesdesktop.model.Plataforma;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.Objects;

public class GamesForm {

    private Stage stage;
    private TextField txtTitulo;
    private TextField txtValor;
    private ComboBox<Plataforma> comboPlataforma;
    private ComboBox<Estudio> comboEstudio;
    private DatePicker dpDataLancamento;
    private CheckBox cbFinalizado;

    public void exibir(Stage pai){

        stage = new Stage();
        stage.setTitle("Cadastro de novo jogo");

        // Configuração do Modal
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(pai);

        // Criação do painel principal
        BorderPane raiz = new BorderPane();

        // Criação do título da tela
        HBox painelTitulo = new HBox(10);
        painelTitulo.setPadding(new Insets(10));
        painelTitulo.setAlignment(Pos.CENTER);
        painelTitulo.setStyle("-fx-background-color: #2c3e50");

        Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/add64.png")));
        ImageView iv = new ImageView(image);
        iv.setFitHeight(16);
        iv.setFitWidth(16);

        Label lblTituloFormulario = new Label("Novo Jogo");
        lblTituloFormulario.setStyle("-fx-font-size: 20;-fx-text-fill: white;-fx-font-weight: bold");
        painelTitulo.getChildren().addAll(iv, lblTituloFormulario);

        raiz.setTop(painelTitulo);

        // Criação do formulário
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setPrefSize(200, 200);
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-background-color: #cdcbcb");

        txtTitulo = new TextField();
        txtTitulo.setPromptText("Ex. Super Mario");

        txtValor = new TextField();
        txtValor.setPromptText("Ex. 99.99");
        txtValor.setAlignment(Pos.CENTER_RIGHT);

        comboPlataforma = new ComboBox<>(getPlataformas());
        comboPlataforma.setMaxWidth(Double.MAX_VALUE);
        comboEstudio = new ComboBox<>(getEstudios());
        comboEstudio.setMaxWidth(Double.MAX_VALUE);

        dpDataLancamento = new DatePicker();
        dpDataLancamento.setValue(LocalDate.now());

        cbFinalizado = new CheckBox();
        cbFinalizado.setSelected(true);

        Label lblTitulo = new Label("Título do jogo:");
        Label lblValor = new Label("Valor do jogo:");
        Label lblPlataforma = new Label("Plataforma");
        Label lblEstudio = new Label("Estúdio");
        Label lblDataLancamento = new Label("Dada de lançamento:");
        Label lblFinalizado = new Label("Jogo finalizado:");

        ColumnConstraints col0 = new ColumnConstraints();
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(col0, col1);

        grid.add(lblTitulo, 0, 0);
        grid.add(txtTitulo, 1, 0);
        grid.add(lblValor, 0, 1);
        grid.add(txtValor, 1, 1);
        grid.add(lblPlataforma, 0, 2);
        grid.add(comboPlataforma, 1, 2);
        grid.add(lblEstudio, 0, 3);
        grid.add(comboEstudio, 1, 3);
        grid.add(lblDataLancamento, 0, 4);
        grid.add(dpDataLancamento, 1, 4);
        grid.add(lblFinalizado, 0, 5);
        grid.add(cbFinalizado, 1, 5);

        raiz.setCenter(grid);

        // Painel de Botões
        HBox painelBotoes = new HBox(15);
        painelBotoes.setPadding(new Insets(10));
        painelBotoes.setAlignment(Pos.CENTER_RIGHT);

        Image imgSalvar = new Image(getClass().getResourceAsStream("/images/save64.png"));
        ImageView ivSalvar = new ImageView(imgSalvar);
        ivSalvar.setFitWidth(24);
        ivSalvar.setFitHeight(24);
        Button btnSalvar = new Button("Gravar");
        btnSalvar.setPadding(new Insets(10));
        btnSalvar.setGraphic(ivSalvar);
        btnSalvar.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        btnSalvar.setTooltip(new Tooltip("Gravar dados do jogo"));

        btnSalvar.setOnAction(e ->
        {
            Game game = new Game();
            game.setTitulo(txtTitulo.getText());
            game.setEstudio(comboEstudio.getValue().getNome());
            game.setPlataforma(comboPlataforma.getValue().getNome());
            game.setValor(Double.parseDouble(txtValor.getText().replace(",", ".")));
            game.setFinalizado(cbFinalizado.isSelected());
            game.setDataLancamento(dpDataLancamento.getValue());

            GameDao gameDao = new GameDao(game);
            int resultado = gameDao.salvar();

            if (resultado == 1){
                exibirMensagem("Cadastro de Jogos",
                        "Sucesso!",
                        "O jogo " + game.getTitulo() + " foi cadastrado com sucesso!",
                        Alert.AlertType.INFORMATION);
                stage.close();
            } else {
                exibirMensagem("Cadastro de Jogos",
                        "Erro!",
                        "Infelizmente ocorreu um erro na tentativa de gravar o jogo.\n" +
                                "Tente novamente e se o problema persistir \n" +
                                "entre em contato com o suporte.",
                        Alert.AlertType.ERROR);
            }
        }
        );

        Image imgCancelar = new Image(getClass().getResourceAsStream("/images/close64.png"));
        ImageView ivCancelar = new ImageView(imgCancelar);
        ivCancelar.setFitWidth(24);
        ivCancelar.setFitHeight(24);
        Button btnCancelar = new Button("Cancelar");
        btnCancelar.setPadding(new Insets(10));
        btnCancelar.setGraphic(ivCancelar);
        btnCancelar.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        btnCancelar.setTooltip(new Tooltip("Cancelar e sair"));

        btnCancelar.setOnAction(e -> stage.close());

        painelBotoes.getChildren().addAll(btnSalvar, btnCancelar);

        raiz.setBottom(painelBotoes);

        Scene cena = new Scene(raiz, 400, 400);
        stage.setScene(cena);
        stage.setResizable(false);
        stage.showAndWait();

    }

    private ObservableList<Plataforma> getPlataformas() {
        ObservableList<Plataforma> plataformas = FXCollections.observableArrayList(
            new Plataforma(1, "PC"),
            new Plataforma(2, "PSP 1"),
            new Plataforma(3, "PSP 2"),
            new Plataforma(4, "PSP 3"),
            new Plataforma(5, "XBox 360"),
            new Plataforma(6, "Nintendo Switch")
        );

        return plataformas;
    }

    private ObservableList<Estudio> getEstudios(){
        ObservableList<Estudio> estudios = FXCollections.observableArrayList(
                new Estudio(1, "Nintendo"),
                new Estudio(2, "Capcom"),
                new Estudio(3, "Konami"),
                new Estudio(4, "Ubisoft"),
                new Estudio(5, "Bandai Namco")
        );

        return estudios;
    }

    private void exibirMensagem(
            String titulo,
            String cabecalho,
            String mensagem,
            Alert.AlertType tipoAlerta){

        Alert alerta = new Alert(tipoAlerta);
        alerta.setTitle(titulo);
        alerta.setHeaderText(cabecalho);
        alerta.setContentText(mensagem);
        alerta.showAndWait();

    }

}
