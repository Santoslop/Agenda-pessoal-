/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.agenda;

/**
 *
 * @author Armstrong
 */
import java.time.*;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
public class Agenda {
    protected enum Prioridade{
        BAIXA,MEDIA,ELEVADA;
    }
    protected String nome;
    protected LocalDateTime inicio;
    protected LocalDateTime fim;
    Prioridade prioridade;
   
   

    public Agenda(String nome,LocalDateTime inicio,LocalDateTime fim,Prioridade prioridade){
        this.nome=nome;
        this.inicio=inicio;
        this.fim=fim;
        this.prioridade=prioridade;
    }

    public String inicio(){
        LocalDateTime agora=LocalDateTime.now();
        LocalDateTime start=this.inicio;
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        if(agora.isBefore(start)){
            return start.format(formatador);
        }
        return "erro";
    }
    
    
     public String fim(){
        LocalDateTime agora=LocalDateTime.now();
        LocalDateTime end=this.fim;
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        if((this.inicio.isBefore(end))&&(agora.isBefore(end))){
            return end.format(formatador);
        }
        return "erro";
    }
    
    
    
    
    
    
    
    public Duration drc(){
        Duration periodo;
        if(this.inicio.isBefore(this.fim)){
            periodo=Duration.between(this.inicio,this.fim);
            return periodo;
        }
        return periodo=Duration.between(this.fim,this.inicio);
    }
    
    public String estado(String p){
        if(p.equals("S")){
            LocalDateTime ost=LocalDateTime.now();
            if(ost.isBefore(this.inicio.plusMinutes(2)))
            return "realizado";
        }else{
           LocalDateTime est=LocalDateTime.now();
        if(est.isAfter(this.fim))
        return "Não realizado";
    
        }
        LocalDateTime ist=LocalDateTime.now();
        if(ist.isAfter(this.inicio.plusMinutes(30))){
        return "Atrasado";}
           return "pendente";
    }
    public String Name(){
        return this.nome;
    }
    
    
    public Prioridade getprioridade(){
        if(this.prioridade==Prioridade.BAIXA){
        System.out.println("Prioridade baixa"+this.nome+"Data de inicio:"+this.inicio+"Data do fim:"+this.fim);
        
    }
        
        if(this.prioridade==Prioridade.MEDIA){
            
        System.out.println("Prioridade media"+this.nome+"Data de inicio:"+this.inicio+"Data do fim:"+this.fim);
            
        }
        if(this.prioridade==Prioridade.ELEVADA){
        System.out.println("Prioridade elevada"+this.nome+"Data de inicio:"+this.inicio+"Data do fim:"+this.fim);
            
        }
        return this.prioridade;
        
    }
    
      @Override
    public String toString() {
        return "Prioridade"+prioridade+
                "Tarefa:" + nome+ "  " + " Tempo de inicio:"+ inicio + "  " + "tempo de terminio:"+ fim +" "+" Duração: " + drc();
        
    }
    
    
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
    public static void main(String[] args) {
      
    }

    
}

