package cl.duoc.umitashouse;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("umashouse.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1120, 720);
        stage.setTitle("Umitas House · Hogar de caballos retirados");
        stage.setScene(scene);
        stage.show();
    }
}
