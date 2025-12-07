package client.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        WebView webView = new WebView();
        webView.getEngine().load(
                getClass().getResource("/web/index.html").toExternalForm()
        );

        Scene scene = new Scene(webView, 1000, 700);
        stage.setTitle("Car Rental - Client UI");
        stage.setScene(scene);
        stage.show();
    }
}
