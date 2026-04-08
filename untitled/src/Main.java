import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> itemsList;
    private DefaultListModel<String> listModel;

    public Main() {
        setTitle("Lista Zakupów");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        listModel = new DefaultListModel<>();


        itemInput = new JTextField(15);
        addButton = new JButton("Dodaj");
        deleteButton = new JButton("Usuń zaznaczone");
        itemsList = new JList<>(listModel);


        JScrollPane scrollPane = new JScrollPane(itemsList);


        JPanel topPanel = new JPanel();
        topPanel.add(itemInput);
        topPanel.add(addButton);


        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);


        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);


        addButton.addActionListener(e -> {
            String item = itemInput.getText().trim();
            if (!item.isEmpty()) {
                listModel.addElement(item);
                itemInput.setText("");
            }
        });


        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Wybierz element do usunięcia!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}