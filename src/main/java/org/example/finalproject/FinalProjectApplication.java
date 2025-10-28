package org.example.finalproject;

import GUI.JMyFrame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;

@SpringBootApplication
public class FinalProjectApplication {

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false");
        SpringApplication.run(FinalProjectApplication.class, args);
        SwingUtilities.invokeLater(() -> {
            JMyFrame frame = new JMyFrame();
        });
    }

}
