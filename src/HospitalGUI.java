// HospitalGUI.java - Uses BorderLayout + GridLayout + FlowLayout, ActionListener + WindowListener
import javax.swing.*; import java.awt.*; import java.awt.event.*;
public class HospitalGUI extends JFrame implements ActionListener {
    private HospitalSystem system = new HospitalSystem();
    private JTextField idField, nameField, ageField, symptomsField, arrivalField;
    private JComboBox<String> triageBox;
    private JTextArea outputArea;
    private JButton registerBtn, assignBtn, reportBtn, testBtn;

    public HospitalGUI(){
        setTitle("Hospital Emergency Triage System - Team 01");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // AWT Panel example
        Panel topPanel = new Panel(new GridLayout(6,2));
        topPanel.add(new Label("Patient ID:")); idField = new JTextField(); topPanel.add(idField);
        topPanel.add(new Label("Name:")); nameField = new JTextField(); topPanel.add(nameField);
        topPanel.add(new Label("Age:")); ageField = new JTextField(); topPanel.add(ageField);
        topPanel.add(new Label("Symptoms:")); symptomsField = new JTextField(); topPanel.add(symptomsField);
        topPanel.add(new Label("Arrival Time (HH:MM):")); arrivalField = new JTextField(); topPanel.add(arrivalField);
        topPanel.add(new Label("Triage:")); triageBox = new JComboBox<>(new String[]{"CRITICAL","URGENT","ROUTINE"}); topPanel.add(triageBox);

        outputArea = new JTextArea(); outputArea.setEditable(false);
        JPanel btnPanel = new JPanel(new FlowLayout());
        registerBtn = new JButton("Register"); assignBtn = new JButton("Assign Room");
        reportBtn = new JButton("Generate Report"); testBtn = new JButton("Run Demo Tests");
        for(JButton b: new JButton[]{registerBtn, assignBtn, reportBtn, testBtn}){ b.addActionListener(this); btnPanel.add(b); }

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter(){ public void windowClosing(WindowEvent e){ System.out.println("App closed"); } });
        setVisible(true);
    }

    @Override public void actionPerformed(ActionEvent e){
        try {
            if(e.getSource()==registerBtn){
                String id = idField.getText(); String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                TriageCategory cat = TriageCategory.valueOf((String)triageBox.getSelectedItem());
                Patient p = new Patient(id, name, age, symptomsField.getText(), arrivalField.getText(), cat);

                // Run workers WITHOUT blocking EDT - use new Thread, not join() on EDT
                new Thread(() -> {
                    try {
                        system.registerPatient(p);
                        TriageWorker tw = new TriageWorker(system, p);
                        tw.start(); tw.join(); // join in background thread, not EDT
                        SwingUtilities.invokeLater(() -> outputArea.append("Registered: "+p+"\n"));
                    } catch (DuplicatePatientException ex){
                        SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, ex.getMessage()));
                    } catch (Exception ex){
                        SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage()));
                    }
                }).start();
            }
            if(e.getSource()==reportBtn){
                new Thread(() -> {
                    ReportWorker rw = new ReportWorker(system);
                    rw.start();
                    try{ rw.join(); } catch(InterruptedException ex){ Thread.currentThread().interrupt(); }
                    SwingUtilities.invokeLater(() -> outputArea.append(system.generateReport()+"\n"));
                }).start();
            }
        } catch (InvalidPatientRecordException ex){
            JOptionPane.showMessageDialog(this, "Invalid: "+ex.getMessage());
        } catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Age must be a number");
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        } finally {
            System.out.println("Action completed");
        }
    }
}
