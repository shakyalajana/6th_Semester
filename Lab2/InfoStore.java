package Lab2;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;

// Student class
class Student {
    String name, address, contact, faculty, level, email;

    Student(String name, String address, String contact,
            String faculty, String level, String email) {

        this.name = name;
        this.address = address;
        this.contact = contact;
        this.faculty = faculty;
        this.level = level;
        this.email = email;
    }
}

public class InfoStore implements ActionListener {

    JLabel name, address, contact, faculty, level, email;

    JTextField tname, taddress, tcontact;
    JTextField tfaculty, tlevel, temail;

    JButton submit;
    JFrame f;
    JPanel p;

    // ArrayList to store three students
    ArrayList<Student> students = new ArrayList<Student>();

    void display() {

        name = new JLabel("Name");
        address = new JLabel("Address");
        contact = new JLabel("Contact");
        faculty = new JLabel("Faculty");
        level = new JLabel("Level");
        email = new JLabel("Email");

        tname = new JTextField(10);
        taddress = new JTextField(10);
        tcontact = new JTextField(10);
        tfaculty = new JTextField(10);
        tlevel = new JTextField(10);
        temail = new JTextField(10);

        submit = new JButton("Submit");
        submit.addActionListener(this);

        name.setBounds(10, 20, 80, 25);
        address.setBounds(10, 60, 80, 25);
        contact.setBounds(10, 100, 80, 25);
        faculty.setBounds(10, 140, 80, 25);
        level.setBounds(10, 180, 80, 25);
        email.setBounds(10, 220, 80, 25);

        tname.setBounds(100, 20, 160, 25);
        taddress.setBounds(100, 60, 160, 25);
        tcontact.setBounds(100, 100, 160, 25);
        tfaculty.setBounds(100, 140, 160, 25);
        tlevel.setBounds(100, 180, 160, 25);
        temail.setBounds(100, 220, 160, 25);

        submit.setBounds(100, 260, 100, 25);

        p = new JPanel();
        p.setLayout(null);

        p.add(name);
        p.add(address);
        p.add(contact);
        p.add(faculty);
        p.add(level);
        p.add(email);

        p.add(tname);
        p.add(taddress);
        p.add(tcontact);
        p.add(tfaculty);
        p.add(tlevel);
        p.add(temail);

        p.add(submit);

        f = new JFrame("Student Information Form");
        f.add(p);

        f.setSize(320, 350);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submit) {

            if (tname.getText().trim().isEmpty() ||
                taddress.getText().trim().isEmpty() ||
                tcontact.getText().trim().isEmpty() ||
                tfaculty.getText().trim().isEmpty() ||
                tlevel.getText().trim().isEmpty() ||
                temail.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    f, "Don't leave any fields empty!"
                );

            } else {

                // Creating Student object
                Student s = new Student(
                    tname.getText(),
                    taddress.getText(),
                    tcontact.getText(),
                    tfaculty.getText(),
                    tlevel.getText(),
                    temail.getText()
                );

                // Adding object to ArrayList
                students.add(s);

                JOptionPane.showMessageDialog(
                    f, "Successfully submited student "
                    + students.size()
                );

                // Clearing text fields
                tname.setText("");
                taddress.setText("");
                tcontact.setText("");
                tfaculty.setText("");
                tlevel.setText("");
                temail.setText("");

                // Display after submiting three students
                if (students.size() == 3) {
                    newdisplay();
                    f.dispose();
                }
            }
        }
    }

    // Display all submited students
    void newdisplay() {

        JFrame frame = new JFrame("Registered Students");

        JTextArea area = new JTextArea();
        area.setEditable(false);

        for (int i = 0; i < students.size(); i++) {

            Student s = students.get(i);

            area.append("Student " + (i + 1) + "\n");
            area.append("Name: " + s.name + "\n");
            area.append("Address: " + s.address + "\n");
            area.append("Contact: " + s.contact + "\n");
            area.append("Faculty: " + s.faculty + "\n");
            area.append("Level: " + s.level + "\n");
            area.append("Email: " + s.email + "\n");

            area.append("-----------------------------\n");
        }

        frame.add(new JScrollPane(area));

        frame.setSize(400, 450);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String args[]) {

        InfoStore info = new InfoStore();
        info.display();
    }
}
