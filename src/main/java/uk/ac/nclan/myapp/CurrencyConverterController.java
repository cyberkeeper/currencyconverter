package uk.ac.nclan.myapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Window;

import javax.swing.*;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.ResourceBundle;

public class CurrencyConverterController {
    public Button btnConvert;
    public TextField txtFrom;
    public ChoiceBox<String> cbFrom;
    public ChoiceBox<String> cbDestination;

    //an array containing 3 currencies for conversion. Make it final as it won't be changed after being initialised.
    private final String[] currency = {"GBP", "EUR", "USD"};

    // A 2D array for converting from one currency to any other currency.
    private final double[][] convert = {
            {1.00, 1.20, 1.31}, // GBP -> GBP, EUR, USD
            {0.84, 1.00, 1.09}, // EUR -> GBP, EUR, USD
            {0.77, 0.92, 1.00}  // USD -> GBP, EUR, USD
    };
    public Label lblOutput;

    @FXML
    private ResourceBundle resources;

    /**
     * This will run once when the application starts.
     */
    @FXML
    public void initialize() {
        cbFrom.getItems().addAll(currency);
        cbDestination.getItems().addAll(currency);

        cbFrom.getSelectionModel().selectFirst();
        cbDestination.getSelectionModel().selectFirst();
    }

    /**
     * A reusable method that shows an error on the screen.
     *
     * @param message The message to be shown.
     */
    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING, message);
        alert.setTitle(resources.getString("convErr"));
        alert.setHeaderText(null);
        Window ownerWindow = txtFrom.getScene().getWindow();
        alert.initOwner(ownerWindow);
        alert.showAndWait();
    }

    public void convertCurrency(ActionEvent actionEvent) {
        //the try statement is required because the user might be an idiot and enter a non-number in the input field!
        try {
            //get the selected items from the combo boxes. The indexes are zero based like arrays.
            int from = cbFrom.getSelectionModel().getSelectedIndex();
            int dest = cbDestination.getSelectionModel().getSelectedIndex();

            //get the amount to be converted
            double amount = Double.parseDouble(txtFrom.getText());

            //check if the user entered a number less than 0. If it was throw an exception
            if (amount < 0)
                throw new Exception(resources.getString("underZero"));

            //get the conversion rate
            double convRate = convert[from][dest];

            //do the conversion
            double result = convRate * amount;

            //create a currency number formatter
            NumberFormat currencyFormatter;
            //set the details of the currency number formatter with details of the appropriate currency
            if (cbDestination.getValue().equals("EUR")) {
                //create a Locale with Spanish language and country Spain
                Locale aLocale = new Locale.Builder().setLanguage("es").setRegion("ES").build();
                currencyFormatter = NumberFormat.getCurrencyInstance(aLocale);
            } else if (cbDestination.getValue().equals("USD")) {
                currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);
            } else {
                currencyFormatter = NumberFormat.getCurrencyInstance(Locale.UK);
            }

            //format the converted amount to the correct format
            String strResult = currencyFormatter.format(result);

            //update the screen with the result
            String output = String.format(resources.getString("output"), strResult);
            lblOutput.setText(output);
        } catch (NumberFormatException nfe) {
            //the Double.parseDouble throws this type of exception so deal with it.
            showWarning(resources.getString("notNum"));
        } catch (Exception e) {
            //in the code above an exception is thrown if the initial amount entered is < 0, deal with it.
            showWarning(resources.getString("convErr"));
        }
    }
}
