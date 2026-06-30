/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenda;

/**
 *
 * @author Armstrong
 */
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Timer;
import java.util.TimerTask;

public class Lembrete extends Agenda {
    private String categoria;

    public Lembrete(String categoria, String nome, LocalDateTime inicio, LocalDateTime fim, Prioridade prioridade) {
        super(nome, inicio, fim, prioridade);
        this.categoria = categoria;
    }

    public String getCategoria() {
        return this.categoria;
    }

    
    public void Lembrete() {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime horarioAlerta = this.inicio.minusMinutes(5); 
        if (horarioAlerta.isAfter(agora)) {
            long delay = Duration.between(agora, horarioAlerta).toMillis();
            
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    // Exibe um pop-up simples na tela do usuário
                    javax.swing.JOptionPane.showMessageDialog(null, " LEMBRETE: O item '" + nome + "' começa em 5 minutos!");
                }
            }, delay);
        }
    }

    @Override
    public String Name() {
        return this.nome;
    }
}
