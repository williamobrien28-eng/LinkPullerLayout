import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class Layout implements ActionListener {
    private JFrame mainFrame;
    private JTextArea textArea;
    private JTextField display;
    private int WIDTH=800;
    private int HEIGHT=700;
    private JButton submitButton;
    private JButton resetButton;
    private JButton clearInputButton;
    private JScrollPane scrollPane;
    private JTextField filter;
    //referenced oracle help center for scrollpane help



    public Layout() {
        prepareGUI();
    }

    public static void main(String[] args) {
        Layout swingControlDemo = new Layout();
        swingControlDemo.showEventDemo();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("graded layout hw ");
        mainFrame.setSize(WIDTH, HEIGHT);
        mainFrame.setLayout(new BorderLayout());

        //menu at top





        //end menu at top

        // ta = new JTextArea();
        // ta.setBounds(50, 5, WIDTH-100, HEIGHT-50);
        // mainFrame.add(mb);  //add menu bar
        //  mainFrame.add(ta);//add typing area
        // mainFrame.setJMenuBar(mb); //set menu bar


        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });
        // controlPanel = new JPanel();
        //  controlPanel.setLayout(new BorderLayout()); //set the layout of the pannel

        //mainFrame.add(controlPanel);
        mainFrame.setVisible(true);
    }

    private void showEventDemo() {
        JPanel topPanel = new JPanel(new GridLayout(2, 1));

        JPanel inputPanel = new JPanel();
        JLabel inputLabel = new JLabel("Link: ");
        display = new JTextField(30);
        display.setBackground(Color.white);;
        display.setForeground(Color.BLACK);
        filter = new JTextField(10);
        filter.setBackground(Color.white);;
        filter.setForeground(Color.BLACK);
        inputPanel.add(inputLabel);
        inputPanel.add(display);
        inputPanel.add(filter);
        inputPanel.setBackground(new Color(220, 235, 255));

        JPanel buttonPanel = new JPanel();
        submitButton = new JButton("Submit");
        submitButton.setBackground(new Color(30, 80, 170));
        submitButton.setForeground(Color.black);
        submitButton.setOpaque(true);
        //referenced stackoverflow and w3 schools to figure out how to do color
        resetButton = new JButton("Reset");
        resetButton.setBackground(new Color(220, 235, 255));
        resetButton.setForeground(Color.black);
        resetButton.setOpaque(true);
        clearInputButton = new JButton("Clear Input Only");
        clearInputButton.setBackground(new Color(230, 218, 250));
        clearInputButton.setForeground(new Color(65, 35, 105));
        clearInputButton.setOpaque(true);

        submitButton.setActionCommand("Submit");
        resetButton.setActionCommand("Reset");
        clearInputButton.setActionCommand("ClearInput");

        submitButton.addActionListener(this);
        resetButton.addActionListener(this);
        clearInputButton.addActionListener(this);

        buttonPanel.add(submitButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(clearInputButton);
        buttonPanel.setBackground(new Color(170,200,250));

        topPanel.add(inputPanel);
        topPanel.add(buttonPanel);
        mainFrame.setVisible(true);
        mainFrame.setBackground(Color.white);
        textArea = new JTextArea();
        textArea.setBackground(new Color(240, 247, 255));
        textArea.setEditable(false);
        textArea.setForeground(Color.BLACK);
        scrollPane = new JScrollPane(textArea);
        scrollPane.setBackground(Color.white);

        // Add components to main frame
        mainFrame.add(topPanel, BorderLayout.NORTH);
        mainFrame.add(scrollPane, BorderLayout.CENTER);


        mainFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Submit")) {
            String website = display.getText();
            String search = filter.getText();

           // String texts = filter.getText();
            //keep commentedo ut ofr now might need later tho
            // textArea.append(texts + "\n");
            // referenced oracle java documents for help
        } else if (command.equals("Reset")) {
            display.setText("");
            textArea.setText("");
        } else if (command.equals("ClearInput")) {
            display.setText("");
        }

    }


}