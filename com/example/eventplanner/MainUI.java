package com.example.eventplanner;

import javax.swing.*;

import java.awt.event.*;

public class MainUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Sistema de Eventos");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JButton btnWedding = new JButton("Crear Boda");
        btnWedding.setBounds(100, 40, 200, 30);

        JButton btnClone = new JButton("Clonar Evento");
        btnClone.setBounds(100, 80, 200, 30);

        JTextArea area = new JTextArea();
        area.setBounds(50, 130, 300, 100);

        frame.add(btnWedding);
        frame.add(btnClone);
        frame.add(area);

        EventManager manager = new EventManager();
        Director director = new Director();

        btnWedding.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                WeddingBuilder builder = new WeddingBuilder();
                director.construct(builder, "Boda Maria", "12/12/2026", 150);

                Event wedding = builder.getEvent();
                manager.addEvent(wedding);

                area.setText("Creado:\n" + wedding.getInfo());
            }
        });

        btnClone.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Event original = manager.getFirstEvent();

                if (original != null) {
                    Event clone = original.clone();
                    clone.setGuests(200);

                    area.setText("Clonado:\n" + clone.getInfo());
                } else {
                    area.setText("No hay eventos para clonar");
                }
            }
        });

        frame.setVisible(true);
    }
}