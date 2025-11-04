package assignment5;

public class TempController {
	private Tempmodel model;
    private TempView view;

    public TempController(Tempmodel model, TempView view) {
        this.model = model;
        this.view = view;

        // Button listeners
        view.cToFButton.addActionListener(e -> convertCtoF());
        view.fToCButton.addActionListener(e -> convertFtoC());
    }

    private void convertCtoF() {
        double input = view.getInput();
        if (Double.isNaN(input)) {
            view.setResult("Invalid input");
        } else {
            double result = model.celsiusToFahrenheit(input);
            view.setResult(result + " °F");
        }
    }

    private void convertFtoC() {
        double input = view.getInput();
        if (Double.isNaN(input)) {
            view.setResult("Invalid input");
        } else {
            double result = model.fahrenheitToCelsius(input);
            view.setResult(result + " °C");
        }
    }
}
