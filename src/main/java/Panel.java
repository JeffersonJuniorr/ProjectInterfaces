import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Panel extends Labels{
    Labels labels = new Labels();

    public void interfacePanel () {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        panel.add(labels.nomesLabel());
        panel.add(labels.nomesField());
        panel.add(labels.comentatiosLabels());
        panel.add(labels.comentatiosAreas());

//        panel.add(nomeLabel);
//        panel.add(nomeField);
//        panel.add(comentarioLabel);
//        panel.add(comentarioArea);
//        panel.add(interesseAWS);
//        panel.add(radioSim);
//        panel.add(radioNao);
//        panel.add(enviarButton);
    }

    public void funcoesPanel () {


//        JPanel panel = new JPanel();
//        panel.setLayout(new FlowLayout());

//        panel.add(nomeLabel);
//        panel.add(nomeField);
//        panel.add(comentarioLabel);
//        panel.add(comentarioArea);
//        panel.add(interesseAWS);
//        panel.add(radioSim);
//        panel.add(radioNao);
//        panel.add(enviarButton);

        enviarButton.addActionListener(e -> {
            String nome = nomeField.getText();
            String comentario = comentarioArea.getText();
            System.out.println("Nome: " + nome + "Comentário: " + comentario);
        });

        enviarButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                enviarButton.setText("Clique aqui para Enviar!");
            }
            public void mouseExited(MouseEvent e) {
                enviarButton.setText("Enviar");
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}

