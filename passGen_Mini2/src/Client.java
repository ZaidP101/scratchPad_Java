import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Client extends JFrame {
    private Server server;
    public Client(){
        super("Password Generator");

        setSize(540,570);
        setResizable(false);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        server = new Server();
        addComponents();
    }
    private void addComponents(){
        JLabel titleLabel = new JLabel("Passwod Generator");
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 32));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0, 10, 540, 39);
        add(titleLabel);

        JTextArea passOutPut = new JTextArea();
        passOutPut.setEditable(false);
        passOutPut.setFont(new Font("Dialog", Font.BOLD, 32));
        JScrollPane passOutPutPanel = new JScrollPane(passOutPut);
        passOutPutPanel.setBounds(25, 97, 479, 70);
        passOutPutPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(passOutPutPanel);

        JLabel passLengthLabel = new JLabel("Password Length : ");
        passLengthLabel.setFont(new Font("Dialog", Font.PLAIN, 32));
        passLengthLabel.setBounds(25, 215, 272, 39);
        add(passLengthLabel);

        JTextArea passLengthInputArea = new JTextArea();
        passLengthInputArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        passLengthInputArea.setBounds(310, 215, 192, 39);
        passLengthInputArea.setFont(new Font("Dialog", Font.PLAIN, 32));
        add(passLengthInputArea);

        JToggleButton upperCaseToggle = new JToggleButton("Uppercase");
        upperCaseToggle.setBounds(25, 302, 225, 56);
        upperCaseToggle.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(upperCaseToggle);

        JToggleButton lowerCaseToggle = new JToggleButton("Lowercase");
        lowerCaseToggle.setBounds(282, 305, 225, 56);
        lowerCaseToggle.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(lowerCaseToggle);

        JToggleButton numberToggle = new JToggleButton("Numbers");
        numberToggle.setBounds(25, 373, 225, 56);
        numberToggle.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(numberToggle);

        JToggleButton symbolToggle = new JToggleButton("Symbols");
        symbolToggle.setBounds(282, 373, 225, 56);
        symbolToggle.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(symbolToggle);

        JButton generateButton = new JButton("Generate");
        generateButton.setFont(new Font("Dialog", Font.PLAIN, 32));
        generateButton.setBounds(155, 477, 222, 41);
        generateButton.addActionListener(new ActionListener() { // auto override and public void
            @Override
            public void actionPerformed(ActionEvent e) {
                if(passLengthInputArea.getText().length() <=0 ) return;
                boolean anyToggleSelected =
                        lowerCaseToggle.isSelected() ||
                        upperCaseToggle.isSelected() ||
                        numberToggle.isSelected() ||
                        symbolToggle.isSelected();

                int passlength = Integer.parseInt(passLengthInputArea.getText());
                if(anyToggleSelected){
                    String generatePass = server.generatePass(passlength,
                            upperCaseToggle.isSelected(),
                            lowerCaseToggle.isSelected(),
                            numberToggle.isSelected(),
                            symbolToggle.isSelected());
                    passOutPut.setText(generatePass);
                }
            }
        });
        add(generateButton);

        JButton reset = new JButton("Reset");
        reset.setFont(new Font("Dialog", Font.PLAIN, 32));
        reset.setBounds(282, 477, 225, 41);
        reset.setHorizontalAlignment(SwingConstants.CENTER);
        reset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                passOutPut.setText("");
                passLengthInputArea.setText("");
                numberToggle.setSelected(false);
                upperCaseToggle.setSelected(false);
                lowerCaseToggle.setSelected(false);
                symbolToggle.setSelected(false);
            }
        });
        add(reset);
    }
}
