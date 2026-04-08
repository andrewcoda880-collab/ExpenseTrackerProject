import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;


public class App {


    
    public static final int APP_WIDTH = 550;
    public static final int APP_HEIGHT = 700;
    public static final String USERNAME = "User";

    public static void main(String[] args) throws Exception {

        // Array to hold our expenses
        ArrayList<Expense> userExpenses = new ArrayList<>();
        // Array to hold sorted expenses
        ArrayList<Expense> sortedExpenses = new ArrayList<>();

        // App Frame - contains all the panels
        JFrame appFrame = new JFrame("Expense Tracker");
        appFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        appFrame.setSize(APP_WIDTH, APP_HEIGHT);
        appFrame.setResizable(false);

        // Button panel at bottom - tab switcher
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));


        JButton homePageButton = new JButton("Home");
        JButton expensePageButton = new JButton("Expenses");
        JButton graphPageButton = new JButton("Graphs");
        JButton investmentPageButton = new JButton("Investments");
        JButton subscriptionsPageButton = new JButton("Subscriptions");

        buttonPanel.add(homePageButton);
        buttonPanel.add(expensePageButton);
        buttonPanel.add(graphPageButton);
        buttonPanel.add(investmentPageButton);
        buttonPanel.add(subscriptionsPageButton);
        buttonPanel.add(subscriptionsPageButton);
        
        // Card Layout - allows us to switch tabs (panels) easily with JSwing

        CardLayout cardLayout = new CardLayout();
        JPanel cardLayoutPanel = new JPanel(cardLayout);

        // ------------- //
        // Homepage Tab
        // ------------- //


        JPanel homepagePanel = new JPanel();
        JLabel homepageLabel = new JLabel();

        homepagePanel.add(homepageLabel);

        homepagePanel.setLayout(new GridBagLayout());
        GridBagConstraints homepagePanelLayout = new GridBagConstraints();
        JButton settingsButton = new JButton("Settings");

        homepagePanelLayout.gridx = 1;
        homepagePanelLayout.gridy = 6;

        settingsButton.setBounds(200,500,100,50);
        homepagePanel.add(settingsButton);
        



        // -------------- //
        // Expenses Tab
        // -------------- //


        JPanel expensesPanel = new JPanel();
        expensesPanel.setBackground(Color.pink);



        // Layout Setup
        expensesPanel.setLayout(new GridBagLayout());
        GridBagConstraints expensePanelLayout = new GridBagConstraints();
        expensePanelLayout.insets = new Insets(10, 10, 10, 10);
        expensePanelLayout.fill = GridBagConstraints.HORIZONTAL;

        // Row 0 - Tab Title

        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 0;
        expensePanelLayout.gridwidth = 2;

        JLabel expensePageTitle = new JLabel(USERNAME + "'s Expenses:");
        expensePageTitle.setFont(new Font("Arial", Font.BOLD, 30));
        expensesPanel.add(expensePageTitle, expensePanelLayout);

        // Row 1 - Add Expense Title

        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 1;
        expensePanelLayout.gridwidth = 2;

        JLabel addExpenseLabel = new JLabel("ADD EXPENSE: ");
        addExpenseLabel.setFont(new Font("Arial", Font.ITALIC, 20));
        expensesPanel.add(addExpenseLabel, expensePanelLayout);

        // Row 2 - Expense Name

        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 2;
        expensePanelLayout.gridwidth = 1;

        expensesPanel.add(new JLabel("Name:"), expensePanelLayout);

        expensePanelLayout.gridx = 1;
        expensePanelLayout.gridy = 2;

        JTextField expenseNameInput = new JTextField(15);
        expensesPanel.add(expenseNameInput, expensePanelLayout);

        // Row 3 - Expense Amount

        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 3;

        expensesPanel.add(new JLabel("Amount:"), expensePanelLayout);

        expensePanelLayout.gridx = 1;
        expensePanelLayout.gridy = 3;

        JTextField expenseAmountInput = new JTextField(15);
        expensesPanel.add(expenseAmountInput, expensePanelLayout);

        // Row 4 - Expense Category

        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 4;

        expensesPanel.add(new JLabel("Category:"), expensePanelLayout);

        expensePanelLayout.gridx = 1;
        expensePanelLayout.gridy = 4;

        String[] expenseCategoryOptions = { "", "Home", "Auto", "Food", "Entertainment", "Transportation", "Education",
                "Other" };

        JComboBox<String> expenseCategories = new JComboBox<>(expenseCategoryOptions);
        expensesPanel.add(expenseCategories, expensePanelLayout);

        // Row 5 - Submit Button

        expensePanelLayout.gridx = 1;
        expensePanelLayout.gridy = 5;

        JButton submitExpenseButton = new JButton("Submit");
        expensesPanel.add(submitExpenseButton, expensePanelLayout);

        // Row 6 - Most Recent Expense Title + Top Expense Title
        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 6;

        JLabel recentExpensesLabel = new JLabel("Recent Expenses:");
        recentExpensesLabel.setFont(new Font("Arial", Font.ITALIC, 20));
        expensesPanel.add(recentExpensesLabel, expensePanelLayout);

        expensePanelLayout.gridx = 1;

        JLabel topExpensesLabel = new JLabel("Top Expenses:");
        topExpensesLabel.setFont(new Font("Arial", Font.ITALIC, 20));
        expensesPanel.add(topExpensesLabel, expensePanelLayout);


        // Row 7 - Recent Expense + Top Expense
        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 7;


        DefaultListModel<String> recentExpenseListModel = new DefaultListModel<>(); //list of strings for our JList
        JList<String> recentExpenseJList = new JList<>(recentExpenseListModel); //JList which will display data
        recentExpenseJList.setPreferredSize(new Dimension(100,50));
        expensesPanel.add(recentExpenseJList, expensePanelLayout);

        expensePanelLayout.gridx = 1;
        
        DefaultListModel<String> topExpenseListModel = new DefaultListModel<>();
        JList<String> topExpenseJList = new JList<>(topExpenseListModel);
        topExpenseJList.setPreferredSize(new Dimension(100,50));
        expensesPanel.add(topExpenseJList, expensePanelLayout);

        // Row 8 - View all expenses button

        expensePanelLayout.gridx = 0;
        expensePanelLayout.gridy = 8;

        JButton viewAllExpensesButton = new JButton("View All Expenses");
        expensesPanel.add(viewAllExpensesButton, expensePanelLayout);



    

        // ----------------------------------------------------------------------------------------------
        // Submit button logic - checks our fields and converts them to an instance of
        // the expense Class. Also updates our recent expenses field and the top expenses field
        // ----------------------------------------------------------------------------------------------

        submitExpenseButton.addActionListener(e -> {
            String name = expenseNameInput.getText();
            String amountAsString = expenseAmountInput.getText();
            String category = (String) expenseCategories.getSelectedItem();

            if (name.isEmpty()) {
                return;
            }
            if (amountAsString.isEmpty()) { // need to also verify that this is a number
                return;
            }
            if (category == "") {
                return;
            }

            double amount = Double.parseDouble(amountAsString); // converts amount string to double
            double roundedAmount = Math.round(amount * 100.0) / 100.0; // rounds to 2 decimal places

            Expense expense = new Expense(name, roundedAmount, category);

            userExpenses.add(expense); // add our new expense to our userExpense array. nice!
            sortedExpenses.add(expense); // add to our array that will be used for sorting

            // return our fields back to their defaults
            expenseNameInput.setText("");
            expenseAmountInput.setText("");
            expenseCategories.setSelectedIndex(0);

            // update recent expenses field
            recentExpenseListModel.clear();

            int count = 0;
            int desiredListSize = 3; // # of elements in recent expenses field

            for (int index = userExpenses.size() - 1; index >= 0 && count < desiredListSize; index--){
                recentExpenseListModel.addElement(userExpenses.get(index).toString());
                count++;
            }

            // update top expenses
            topExpenseListModel.clear();

            sortedExpenses.sort((e1, e2) -> Double.compare(e2.getExpenseAmount(), e1.getExpenseAmount())); // sorts our array

            count = 0;

            for (int index = 0; index <= sortedExpenses.size() - 1 && count < desiredListSize; index++){
                topExpenseListModel.addElement(sortedExpenses.get(index).toString());
                count++;
            }


        });


        // ---------------------- //
        // View All Expenses Tab
        // ---------------------- //
        
        JPanel allExpensesPanel = new JPanel();
        JLabel allExpensesLabel = new JLabel("All Expenses:");

        allExpensesPanel.add(allExpensesLabel);
        
        // ------------- //
        // Graphs Tab
        // ------------- //
        JPanel graphsPanel = new JPanel();
        JLabel graphsLabel = new JLabel("Graphs Tab");

        graphsPanel.add(graphsLabel);

        // ------------- //
        // Investments Tab
        // ------------- //
        JPanel investmentsPanel = new JPanel();
        JLabel investmentsLabel = new JLabel("Investments Tab");

        investmentsPanel.add(investmentsLabel);

        // ------------- //
        // Settings Tab
        // ------------- //
        JPanel settingsPanel = new JPanel();
        JLabel settingsLabel = new JLabel("Settings Tab");

        settingsPanel.add(settingsLabel);




        // Add Components to Card Layout
        cardLayoutPanel.add(expensesPanel, "EXPENSES PANEL");
        cardLayoutPanel.add(allExpensesPanel, "ALL EXPENSES PANEL");
        cardLayoutPanel.add(graphsPanel, "GRAPHS PANEL");
        cardLayoutPanel.add(investmentsPanel, "INVESTMENTS PANEL");
        cardLayoutPanel.add(settingsPanel, "SETTINGS PANEL");
        cardLayoutPanel.add(homepagePanel, "HOMEPAGE PANEL");
        

        // ---------------------
        // button panel actions
        // (switches tabs)
        // --------------------

        expensePageButton.addActionListener(e -> cardLayout.show(cardLayoutPanel, "EXPENSES PANEL"));
        viewAllExpensesButton.addActionListener(e -> cardLayout.show(cardLayoutPanel, "ALL EXPENSES PANEL"));
        graphPageButton.addActionListener(e -> cardLayout.show(cardLayoutPanel, "GRAPHS PANEL"));
        investmentPageButton.addActionListener(e -> cardLayout.show(cardLayoutPanel, "INVESTMENTS PANEL"));
        subscriptionsPageButton.addActionListener(e -> cardLayout.show(cardLayoutPanel, "SUBSCRIPTIONS PANEL"));
        homePageButton.addActionListener(e -> cardLayout.show(cardLayoutPanel, "HOMEPAGE PANEL"));

        // Adds components to our Frame

        appFrame.setLayout(new BorderLayout());
        appFrame.add(buttonPanel, BorderLayout.SOUTH);
        appFrame.add(cardLayoutPanel, BorderLayout.CENTER);
        appFrame.setVisible(true);

    }

}
