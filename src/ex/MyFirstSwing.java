package ex;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyFirstSwing {
    public static void main(String[] args) {
       JFrame frame = new JFrame("카운터");
       frame.setSize(300,200);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setLayout(new FlowLayout());

       JLabel label = new JLabel("0");
       JButton up = new JButton("up");
       JButton down = new JButton("down");

       final int[] count = {0};

      up.addActionListener(e -> {
          count[0]++;
          label.setText("클릭수 " + count[0]);
      });
      down.addActionListener(e -> {
            count[0]--;
            label.setText("클릭수 " + count[0]);
      });

      frame.add(label);
      frame.add(up);
      frame.add(down);

       frame.setVisible(true);

    }
}
