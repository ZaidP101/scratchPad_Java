import javax.swing.*;
import java.awt.*;

public class Client extends JFrame {

    private JLabel turnLabel, scoreLabel;
    private JButton[][] board;

    public Client(){
        super("Tic Tac Toe");
        setSize(CommonConstrain.FRAME_SIZE);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(CommonConstrain.BACKGROUND_COLOR);

        board= new JButton[3][3];
        // ////////////////////////////////1:19:13 ///////////////////////////
        addGuiComponents();
    }
    private void addGuiComponents(){
        JLabel barLabel = new JLabel();
        barLabel.setOpaque(true);
        barLabel.setBackground(CommonConstrain.BAR_COLOR);
        barLabel.setBounds(0, 0, CommonConstrain.FRAME_SIZE.width, 25);

        turnLabel =  new JLabel(CommonConstrain.X_LABEL);
        turnLabel.setHorizontalAlignment(SwingConstants.CENTER);
        turnLabel.setFont(new Font("Dialog", Font.PLAIN, 40));
        turnLabel.setPreferredSize(new Dimension(100, turnLabel.getPreferredSize().height));
        turnLabel.setOpaque(true);
        turnLabel.setBackground(CommonConstrain.X_COLOR);
        turnLabel.setForeground(CommonConstrain.BOARD_COLOR);
        turnLabel.setBounds(
                (CommonConstrain.FRAME_SIZE.width-turnLabel.getPreferredSize().width)/2,
                0,
                turnLabel.getPreferredSize().width,
                turnLabel.getPreferredSize().height
        );

        scoreLabel = new JLabel(CommonConstrain.SCORE_LABEL);
        scoreLabel.setFont(new Font("Dialog", Font.PLAIN, 40));
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        scoreLabel.setForeground(CommonConstrain.BOARD_COLOR);
        scoreLabel.setBounds(
                0,
                turnLabel.getY() + turnLabel.getPreferredSize().height + 25,
                CommonConstrain.FRAME_SIZE.width,
                scoreLabel.getPreferredSize().height
        );

        GridLayout gridLayout = new GridLayout(3,3);
        JPanel boardPanel = new JPanel(gridLayout);
        boardPanel.setBounds(
                0,
                scoreLabel.getY() + scoreLabel.getPreferredSize().height +35,
                CommonConstrain.BOARD_SIZE.width,
                CommonConstrain.BOARD_SIZE.height
        );

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){
                JButton button = new JButton();
                button.setFont(new Font("Dialog", Font.PLAIN, 100));
                button.setPreferredSize(CommonConstrain.BUTTON_SIZE);
                button.setBackground(CommonConstrain.BACKGROUND_COLOR);
                button.setBorder(BorderFactory.createLineBorder(CommonConstrain.BOARD_COLOR));

                board[i][j] = button;
                boardPanel.add(board[i][j]);

            }
        }

        getContentPane().add(turnLabel);
        getContentPane().add(barLabel);
        getContentPane().add(scoreLabel);
        getContentPane().add(boardPanel);
    }
}
