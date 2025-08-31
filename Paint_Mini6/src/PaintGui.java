import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PaintGui extends JFrame {
    public PaintGui(){
        super("Playground for Painters");
        setResizable(false);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setPreferredSize(new Dimension(1500, 1000));
        pack();

        addPaintGui();
    }
    public void addPaintGui(){
        JPanel canvasPanel = new JPanel();
        SpringLayout springLayout = new SpringLayout();
        canvasPanel.setLayout(springLayout);
        Canvas canvas = new Canvas(1500,950);
        canvasPanel.add(canvas);
        springLayout.putConstraint(springLayout.NORTH, canvas, 50, springLayout.NORTH, canvasPanel);

        JButton chooseColorButton = new JButton("Choose Color");
        chooseColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Color c = JColorChooser.showDialog(null, "Select a color", Color.BLACK);
                chooseColorButton.setBackground(c);
                canvas.setColor(c);
            }
        });
        canvasPanel.add(chooseColorButton);
        springLayout.putConstraint(springLayout.NORTH, chooseColorButton, 10, springLayout.NORTH, canvasPanel);
        springLayout.putConstraint(springLayout.WEST, chooseColorButton, 25, springLayout.WEST, canvasPanel);
        this.getContentPane().add(canvasPanel);

        JButton resetButton = new JButton("RESET");
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                canvas.resetCanvas();
            }
        });
        canvasPanel.add(resetButton);
        this.getContentPane().add(canvasPanel);
        springLayout.putConstraint(springLayout.NORTH, resetButton, 10, springLayout.NORTH, canvasPanel);
        springLayout.putConstraint(springLayout.WEST, resetButton, 150, springLayout.WEST, canvasPanel);

    }
}
