import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URI;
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
        //build the layout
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
        //consulted javastackoverflow :)
        Font labelFont = new Font(Font.MONOSPACED, Font.BOLD, 14);
        Font textFont = new Font(Font.MONOSPACED, Font.PLAIN, 14);
        JLabel filterLabel = new JLabel("Filter: ");
        inputLabel.setFont(labelFont);
        filterLabel.setFont(labelFont);
        display.setFont(textFont);
        filter.setFont(textFont);
        inputPanel.add(filterLabel);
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
        //consulted javastackoverflow:)
        textArea = new JTextArea();
        textArea.setFont(textFont);
        submitButton.setFont(labelFont);
        resetButton.setFont(labelFont);
        clearInputButton.setFont(labelFont);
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
    // Handle Submit reset and clear input only when the user clicks a button.
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        // Read the UrL aad filter from the input boxes and start a fresh search
        if (command.equals("Submit")) {
            String website = display.getText();
            //java stackoverflow
            String search = filter.getText();
            textArea.setText("");
            boolean foundLink = false;
            boolean foundMatch = false;
            try{
                URL url = new URL (website);
                URLConnection urlc = url.openConnection();
                urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(urlc.getInputStream())
                );
                //consulkted java stackoverflow
                URI pageAddress = URI.create(urlc.getURL().toString());
                String line;
                // Read the HTML one line at a time and look for links inside  quotes href
                while ((line = reader.readLine()) != null) {
                    int startIndex = line.indexOf("href=");
                    while (startIndex != -1) {
                        String newSubstring = line.substring(startIndex);
                        int equalsIndex = newSubstring.indexOf("=");
                        if (equalsIndex != -1) {
                            int doubleQuote = newSubstring.indexOf("\"", equalsIndex + 1);
                            int singleQuote = newSubstring.indexOf("'", equalsIndex + 1);
                            int startQuote = doubleQuote;
                            if (singleQuote != -1 && (startQuote == -1 || singleQuote < startQuote)) {
                                startQuote = singleQuote;
                            }
                            if (startQuote != -1) {
                                char quote = newSubstring.charAt(startQuote);
                                int endIndex = newSubstring.indexOf(quote, startQuote + 1);
                                if (endIndex != -1) {
                                    // Turn a partial link like into a full complete URL before checking the filter.
                                    String newSubstring2 = newSubstring.substring(startQuote + 1, endIndex);
                                    //consulted java stack
                                    try {
                                        newSubstring2 = pageAddress.resolve(newSubstring2).toString();

                                        //consulted java stackover flow a lot
                                        if (newSubstring2.startsWith("https://") || newSubstring2.startsWith("http://")) {
                                            foundLink = true;

                                            if (newSubstring2.contains(search.toLowerCase())) {
                                                foundMatch = true;
                                                textArea.append(newSubstring2 + "\n");
                                            }
                                        }
                                    } catch (IllegalArgumentException ex) {
                                        // Skip a bad link and keep reading the page.

                                    }
                                }
                            }
                        }
                        startIndex = line.indexOf("href=", startIndex + 5);
                    }
                }
                //cosnulted java stack overflow oracle documents learn java online w3 schools
                reader.close();
                // Tell the user whether the page had no links or the filter matched none of them and then loke tell them that ot doesnt work and that they should change it e
                if (!foundLink) {
                    textArea.setText("No links were found on this page.");
                } else if (!foundMatch) {
                    textArea.setText("No links matched your filter.");
                }
            } catch (Exception ex) {
                textArea.setText("Could not read the page. Check the website address.\n"
                        + ex.getMessage());
            }

           // String texts = filter.getText();
            //keep commentedo ut ofr now might need later tho
            // textArea.append(texts + "\n");
            // referenced oracle java documents for help
        }  else if (command.equals("Reset")) {
        display.setText("");
        filter.setText("");
        textArea.setText("");
    } else if (command.equals("ClearInput")) {
        display.setText("");
        filter.setText("");
    }

    }


}