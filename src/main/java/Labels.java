import javax.swing.*;

public class Labels {
    public JLabel nomesLabel () {
        JLabel nomeLabel = new JLabel("Nome: ");
        return nomeLabel;
    }

    public JTextField nomesField () {
        JTextField nomeField = new JTextField(20);
        return nomeField;
    }

    public JLabel comentatiosLabels () {
        JLabel comentarioLabel = new JLabel("Cometário: ");
        return comentarioLabel;
    }

    public JTextArea comentatiosAreas () {
        JTextArea comentarioArea = new JTextArea(5, 20);
        return comentarioArea;
    }
}
