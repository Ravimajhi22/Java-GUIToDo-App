package com.Do.www;
import javax.swing.*;      
import java.awt.*;         
import java.awt.event.*;   

public class ToDoApp 
{
 public static void main(String[] args)
 {
  
     JFrame frame = new JFrame("To-Do List");
     frame.setSize(400, 400);
     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     frame.setLayout(new BorderLayout());

     DefaultListModel<String> listModel = new DefaultListModel<>();
     JList<String> taskList = new JList<>(listModel);
     JScrollPane scrollPane = new JScrollPane(taskList);

     JTextField taskField = new JTextField();
     JButton addButton = new JButton("Add");
     JButton deleteButton = new JButton("Delete");

   
     JPanel panel = new JPanel();
     panel.setLayout(new GridLayout(1, 3, 5, 5));
     panel.add(taskField);
     panel.add(addButton);
     panel.add(deleteButton);

   
     frame.add(scrollPane, BorderLayout.CENTER);
     frame.add(panel, BorderLayout.SOUTH);


     addButton.addActionListener(e -> {
         String task = taskField.getText();
         if (!task.isEmpty()) {
             listModel.addElement(task);
             taskField.setText("");
         }
     });
     deleteButton.addActionListener(e -> {
         int selectedIndex = taskList.getSelectedIndex();
         if (selectedIndex != -1) {
             listModel.remove(selectedIndex);
         }
     });

     frame.setVisible(true);
 }
}
