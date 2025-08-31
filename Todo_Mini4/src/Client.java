import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Client extends JFrame implements ActionListener {

    private JPanel taskPanel, taskComponentPanel;

    public Client(){
        super("Todo List");
        setDefaultCloseOperation(EXIT_ON_CLOSE);;
        setResizable(false);
        setPreferredSize(CommonConstants.GUI_SIZE);
        pack();
        setLocationRelativeTo(null);
        setLayout(null);

        addGuiComponents();
    }
    private  void addGuiComponents(){
        JLabel bannerLabel = new JLabel("Todo List");
        bannerLabel.setBounds(
                (CommonConstants.GUI_SIZE.width - bannerLabel.getPreferredSize().width)/2,
                15,
                CommonConstants.BANNER_SIZE.width,
                CommonConstants.BANNER_SIZE.height
        );
        taskPanel = new JPanel();

        taskComponentPanel = new JPanel();
        taskComponentPanel.setLayout(new BoxLayout(taskComponentPanel, BoxLayout.Y_AXIS));
        taskPanel.add(taskComponentPanel);

        JScrollPane scrollPanel = new JScrollPane(taskPanel);
        scrollPanel.setBounds(
                8, 70, CommonConstants.TASKPANEL_SIZE.width, CommonConstants.TASKPANEL_SIZE.height
        );
        scrollPanel.setMaximumSize(CommonConstants.TASKPANEL_SIZE);
        scrollPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPanel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPanel.setBorder(BorderFactory.createLoweredBevelBorder());

        JScrollBar verticalScrollBar = scrollPanel.getVerticalScrollBar();
        verticalScrollBar.setUnitIncrement(20);

        JButton addTaskButton = new JButton("Add Task");
        addTaskButton.setBounds(
                -5, CommonConstants.GUI_SIZE.height - 80,
                CommonConstants.ADDTASK_BUTTON.width, CommonConstants.ADDTASK_BUTTON.height
        );
        addTaskButton.addActionListener(this);
        this.getContentPane().add(bannerLabel);
        this.getContentPane().add(scrollPanel);
        this.getContentPane().add(addTaskButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if(command.equalsIgnoreCase("Add Task")){ //to compares two strings, but ignores the case (uppercase/lowercase)
            TaskComponents taskComponents = new TaskComponents(taskComponentPanel);
            taskComponentPanel.add(taskComponents);

            if(taskComponentPanel.getComponentCount()>1){
                TaskComponents previousTask = (TaskComponents) taskComponentPanel.getComponent(
                        taskComponents.getComponentCount()-2
                );
                previousTask.getTaskField().setBackground(null);
            }

            taskComponents.getTaskField().requestFocus(); // Requests that the JTextPane receive keyboard focus.
            repaint(); // Tells the component (likely your JFrame or JPanel) to redraw itself.
            revalidate(); // Recalculates layout and component sizes/positions.
        }
    }
}
