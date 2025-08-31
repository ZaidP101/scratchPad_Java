import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Client extends JFrame {
    private Server server;

    public Client(){
        super("Pass Generator");
        setSize(540, 570);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        server = new Server();
        addComponents();
    }
    public void addComponents(){
        JLabel title = new JLabel("Pass Generator");
        title.setBounds(0, 10, 540, 39);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Dialog", Font.BOLD,32));
        add(title);

        JTextArea passText = new JTextArea();
        passText.setEditable(false);
        passText.setFont(new Font("Dialog", Font.BOLD, 32));
        JScrollPane passOutPutPanel = new JScrollPane(passText);
        passOutPutPanel.setBounds(25, 97, 479, 70);
        passOutPutPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(passOutPutPanel);

        JLabel passLength = new JLabel("Length");
        passLength.setFont(new Font("Dialog", Font.PLAIN, 32));
        passLength.setBounds(25, 215, 272, 39);
        add(passLength);

        JTextArea lengthText = new JTextArea();
        lengthText.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        lengthText.setBounds(310, 215, 192, 39);
        lengthText.setFont(new Font("Dialog", Font.PLAIN, 32));
        add(lengthText);

        JToggleButton upper = new JToggleButton("Upper");
        upper.setBounds(25, 302, 225, 56);
        upper.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(upper);

        JToggleButton lower = new JToggleButton("Lower");
        lower.setBounds(282, 305, 225, 56);
        lower.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(lower);

        JToggleButton num = new JToggleButton("Numbers");
        num.setBounds(25, 373, 225, 56);
        num.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(num);

        JToggleButton special = new JToggleButton("Special");
        special.setBounds(282, 373, 225, 56);
        special.setFont(new Font("Dialog", Font.PLAIN, 26));
        add(special);

        JButton gen = new JButton("Generate");
        gen.setFont(new Font("Dialog", Font.PLAIN, 32));
        gen.setBounds(25, 477, 225, 41);
        gen.setHorizontalAlignment(SwingConstants.CENTER);
        gen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(lengthText.getText().isEmpty()) return;
                boolean selected = upper.isSelected() || lower.isSelected() || num.isSelected()
                        || special.isSelected();
                int len = Integer.parseInt(lengthText.getText());
                if(selected){
                    String result = server.genResult(len, upper.isSelected(), lower.isSelected(), num.isSelected(), special.isSelected());
                    passText.setText(result);
                }
            }
        });
        add(gen);

        JButton reset = new JButton("Reset");
        reset.setFont(new Font("Dialog", Font.PLAIN, 32));
        reset.setBounds(282, 477, 225, 41);
        reset.setHorizontalAlignment(SwingConstants.CENTER);
        reset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lengthText.setText("");
                passText.setText("");
                upper.setSelected(false);
                lower.setSelected(false);
                num.setSelected(false);
                special.setSelected(false);
            }
        });
        add(reset);

    }
}
