import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class ToDoApp extends JFrame implements ActionListener {
    private DefaultListModel<String> taskList;
    private JList<String> list;
    private JTextField inputField;
    private JButton addButton, deleteButton;

    public ToDoApp() {
      
        setTitle("To-Do App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        taskList = new DefaultListModel<>();
        list = new JList<>(taskList);
        inputField = new JTextField();
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

       
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

       
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(list), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String task = inputField.getText().trim();
            if (!task.isEmpty()) {
                taskList.addElement(task);
                inputField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a task!");
            }
        } else if (e.getSource() == deleteButton) {
            int selectedIndex = list.getSelectedIndex();
            if (selectedIndex != -1) {
                taskList.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task to delete!");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoApp::new);
    }
}
