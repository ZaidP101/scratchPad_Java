import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Client extends JFrame {
    private Server server;
    private JTextArea result;
    public Client(){
        super("Counter");
        setResizable(false);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(540,570);
        server = new Server();
        addComponents();
    }
    private void addComponents(){
        JLabel label = new JLabel("Increment Counter");
        label.setFont(new Font("Dialog", Font.BOLD, 32));
        label.setBounds(0, 10, 540, 39);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        add(label);

        JButton button = new JButton("sum + i");
        button.setFont(new Font("Dialog", Font.PLAIN, 32));
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        button.setBounds(150, 202, 225, 56);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int res = server.generate();
                result.setText(String.valueOf(res));
            }
        });
        add(button);

        result = new JTextArea();
        result.setFont(new Font("Dialog", Font.PLAIN, 32));
        result.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        result.setBounds(150, 102, 225, 56);
        add(result);


    }
}
