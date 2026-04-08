import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class main2 {
    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JLabel counterLabel;
    private JTextField inputField;

    public main2() {
        JFrame frame = new JFrame("Menedżer Zadań");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());


        JPanel topPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        JButton addButton = new JButton("Dodaj");

        topPanel.add(inputField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        frame.add(topPanel, BorderLayout.NORTH);


        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        frame.add(new JScrollPane(taskList), BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(new BorderLayout());
        counterLabel = new JLabel("Liczba zadań: 0");
        JButton removeButton = new JButton("Usuń zaznaczone");

        bottomPanel.add(counterLabel, BorderLayout.WEST);
        bottomPanel.add(removeButton, BorderLayout.EAST);

        frame.add(bottomPanel, BorderLayout.SOUTH);




        addButton.addActionListener(e -> addTask());


        inputField.addActionListener(e -> addTask());


        removeButton.addActionListener(e -> removeSelectedTask());


        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());
                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });

        frame.setVisible(true);
    }

    private void addTask() {
        String task = inputField.getText().trim();

        if (task.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Zadanie nie może być puste!");
            return;
        }

        listModel.addElement(task);
        inputField.setText("");
        updateCounter();
    }

    private void removeSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();

        if (selectedIndex != -1) {
            listModel.remove(selectedIndex);
            updateCounter();
        } else {
            JOptionPane.showMessageDialog(null, "Wybierz zadanie do usunięcia!");
        }
    }

    private void updateCounter() {
        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(main2::new);
    }
}