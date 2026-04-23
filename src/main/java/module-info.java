module br.dev.celso.gamesdesktop {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens br.dev.celso.gamesdesktop to javafx.fxml;
    exports br.dev.celso.gamesdesktop;

    exports br.dev.celso.gamesdesktop.ui;
    opens br.dev.celso.gamesdesktop.ui to javafx.fxml;
}