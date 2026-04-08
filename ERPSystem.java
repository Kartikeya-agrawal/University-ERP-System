package com.erp;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ERPSystem extends JFrame {

    JTextField nameField, courseField, emailField;
    JButton addButton, viewButton;

    StudentDAO dao = new StudentDAO();

    public ERPSystem() {

        setTitle("University ERP System");
        setSize(400,300);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50,50,100,30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150,50,150,30);
        add(nameField);

        JLabel courseLabel = new JLabel("Course");
        courseLabel.setBounds(50,100,100,30);
        add(courseLabel);

        courseField = new JTextField();
        courseField.setBounds(150,100,150,30);
        add(courseField);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(50,150,100,30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150,150,150,30);
        add(emailField);

        addButton = new JButton("Add Student");
        addButton.setBounds(50,200,120,30);
        add(addButton);

        viewButton = new JButton("View Students");
        viewButton.setBounds(200,200,140,30);
        add(viewButton);

        addButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String course = courseField.getText();
                String email = emailField.getText();

                Student s = new Student(name, course, email);

                dao.addStudent(s);

                JOptionPane.showMessageDialog(null,"Student Added");

            }
        });

        viewButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                dao.viewStudents();

            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {

        new ERPSystem();

    }
}
