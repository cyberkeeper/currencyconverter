package uk.ac.nclan.myapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

public class CurrencyConverter extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Locale locale = Locale.of("it"); //es, en or it supported
        ResourceBundle msgs = ResourceBundle.getBundle("uk.ac.nclan.myapp.bundles.messages", locale);

        // added resource bundle as a parameter
        FXMLLoader fxmlLoader = new FXMLLoader(CurrencyConverter.class.getResource("currencyconverter-view.fxml"), msgs);
        Scene scene = new Scene(fxmlLoader.load(), 640, 180);

        // Load and set the window title bar & taskbar icon
        Image appIcon = new Image(Objects.requireNonNull(
                getClass().getResourceAsStream("images/Icon-Money.png")
        ));
        stage.getIcons().add(appIcon);

        stage.setTitle(msgs.getString("title") + " v1.0");
        stage.setScene(scene);
        stage.show();
    }
}
