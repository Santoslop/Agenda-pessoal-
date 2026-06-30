/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.agenda;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


/**
 *
 * @author Armstrong
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        Scanner sc = new Scanner(System.in);
        
       
        // 1. ESTRUTURA PARA TAREFAS (CÓDIGO ORIGINAL)
        
        System.out.println("Quantas tarefas deseja salvar?");
        int t = sc.nextInt();
        sc.nextLine();
        
        tarefa[] novatarefa = new tarefa[t];
        
        if (t != 0) {
            for (int i = 0; i < novatarefa.length; i++) {
                System.out.println("Digite o nome da tarefa:");
                String n = sc.nextLine();
                System.out.println("Digite a data de inicio dd/MM/yyyy HH:mm");
                String now1 = sc.nextLine();
                LocalDateTime now = LocalDateTime.parse(now1, formatador);
                System.out.println("Digite a data de fim dd/MM/yyyy HH:mm");
                String won1 = sc.nextLine();
                LocalDateTime won = LocalDateTime.parse(won1, formatador);
                
                System.out.println("Digite a prioridade da tarefa (0)baixa,(1)media e (2)elevada:");
                int p = sc.nextInt();
                sc.nextLine();
                
                Agenda.Prioridade poprio = Agenda.Prioridade.values()[p];
                System.out.println("A tarefa ja foi realizada?. Se sim digite(S) se não digite(N)");
                String ans = sc.nextLine();
                // Instanciação com 5 parâmetros
                tarefa newtarefa = new tarefa("estudo",ans, n, now, won, poprio);
                novatarefa[i] = newtarefa;
               
                
               
                System.out.println("Estado:" + newtarefa.estado(ans));
                System.out.println(newtarefa);
            }
            
            
            System.out.println("\n--- Lista de Tarefas Agrupadas por Estados ---");

            System.out.println("\n> Realizadas:");
            for (tarefa tarefa : novatarefa) {
                if (tarefa != null && "realizado".equals(tarefa.estado())) { // CORREÇÃO: Evita NullPointer e filtra correto
                    System.out.println("  - " + tarefa.nome);
                }
            }

            System.out.println("\n> Pendentes:");
            for (tarefa tarefa : novatarefa) {
                if (tarefa != null && "pendente".equals(tarefa.estado())) {
                    System.out.println("  - " + tarefa.nome);
                }
            }

            System.out.println("\n> Atrasadas:");
            for (tarefa tarefa : novatarefa) {
                if (tarefa != null && "Atrasado".equals(tarefa.estado())) {
                    System.out.println("  - " + tarefa.nome);
                }
            }

            System.out.println("\n> Não Realizadas (Passou do prazo final):");
            for (tarefa tarefa : novatarefa) {
                if (tarefa != null && "Não realizado".equals(tarefa.estado())) {
                    System.out.println("  - " + tarefa.nome);
                }
            }
            
            
            
        
            System.out.println("\n--- Lista de Tarefas por prioridades ---");
            for (tarefa tarefa : novatarefa) {
                if (tarefa != null) { 
                    if (tarefa.prioridade == Agenda.Prioridade.BAIXA) System.out.println("[BAIXA] " + tarefa.nome);
                    if (tarefa.prioridade == Agenda.Prioridade.MEDIA) System.out.println("[MEDIA] " + tarefa.nome);
                    if (tarefa.prioridade == Agenda.Prioridade.ELEVADA) System.out.println("[ELEVADA] " + tarefa.nome);
                }
            }
            
            System.out.println("Digite o nome da tarefa que deseja modificar:");
            String nomeMod = sc.nextLine();
            boolean encontrouMod = false;

            for (tarefa tarefa : novatarefa) {
                if (tarefa != null && tarefa.nome.equalsIgnoreCase(nomeMod)) { 
                    System.out.println("Tarefa encontrada: " + tarefa);
                    System.out.println("Digite o novo nome para esta tarefa:");
                    String novoNome = sc.nextLine();
                    tarefa.nome = novoNome; 
                    System.out.println("Tarefa modificada com sucesso!");
                    encontrouMod = true;
                    break; 
                }
            }

            if (!encontrouMod) {
                System.out.println("Tarefa não encontrada na sua agenda.");
            }

            System.out.println("Digite o nome da tarefa que deseja EXCLUIR:");
            String nomeExcluir = sc.nextLine();
            boolean encontrouExcluir = false;

            for (int j = 0; j < novatarefa.length; j++) {
                if (novatarefa[j] != null && novatarefa[j].nome.equalsIgnoreCase(nomeExcluir)) {
                    novatarefa[j] = null; 
                    System.out.println("Tarefa excluída com sucesso!");
                    encontrouExcluir = true;
                    break; 
                }
            }

            if (!encontrouExcluir) {
                System.out.println("Tarefa não encontrada para exclusão.");
            }

            System.out.println("\n--- Lista de Tarefas Actualizado por prioridades ---");
            for (tarefa tarefa : novatarefa) {
                if (tarefa != null) { 
                    if (tarefa.prioridade == Agenda.Prioridade.BAIXA) System.out.println("[BAIXA] " + tarefa.nome);
                    if (tarefa.prioridade == Agenda.Prioridade.MEDIA) System.out.println("[MEDIA] " + tarefa.nome);
                    if (tarefa.prioridade == Agenda.Prioridade.ELEVADA) System.out.println("[ELEVADA] " + tarefa.nome);
                }   
            }
        }

      
        // 2. ESTRUTURA PARA EVENTOS (MESMA ESTRUTURA REPLICADA EM BAIXO)
      
        System.out.println("\nQuantos eventos deseja salvar?");
        int e = sc.nextInt();
        sc.nextLine();
        
        envento[] novoenvento = new envento[e];
        
        if (e != 0) {
            for (int i = 0; i < novoenvento.length; i++) {
                System.out.println("Digite o nome do evento:");
                String n = sc.nextLine();
                System.out.println("Digite a data de inicio dd/MM/yyyy HH:mm");
                String now1 = sc.nextLine();
                LocalDateTime now = LocalDateTime.parse(now1, formatador);
                System.out.println("Digite a data de fim dd/MM/yyyy HH:mm");
                String won1 = sc.nextLine();
                LocalDateTime won = LocalDateTime.parse(won1, formatador);
                
                System.out.println("Digite a prioridade do evento (0)baixa,(1)media e (2)elevada:");
                int p = sc.nextInt();
                sc.nextLine();
                
                Agenda.Prioridade poprio = Agenda.Prioridade.values()[p];
                
                System.out.println("O evento ja foi realizado?. Se sim digite(S) se não digite(N)");
                String ans = sc.nextLine();
               
               
                envento newenvento = new envento("lazer",ans, n, now, won, poprio);
                novoenvento[i] = newenvento;
               
                
               
                System.out.println("Estado:" + newenvento.estado(ans));
                System.out.println(newenvento);
            }
        
            
            
            
            
            System.out.println("\n--- Lista de Eventos por prioridades ---");
            for (envento envento : novoenvento) {
                if (envento != null) { 
                    if (envento.prioridade == Agenda.Prioridade.BAIXA) System.out.println("[BAIXA] " + envento.nome);
                    if (envento.prioridade == Agenda.Prioridade.MEDIA) System.out.println("[MEDIA] " + envento.nome);
                    if (envento.prioridade == Agenda.Prioridade.ELEVADA) System.out.println("[ELEVADA] " + envento.nome);
                }
            }
            
            System.out.println("Digite o nome do evento que deseja modificar:");
            String nomeMod = sc.nextLine();
            boolean encontrouMod = false;

            for (envento envento : novoenvento) {
                if (envento != null && envento.nome.equalsIgnoreCase(nomeMod)) { 
                    System.out.println("Evento encontrado: " + envento);
                    System.out.println("Digite o novo nome para esta tarefa:");
                    String novoNome = sc.nextLine();
                    envento.nome = novoNome; 
                    System.out.println("Evento modificado com sucesso!");
                    encontrouMod = true;
                    break; 
                }
            }

            if (!encontrouMod) {
                System.out.println("Evento não encontrado na sua agenda.");
            }

            System.out.println("Digite o nome do evento que deseja EXCLUIR:");
            String nomeExcluir = sc.nextLine();
            boolean encontrouExcluir = false;

            for (int j = 0; j < novoenvento.length; j++) {
                if (novoenvento[j] != null && novoenvento[j].nome.equalsIgnoreCase(nomeExcluir)) {
                    novoenvento[j] = null; 
                    System.out.println("Evento excluído com sucesso!");
                    encontrouExcluir = true;
                    break; 
                }
            }

            if (!encontrouExcluir) {
                System.out.println("Evento não encontrado para exclusão.");
            }

            System.out.println("\n--- Lista de Eventos Actualizado por prioridades ---");
            for (envento envento : novoenvento) {
                if (envento != null) { 
                    if (envento.prioridade == Agenda.Prioridade.BAIXA) System.out.println("[BAIXA] " + envento.nome);
                    if (envento.prioridade == Agenda.Prioridade.MEDIA) System.out.println("[MEDIA] " + envento.nome);
                    if (envento.prioridade == Agenda.Prioridade.ELEVADA) System.out.println("[ELEVADA] " + envento.nome);
                }   
            }
        }
        
        
        
        
    }
    
}
