/// ////////////////////////////////////////////////////////////////////////////////// Just Practice ////////////////////////////////////////////////////////////////////////////

//package gui;
//
//import Service.CalculatorService;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//
//public class test extends JFrame implements ActionListener {
//    private final SpringLayout springLayout = new SpringLayout();
//    private CalculatorService calculatorService;
//
//    private JButton button[];
//    private JTextField displayField;
//
//    private boolean pressedOpretor= false;
//    private boolean presedEqual = false;
//
//    public test(){
//        calculatorService = new CalculatorService();
//        addGUI();
//    }
//    public void addGUI(){
//        displayGui();
//        buttonsGui();
//    }
//    public void displayGui(){
//        JPanel dispalPanel = new JPanel();
//        displayField = new JTextField();
//
//        dispalPanel.add(displayField);
//        this.getContentPane().add(dispalPanel);
//    }
//    public void buttonsGui(){
//        GridLayout gridLayout= new GridLayout(4,4);
//        JPanel buttonPanel = new JPanel();
//        buttonPanel.setLayout(gridLayout);
//        button = new JButton[16];
//        for(int i=0; i<16; i++){
//            JButton button = new JButton(getButtonLable(i));
//            button.addActionListener(this);
//            buttonPanel.add(button);
//        }
//        this.getContentPane().add(buttonPanel);
//    }
//    public String getButtonLable(int index){
//        switch (index){
//            case 0:
//                return "1";
//        }
//        return "";
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String pb = e.getActionCommand();
//        if(pb.matches("[0-9]")){
//            if(presedEqual || pressedOpretor || displayField.getText().equals("0")){
//                displayField.setText(pb);
//            }else {
//                displayField.setText(displayField.getText() + pb);
//            }
//            pressedOpretor = false;
//            presedEqual = false;
//        } else if (pb.equals("=")) {
//            calculatorService.setNum2(Double.parseDouble(displayField.getText()));
//
//            double result = 0;
//            switch (calculatorService.getMathSymbols()){
//                case '+':
//                    result = calculatorService.add();
//            }
//            presedEqual = true;
//            pressedOpretor= false;
//        }else if (pb.equals(".")){
//            if(!displayField.getText().contains(".")){
//                displayField.setText(displayField.getText() + pb);
//            }
//        }else {
//            if(!pressedOpretor){
//                calculatorService.setNum1(Double.parseDouble(displayField.getText()));
//            }
//            calculatorService.setMathSymbols(displayField.getText().charAt(0));
//            pressedOpretor = true;
//            presedEqual = false
//        }
//    }
//}
