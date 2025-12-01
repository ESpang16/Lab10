import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {

    private final SortedList list = new SortedList();
    private final JTextArea output = new JTextArea();
    private final JTextField addField = new JTextField();
    private final JTextField searchField = new JTextField();

    public SortedListGUI() {
        super("Sorted List (Lab 10)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(640, 480);
        setLocationRelativeTo(null);
        JPanel control = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0; control.add(new JLabel("Add String:"), c);
        c.gridx = 1; c.gridy = 0; c.weightx = 1.0; control.add(addField, c);
        JButton addBtn = new JButton("Add");
        c.gridx = 2; c.gridy = 0; control.add(addBtn, c);

        c.gridx = 0; c.gridy = 1; control.add(new JLabel("Search:"), c);
        c.gridx = 1; c.gridy = 1; c.weightx = 1.0; control.add(searchField, c);
        JButton searchBtn = new JButton("Search");
        c.gridx = 2; c.gridy = 1; control.add(searchBtn, c);

        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(output);

        JPanel bottom = new JPanel();
        JButton clearBtn = new JButton("Clear Output");
        JButton sampleBtn = new JButton("Add Sample Items");
        bottom.add(sampleBtn);
        bottom.add(clearBtn);

        addBtn.addActionListener(e -> doAdd());
        addField.addActionListener(e -> doAdd());

        searchBtn.addActionListener(e -> doSearch());
        searchField.addActionListener(e -> doSearch());

        clearBtn.addActionListener(e -> output.setText(""));

        sampleBtn.addActionListener(e -> addSampleItems());

        setLayout(new BorderLayout());
        add(control, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void doAdd() {
        String text = addField.getText().trim();
        if (text.isEmpty()) return;

        list.add(text);
        output.append("ADDED: " + text + "\n");
        output.append(list.toString());
        output.append("-----------------------------\n");

        addField.setText("");
        addField.requestFocus();
    }

    private void doSearch() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) return;

        output.append("SEARCH: " + text + "\n");
        output.append(list.search(text) + "\n");
        output.append("-----------------------------\n");

        searchField.setText("");
        searchField.requestFocus();
    }

    private void addSampleItems() {
        String[] samples = {
                "dog", "apple", "zebra", "ball", "cat",
                "alpha", "gamma", "beta", "aardvark"
        };

        output.append("Adding Sample Items (unsorted input):\n");
        output.append("-------------------------------------\n");

        for (String s : samples) {
            output.append("Adding: " + s + "\n");
            list.add(s);
            output.append(list.toString());
            output.append("-------------------------------------\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SortedListGUI gui = new SortedListGUI();
            gui.setVisible(true);
        });
    }
}
