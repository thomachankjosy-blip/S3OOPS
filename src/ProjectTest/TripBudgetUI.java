package ProjectTest;
import javax.swing.*;
import java.awt.*;
import java.awt.GridLayout;

public class TripBudgetUI extends JFrame {
    private final String[] categories = {
        "Accommodation", "Transport", "Food", "Activities"
    };

    private final JTextField[] estimatedFields = new JTextField[4];
    private final JTextField[] actualFields = new JTextField[4];

    private final String[] travellers = {"John", "Vasu", "Vishakh"};
    private final JTextField[] weightFields = new JTextField[3];
    private final JLabel[] shareLabels = new JLabel[3];

    private final JLabel totalLabel = new JLabel("Actual trip total: ₹0.00");
    private final JLabel budgetLabel = new JLabel("Budget difference: ₹0.00");

    public TripBudgetUI() {
        setTitle("Trip Budget & Expense Split");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 620);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel heading = new JLabel("Trip Budget & Summary");
        heading.setFont(new Font("SansSerif", Font.BOLD, 24));
        main.add(heading, BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        content.add(createCostsPanel());
        content.add(Box.createVerticalStrut(14));
        content.add(createSplitPanel());

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        main.add(scrollPane, BorderLayout.CENTER);

        add(main);
    }

    private JPanel createCostsPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 4, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Estimated vs Actual Costs"));

        panel.add(new JLabel("Category"));
        panel.add(new JLabel("Estimated (₹)"));
        panel.add(new JLabel("Actual (₹)"));
        panel.add(new JLabel(""));

        for (int i = 0; i < categories.length; i++) {
            panel.add(new JLabel(categories[i]));

            estimatedFields[i] = new JTextField("0");
            actualFields[i] = new JTextField("0");

            panel.add(estimatedFields[i]);
            panel.add(actualFields[i]);
            panel.add(new JLabel(""));
        }

        JButton compareButton = new JButton("Compare Costs");
        compareButton.addActionListener(e -> compareCosts());

        panel.add(new JLabel(""));
        panel.add(new JLabel(""));
        panel.add(compareButton);
        panel.add(new JLabel(""));

        panel.add(totalLabel);
        panel.add(budgetLabel);
        panel.add(new JLabel(""));
        panel.add(new JLabel(""));

        return panel;
    }

    private JPanel createSplitPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 4, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Split Expenses"));

        panel.add(new JLabel("Traveller"));
        panel.add(new JLabel("Proportional weight"));
        panel.add(new JLabel("Share"));
        panel.add(new JLabel(""));

        for (int i = 0; i < travellers.length; i++) {
            panel.add(new JLabel(travellers[i]));

            weightFields[i] = new JTextField("1");
            panel.add(weightFields[i]);

            shareLabels[i] = new JLabel("₹0.00");
            panel.add(shareLabels[i]);
            panel.add(new JLabel(""));
        }

        JButton equalButton = new JButton("Split Equally");
        equalButton.addActionListener(e -> splitEqually());

        JButton proportionalButton = new JButton("Split Proportionally");
        proportionalButton.addActionListener(e -> splitProportionally());

        panel.add(equalButton);
        panel.add(proportionalButton);
        panel.add(new JLabel(""));
        panel.add(new JLabel(""));

        return panel;
    }

    private void compareCosts() {
        try {
            double estimatedTotal = sumFields(estimatedFields);
            double actualTotal = sumFields(actualFields);
            double difference = actualTotal - estimatedTotal;

            totalLabel.setText(String.format("Actual trip total: ₹%.2f", actualTotal));

            String status = difference > 0 ? "Over budget"
                    : difference < 0 ? "Under budget" : "On budget";

            budgetLabel.setText(
                String.format("%s: ₹%.2f", status, Math.abs(difference))
            );
        } catch (NumberFormatException ex) {
            showInputError();
        }
    }

    private void splitEqually() {
        try {
            double total = sumFields(actualFields);
            double share = total / travellers.length;

            for (JLabel label : shareLabels) {
                label.setText(String.format("₹%.2f", share));
            }
        } catch (NumberFormatException ex) {
            showInputError();
        }
    }

    private void splitProportionally() {
        try {
            double total = sumFields(actualFields);
            double totalWeight = 0;

            for (JTextField field : weightFields) {
                double weight = Double.parseDouble(field.getText().trim());

                if (weight < 0) {
                    throw new NumberFormatException();
                }
                totalWeight += weight;
            }

            if (totalWeight == 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Enter a weight greater than zero for at least one traveller.",
                    "Invalid weights",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            for (int i = 0; i < travellers.length; i++) {
                double weight = Double.parseDouble(weightFields[i].getText().trim());
                double share = total * weight / totalWeight;
                shareLabels[i].setText(String.format("₹%.2f", share));
            }
        } catch (NumberFormatException ex) {
            showInputError();
        }
    }

    private double sumFields(JTextField[] fields) {
        double total = 0;

        for (JTextField field : fields) {
            double amount = Double.parseDouble(field.getText().trim());

            if (amount < 0) {
                throw new NumberFormatException();
            }
            total += amount;
        }

        return total;
    }

    private void showInputError() {
        JOptionPane.showMessageDialog(
            this,
            "Enter valid, non-negative numbers in all cost and weight fields.",
            "Invalid input",
            JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TripBudgetUI window = new TripBudgetUI();
            window.setVisible(true);
        });
    }
}