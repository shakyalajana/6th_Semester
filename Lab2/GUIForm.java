package Lab2;

import javax.swing.*;
import java.awt.event.*;
public class GUIForm implements ActionListener{
    JLabel lname, lpw, lcountry, lgender, lblevel, lbpackage;
    JLabel name, pw, country, gender, llevel, lpackage;
    JTextField tname;
    JPasswordField tpw;
    JCheckBox cm, cf;
    JComboBox<String> cmb;
    JList list;
    JRadioButton r1, r2;
    JButton submit;
    JFrame f;
    JPanel p;
    public void createForm() {
        lname = new JLabel("Name");
        lpw = new JLabel("Password");
        lcountry = new JLabel("Select Country");
        lgender = new JLabel("Gender");
        lblevel = new JLabel("Select Level");
        lbpackage = new JLabel("Select Package");
        
        tname = new JTextField();
        tpw = new JPasswordField();
        
        cm = new JCheckBox("Male");
        cf = new JCheckBox("Female");
        
        cmb = new JComboBox();
        cmb.addItem("Nepal");
        cmb.addItem("Japan");
        cmb.addItem("United States");
        cmb.addItem("India");
        cmb.addItem("China");
        cmb.addItem("Australia");
        cmb.addItem("Phillipines");
        
        String level[] = {"Schooling", "Intermediate", "Bachelors", "Masters", "Doctrate"};
        list = new JList(level);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setViewportView(list);
        
        r1 = new JRadioButton("Standard");
        r2 = new JRadioButton("Premium");
        ButtonGroup bg1 = new ButtonGroup();
        ButtonGroup bg2 = new ButtonGroup();
        bg1.add(cm);
        bg1.add(cf);
        bg2.add(r1);
        bg2.add(r2);
        submit = new JButton("Submit");
        
        lname.setBounds(50, 40, 200, 25);
        lpw.setBounds(50, 80, 200, 25);
        lcountry.setBounds(50, 120, 200, 25);
        lgender.setBounds(50, 160, 200, 25);
        lblevel.setBounds(50, 200, 200, 25);
        lbpackage.setBounds(50, 300, 200, 25);
        
        tname.setBounds(250, 40, 150, 25);
        tpw.setBounds(250, 80, 150, 25);
        cmb.setBounds(250, 120, 150, 25);
        cm.setBounds(250, 160, 150, 25);
        cf.setBounds(400, 160, 150, 25);
        scrollPane.setBounds(250, 200, 200, 75);
        r1.setBounds(250, 300, 100, 25);
        r2.setBounds(350, 300, 100, 25);
        
        submit.setBounds(200, 380, 100, 25);
        submit.setToolTipText("Add a record");
        submit.addActionListener(this);
        
        f = new JFrame("Register Form");
        p = new JPanel();
        p.setLayout(null);
        
        p.add(lname);
        p.add(lpw);
        p.add(lcountry);
        p.add(lgender);
        p.add(lblevel);
        p.add(lbpackage);
        
        p.add(tname);
        p.add(tpw);
        p.add(cmb);
        p.add(submit);
        p.add(cm);
        p.add(cf);
        p.add(scrollPane);
        p.add(r1);
        p.add(r2);
        
        f.getContentPane().add(p);
        f.setSize(500, 500);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if(e.getSource().equals(submit))
        {
            JOptionPane.showMessageDialog(f, "Information recorded successfully!!!");
            String rname = tname.getText();
            String pass = String.valueOf(tpw.getPassword());
            String rcountry = cmb.getSelectedItem().toString();
            String gen;
            if(cm.isSelected())
                gen = "Male";
            else
                gen = "Female";
            String level = list.getSelectedValue().toString();
            String pack;
            if(r1.isSelected())
                pack = "Standard";
            else
                pack = "Premium";
            createNewForm(rname, pass, rcountry, gen, level, pack);
        }
    }
    public void createNewForm(String rname, String pass, String rcountry, String gen, String level, String pack)
    {
        lname = new JLabel("Name");
        lpw = new JLabel("Password");
        lcountry = new JLabel("Country");
        lgender = new JLabel("Gender");
        lblevel = new JLabel("Selected Level");
        lbpackage = new JLabel("Selected Package");
        name = new JLabel();
        pw = new JLabel();
        country = new JLabel();
        gender = new JLabel();
        llevel = new JLabel();
        lpackage = new JLabel();
        
        name.setText(rname);
        pw.setText(pass);
        country.setText(rcountry);
        gender.setText(gen);
        llevel.setText(level);
        lpackage.setText(pack);
        
        lname.setBounds(50, 40, 200, 25);
        lpw.setBounds(50, 80, 200, 25);
        lcountry.setBounds(50, 120, 200, 25);
        lgender.setBounds(50, 160, 200, 25);
        lblevel.setBounds(50, 200, 200, 25);
        lbpackage.setBounds(50, 240, 200, 25);
        
        name.setBounds(250, 40, 150, 25);
        pw.setBounds(250, 80, 150, 25);
        country.setBounds(250, 120, 150, 25);
        gender.setBounds(250, 160, 100, 25);
        llevel.setBounds(250, 200, 150, 25);
        lpackage.setBounds(250, 240, 100, 25);
        
        p = new JPanel();
        p.setLayout(null);
        p.add(lname);
        p.add(lpw);
        p.add(lcountry);
        p.add(lgender);
        p.add(lblevel);
        p.add(lbpackage);
        
        p.add(name);
        p.add(pw);
        p.add(country);
        p.add(gender);
        p.add(llevel);
        p.add(lpackage);
        
        f = new JFrame("Registered Information");
        f.add(p);
        f.setSize(500, 500);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
    
    public static void main(String args[])
    {
        GUIForm form = new GUIForm();
        form.createForm();
    }
}
