import javax.swing.*;
import java.awt.*;
import java.awt.event.*; 

public class SignupTwo extends JFrame implements ActionListener{

    long random;
    JTextField pan, aadharTextField, addressTextField, cityTextField, stateTextField;
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    JComboBox religion, category, income, educationcateg, occupationcateg;
    String formno;

    SignupTwo(String formno){
        this.formno = formno;
        setLayout(null);

        setTitle("NEW APPLICATION FORM - PAGE 2");


        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);

        JLabel name = new JLabel("Religion: ");
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100, 140, 100, 30);
        add(name);

        String valreligion[] = {"Sikh", "Hindu", "Muslim", "Christian", "Other"};
        religion = new JComboBox(valreligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);

        JLabel fname = new JLabel("Category: ");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 190, 200, 30);
        add(fname);

        String valcategory[] = {"General", "OBC", "SC", "ST", "Other"};
        category = new JComboBox(valcategory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);

        JLabel dob = new JLabel("Income: ");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        String incomecategory[] = {"NULL", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000"};
        income = new JComboBox(incomecategory);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);


        JLabel education = new JLabel("Education: ");
        education.setFont(new Font("Raleway", Font.BOLD, 20));
        education.setBounds(100, 290, 300, 30);
        add(education);

        String educationvalues[] = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctrate", "Other"};
        educationcateg = new JComboBox(educationvalues);
        educationcateg.setBounds(300, 290, 400, 30);
        educationcateg.setBackground(Color.WHITE);
        add(educationcateg);


        JLabel occupation = new JLabel("Occupation: ");
        occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        occupation.setBounds(100, 340, 200, 30);
        add(occupation);

        String occupationvalues[] = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        occupationcateg = new JComboBox(occupationvalues);
        occupationcateg.setBounds(300, 340, 400, 30);
        occupationcateg.setBackground(Color.WHITE);
        add(occupationcateg);


        JLabel panLabel = new JLabel("PAN Number: ");
        panLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        panLabel.setBounds(100, 390, 200, 30);
        add(panLabel);

        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 390, 400, 30);
        add(pan);

        addressTextField = new JTextField();
        addressTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        addressTextField.setBounds(300, 390, 400, 30);
        add(addressTextField);

        JLabel aadhar = new JLabel("Aadhar Number: ");
        aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        aadhar.setBounds(100, 440, 200, 30);
        add(aadhar);

        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        aadharTextField.setBounds(300, 440, 400, 30);
        add(aadharTextField);

        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        cityTextField.setBounds(300, 440, 400, 30);
        add(cityTextField);

        JLabel seniorcitizen = new JLabel("Senior Citizen: ");
        seniorcitizen.setFont(new Font("Raleway", Font.BOLD, 20));
        seniorcitizen.setBounds(100, 490, 200, 30);
        add(seniorcitizen);

        syes = new JRadioButton("Yes");
        syes.setBounds(300, 490, 100, 30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setBounds(450, 490, 100, 30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup seniorcitizengroup = new ButtonGroup();
        seniorcitizengroup.add(syes);
        seniorcitizengroup.add(sno);

        JLabel existingacc = new JLabel("Existing Account: ");
        existingacc.setFont(new Font("Raleway", Font.BOLD, 20));
        existingacc.setBounds(100, 540, 200, 30);
        add(existingacc);

        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 540, 100, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setBounds(450, 540, 100, 30);
        eno.setBackground(Color.WHITE);
        add(eno);

        ButtonGroup existingaccgroup = new ButtonGroup();
        existingaccgroup.add(eyes);
        existingaccgroup.add(eno);

        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);

        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String formno = "" + random;
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducation = (String) educationcateg.getSelectedItem();
        String soccupation = (String) occupationcateg.getSelectedItem();
        String panNumber = pan.getText();
        String aadharNumber = aadharTextField.getText();
        String seniorcitizen = null;
        if(syes.isSelected()){
            seniorcitizen = "Yes";
        } else if(sno.isSelected()){
            seniorcitizen = "No";
        }
        
        String existingacc = null;
        if(eyes.isSelected()){
            existingacc = "Yes";
        } else if(eno.isSelected()){
            existingacc = "No";
        }
        String span = pan.getText();
        String saadhar = aadharTextField.getText();

        try{
            conn c = new conn();
            String query = "insert into signuptwo values('"+formno+"', '"+sreligion+"', '"+scategory+"', '"+seducation+"', '"+soccupation+"', '"+sincome+"', '"+seniorcitizen+"', '"+existingacc+"', '"+panNumber+"', '"+aadharNumber+"')";
            System.out.println(query);
            c.s.executeUpdate(query);

        
            setVisible(false);
            new SignupThree(formno).setVisible(true);

        }catch(Exception e){
            System.out.println(e);
        }
        
    }
    public static void main(String[] args){
        new SignupTwo("");
    }
}
    

