/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenda;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 *
 * @author Armstrong
 */
public class tarefa extends Agenda {
    private  String categoria;
    private String foiRealizada;
    
    
    public tarefa(String categoria,String foiRealizada,String nome,LocalDateTime inicio,LocalDateTime fim,Prioridade prioridade){
         super(nome,inicio,fim,prioridade);
         this.categoria=categoria;
         this.foiRealizada = "N";
         
    }
         
         public void setCategoria(String categoria){
            this.categoria=categoria;
         }
         public String getCategoria(){
             return this.categoria;
         
         }
         
         @Override
         public String inicio(){
        LocalDateTime agora=LocalDateTime.now();
        LocalDateTime hoje=this.inicio;
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        if(agora.isBefore(hoje)){
            return hoje.format(formatador);
        }
        return "erro";
    }
    
    @Override
     public String fim(){
        LocalDateTime agora=LocalDateTime.now();
        LocalDateTime end=this.fim;
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        if(this.inicio.isBefore(end)){
            return end.format(formatador);
        }
        return "erro";
    }
    
    
     
     public String estado() {
        if ("S".equals(this.foiRealizada)) {
            LocalDateTime ost = LocalDateTime.now();
            if (ost.isBefore(this.inicio.plusMinutes(2))) {
                return "realizado";
            }
        } else {
            LocalDateTime est = LocalDateTime.now();
            if (est.isAfter(this.fim)) {
                return "Não realizado";
            }
        }
        
        LocalDateTime ist = LocalDateTime.now();
        if (ist.isAfter(this.inicio.plusMinutes(30))) {
            return "Atrasado";
        }
        return "pendente";
    }

     
     @Override
    public String Name() {
        return this.nome;
    }
    
    
         
         
         
          @Override
          public Prioridade getprioridade(){
        if(this.prioridade==Prioridade.BAIXA){
        System.out.println("Prioridade baixa");
        
    }
        
        if(this.prioridade==Prioridade.MEDIA){
            
        System.out.println("Prioridade media");
            
        }
        if(this.prioridade==Prioridade.ELEVADA){
        System.out.println("Prioridade elevada");
            
        }
        return this.prioridade;
        
    }
          
          
          @Override
          public Duration drc(){
        Duration periodo;
        if(this.inicio.isBefore(this.fim)){
            periodo=Duration.between(this.inicio,this.fim);
            return periodo;
        }
        return periodo=Duration.between(this.fim,this.inicio);
    }
       
          
    
     @Override
    public String toString() {
        return "Categoria"+categoria+"  Prioridade"+prioridade+
                "Tarefa:" + nome+ "  " + " Tempo de inicio:"+ inicio + "  " + "tempo de terminio:"+ fim +" "+" Duração: " + drc();
        
   
    }
        
         
    
}
