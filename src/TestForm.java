import javax.swing.*;

public class TestForm {
    private JPanel mainPanel;
    private JTextField celsiusTextField;
    private JButton enterButton;
    private JLabel fahrenheitLabel;

    //Constructor
    public TestForm() {
        enterButton.addActionListener(e -> {
            doConversion();
        });
    }

    //Method triggered by action listener
    private void doConversion() {
        try {
            double centigrade = Double.parseDouble(celsiusTextField.getText());
            double fahrenheit = (centigrade * 9 / 5) + 32;
            fahrenheitLabel.setText(String.format("Fahrenheit: %.2f °F", fahrenheit));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainPanel, "Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        //Make a new frame object
        JFrame frame = new JFrame("Temperature Converter");
        frame.setContentPane(new TestForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        //Make sure the form is in the centre of the screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

}
