import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Client extends JFrame implements ActionListener{

    JButton rockButton, paperButton, scissorsButton;
    JLabel computerChoice;
    JLabel playerScoreLabel, computerScoreLabel;
    Server server;

    public Client(){
         super("Rock Paper Scissors");
         setSize(450, 574);
         setLayout(null);
         setDefaultCloseOperation(EXIT_ON_CLOSE);
         setLocationRelativeTo(null);
         server = new Server();
         addGuiComponents();
    }
    public void addGuiComponents(){
         computerScoreLabel = new JLabel("Computer: 0");
         computerScoreLabel.setBounds(0, 43, 450, 30);
         computerScoreLabel.setFont(new Font("Dialog",Font.BOLD, 26));
         computerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
         add(computerScoreLabel);



         computerChoice =  new JLabel("?");
         computerChoice.setBounds(175, 118, 98, 81);
         computerChoice.setFont(new Font("Dialog", Font.PLAIN, 18));
         computerChoice.setHorizontalAlignment(SwingConstants.CENTER);
         computerChoice.setBorder(BorderFactory.createLineBorder(Color.BLACK));
         add(computerChoice);

         playerScoreLabel = new JLabel("Player: 0");
         playerScoreLabel.setBounds(0, 317, 450, 30);
         playerScoreLabel.setFont(new Font("Dialog",Font.BOLD, 26));
         playerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
         add(playerScoreLabel);

         rockButton = new JButton("Rock");
         rockButton.setBounds(40, 385, 105, 81);
         rockButton.setFont(new Font("Dialog", Font.PLAIN, 18));
         rockButton.addActionListener(this);
         add(rockButton);

         paperButton = new JButton("Paper");
         paperButton.setBounds(165, 385, 105, 81);
         paperButton.setFont(new Font("Dialog", Font.PLAIN, 18));
         paperButton.addActionListener(this);
         add(paperButton);

         scissorsButton =  new JButton("Scissors");
         scissorsButton.setBounds(290, 385, 105, 81);
         scissorsButton.setFont(new Font("Dialog", Font.PLAIN, 18));
         scissorsButton.addActionListener(this);
         add(scissorsButton);

//         showDialog("Test Message");
    }
    private void showDialog(String message){
        JDialog resultDialog = new JDialog(this, "Result", true);
        resultDialog.setSize(227, 124);
        resultDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        resultDialog.setResizable(false);


        JLabel resultLabel =  new JLabel(message);
        resultLabel.setFont(new Font("Dialog", Font.BOLD, 18));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultDialog.add(resultLabel, BorderLayout.CENTER);

        JButton tryAgainButton = new JButton("Try Again ?");
        tryAgainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                computerChoice.setText("?");
                resultDialog.dispose();
            }
        });
        resultDialog.add(tryAgainButton, BorderLayout.SOUTH);
        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String playerChoice = e.getActionCommand().toString();

        String result = server.play(playerChoice);
        computerChoice.setText(server.getComputerChoice());

        computerScoreLabel.setText("Computer : "+ server.getComputerScore());
        playerScoreLabel.setText("Player :"+ server.getPlayerScore());

        showDialog(result);
    }
}
