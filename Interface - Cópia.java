/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenda;

/**
 *
 * @author Armstrong
 */

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Calendar;

public class Interface extends JFrame {

   
    private ArrayList<Agenda> listaItens = new ArrayList<>();
    
    
    private JTree treeCategorias;
    private JList<Agenda> listTarefas;
    private DefaultListModel<Agenda> listModel;
    private JPanel panelCalendario;
    private JLabel lblNotificacao;

    public Interface() {
        super("Minha Agenda");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        
        inicializarDadosTeste();

       
        initToolBar();

        
        JSplitPane splitPrincipal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPrincipal.setDividerLocation(250);

       
        initTreeCategorias();
        JScrollPane scrollTree = new JScrollPane(treeCategorias);
        splitPrincipal.setLeftComponent(scrollTree);

       
        JSplitPane splitDireitoContudo = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitDireitoContudo.setDividerLocation(350);

       
        initCalendario();
        splitDireitoContudo.setTopComponent(panelCalendario);

        
       
        initListaTarefas();
        JScrollPane scrollLista = new JScrollPane(listTarefas);
        splitDireitoContudo.setBottomComponent(scrollLista);

        splitPrincipal.setRightComponent(splitDireitoContudo);
        add(splitPrincipal, BorderLayout.CENTER);

       
        lblNotificacao = new JLabel(" Lembrete!", SwingConstants.CENTER);
        lblNotificacao.setOpaque(true);
        lblNotificacao.setBackground(Color.BLACK);
        lblNotificacao.setForeground(Color.WHITE);
        lblNotificacao.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblNotificacao, BorderLayout.SOUTH);

        
        initVerificadorPrazos();
    }

    private void inicializarDadosTeste() {
        listaItens.add(new tarefa("Estudo", "N", "Estudar para Prova", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), Agenda.Prioridade.ELEVADA));
        listaItens.add(new envento("Lazer", "N", "Ir ao Cinema", LocalDateTime.now().plusMinutes(1), LocalDateTime.now().plusHours(3), Agenda.Prioridade.BAIXA));
        listaItens.add(new tarefa("Trabalho", "N", "Enviar Relatório", LocalDateTime.now().minusHours(2), LocalDateTime.now().minusHours(1), Agenda.Prioridade.MEDIA));
    }

   
    private void initToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton btnNovo = new JButton(" Adicionar");
        JButton btnTodos = new JButton(" Mostrar Tudo");
        JButton btnHoje = new JButton(" Hoje");
        JButton btnSemana = new JButton(" Esta Semana");
        JButton btnAtrasadas = new JButton("️ Atrasadas");
        JButton btnConcluidas = new JButton(" Concluídas");

       
        JButton btnPrioAlta = new JButton(" Alta");
        JButton btnPrioMedia = new JButton(" Média");
        JButton btnPrioBaixa = new JButton(" Baixa");

        btnNovo.addActionListener(e -> abrirDialogCriacao());
        btnTodos.addActionListener(e -> atualizar());
        btnHoje.addActionListener(e -> filtrarItens("Hoje"));
        btnSemana.addActionListener(e -> filtrarItens("Semana"));
        btnAtrasadas.addActionListener(e -> filtrarItens("Atrasadas"));
        btnConcluidas.addActionListener(e -> filtrarItens("Concluidas"));
        
        
        btnPrioAlta.addActionListener(e -> filtrarPorPrioridade(Agenda.Prioridade.ELEVADA));
        btnPrioMedia.addActionListener(e -> filtrarPorPrioridade(Agenda.Prioridade.MEDIA));
        btnPrioBaixa.addActionListener(e -> filtrarPorPrioridade(Agenda.Prioridade.BAIXA));

        toolBar.add(btnNovo);
        toolBar.add(btnTodos);
        toolBar.addSeparator();
        toolBar.add(new JLabel(" Filtros: "));
        toolBar.add(btnHoje);
        toolBar.add(btnSemana);
        toolBar.add(btnAtrasadas);
        toolBar.add(btnConcluidas);
        toolBar.addSeparator();
        toolBar.add(new JLabel(" Prioridades: "));
        toolBar.add(btnPrioAlta);
        toolBar.add(btnPrioMedia);
        toolBar.add(btnPrioBaixa);

        add(toolBar, BorderLayout.NORTH);
    }

    private void initTreeCategorias() {
        DefaultMutableTreeNode raiz = new DefaultMutableTreeNode("Categorias da Agenda");
        
        DefaultMutableTreeNode tarefasNode = new DefaultMutableTreeNode("Tarefas");
        tarefasNode.add(new DefaultMutableTreeNode("Estudo"));
        tarefasNode.add(new DefaultMutableTreeNode("Trabalho"));
        
        DefaultMutableTreeNode eventosNode = new DefaultMutableTreeNode("Eventos");
        eventosNode.add(new DefaultMutableTreeNode("Lazer"));
        eventosNode.add(new DefaultMutableTreeNode("Outros"));

        raiz.add(tarefasNode);
        raiz.add(eventosNode);

        treeCategorias = new JTree(new DefaultTreeModel(raiz));
    }

    private void initCalendario() {
        panelCalendario = new JPanel(new BorderLayout());
        JPanel gridDias = new JPanel(new GridLayout(0, 7, 2, 2));

        String[] diasSemana = {"Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sáb"};
        for (String dia : diasSemana) {
            JLabel lbl = new JLabel(dia, SwingConstants.CENTER);
            lbl.setFont(new Font("Arial", Font.BOLD, 12));
            lbl.setBackground(Color.LIGHT_GRAY);
            lbl.setOpaque(true);
            gridDias.add(lbl);
        }

        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        int primeiroDiaSemana = cal.get(Calendar.DAY_OF_WEEK);
        int maxDias = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        for (int i = 1; i < primeiroDiaSemana; i++) {
            gridDias.add(new JLabel(""));
        }

        for (int dia = 1; dia <= maxDias; dia++) {
            JButton btnDia = new JButton(String.valueOf(dia));
            btnDia.setBackground(Color.WHITE);
            btnDia.setFont(new Font("Arial", Font.PLAIN, 11));
            
            if (dia == Calendar.getInstance().get(Calendar.DAY_OF_MONTH)) {
                btnDia.setBackground(new Color(200, 230, 255));
            }
            gridDias.add(btnDia);
        }

        panelCalendario.add(new JLabel(" Calendário Mensal Atual", SwingConstants.CENTER), BorderLayout.NORTH);
        panelCalendario.add(gridDias, BorderLayout.CENTER);
    }

   
    private void initListaTarefas() {
        listModel = new DefaultListModel<>();
        atualizar();

        listTarefas = new JList<>(listModel);
        listTarefas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        listTarefas.setCellRenderer(new ListCellRenderer<Agenda>() {
            
            
          
            @Override
            public Component getListCellRendererComponent(JList<? extends Agenda> list, Agenda item, int index, boolean isSelected, boolean cellHasFocus) {
                JPanel cellPanel = new JPanel(new BorderLayout(10, 5));
                cellPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

                String tipo = (item instanceof tarefa) ? "[TAREFA]" : "[EVENTO]";
                JLabel lblTexto = new JLabel(tipo + " " + item.Name() + " | Início: " + item.inicio() + " | Duração: " + item.drc().toMinutes() + " min");
                
                String statusText = "Pendente";
                if(item instanceof tarefa) {
                    statusText = ((tarefa) item).estado();
                } else {
                    statusText = item.estado("N"); 
                }
                JLabel lblStatus = new JLabel(statusText.toUpperCase());
                lblStatus.setFont(new Font("Arial", Font.BOLD, 10));

                if (null == item.getprioridade()) {
                    cellPanel.setBackground(new Color(180, 255, 180));
                } else 
                switch (item.getprioridade()) {
                    case ELEVADA:
                        cellPanel.setBackground(new Color(255, 180, 180)); 
                        break;
                    case MEDIA:
                        cellPanel.setBackground(new Color(255, 255, 180)); 
                        break;
                    default:
                        cellPanel.setBackground(new Color(180, 255, 180)); 
                        break;
                }

                if (isSelected) {
                    cellPanel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
                }

                cellPanel.add(lblTexto, BorderLayout.CENTER);
                cellPanel.add(lblStatus, BorderLayout.EAST);
                return cellPanel;
            }
        });
    }

    
    
    
   
    private void abrirDialogCriacao() {
        JDialog dialog = new JDialog(this, "Criar Nova Tarefa / Evento", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(7, 2, 5, 5));
        dialog.setLocationRelativeTo(this);

        JTextField txtNome = new JTextField();
        JComboBox<String> cbTipo = new JComboBox<>(new String[]{"Tarefa", "Evento"});
        JTextField txtCategoria = new JTextField("Geral");
        
        JSpinner spinnerInicio = new JSpinner(new SpinnerDateModel());
        JSpinner spinnerFim = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorInicio = new JSpinner.DateEditor(spinnerInicio, "dd/MM/yyyy HH:mm");
        JSpinner.DateEditor editorFim = new JSpinner.DateEditor(spinnerFim, "dd/MM/yyyy HH:mm");
        spinnerInicio.setEditor(editorInicio);
        spinnerFim.setEditor(editorFim);

        JComboBox<Agenda.Prioridade> cbPrioridade = new JComboBox<>(Agenda.Prioridade.values());
        
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");

        dialog.add(new JLabel(" Tipo:")); dialog.add(cbTipo);
        dialog.add(new JLabel(" Nome:")); dialog.add(txtNome);
        dialog.add(new JLabel(" Categoria:")); dialog.add(txtCategoria);
        dialog.add(new JLabel(" Data Início:")); dialog.add(spinnerInicio);
        dialog.add(new JLabel(" Data Fim:")); dialog.add(spinnerFim);
        dialog.add(new JLabel(" Prioridade:")); dialog.add(cbPrioridade);
        dialog.add(btnSalvar); dialog.add(btnCancelar);

        
        
        btnSalvar.addActionListener(e -> {
            try {
                String nome = txtNome.getText();
                String cat = txtCategoria.getText();
                
                java.util.Date dataIniJava = (java.util.Date) spinnerInicio.getValue();
                java.util.Date dataFimJava = (java.util.Date) spinnerFim.getValue();
                
                LocalDateTime inicioLDT = LocalDateTime.ofInstant(dataIniJava.toInstant(), java.time.ZoneId.systemDefault());
                LocalDateTime fimLDT = LocalDateTime.ofInstant(dataFimJava.toInstant(), java.time.ZoneId.systemDefault());
                Agenda.Prioridade prio = (Agenda.Prioridade) cbPrioridade.getSelectedItem();

                if(cbTipo.getSelectedItem().equals("Tarefa")) {
                  listaItens.add(new tarefa(cat, "N", nome, inicioLDT, fimLDT, prio));
                  } else if(cbTipo.getSelectedItem().equals("Evento")) {
                   listaItens.add(new envento(cat, "N", nome, inicioLDT, fimLDT, prio));
                      } else {
    // Se o usuário escolher Lembrete, cria o objeto e ativa o Timer dele
                        Lembrete novoLembrete = new Lembrete(cat, nome, inicioLDT, fimLDT, prio);
                             listaItens.add(novoLembrete);
                           novoLembrete.Lembrete(); // <--- Ativa o temporizador de 5 minutos aqui!
                           }

                atualizar();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Item salvo com sucesso! Cor automática definida por prioridade.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Erro ao validar campos: " + ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    
    
    
    private void filtrarItens(String filtro) {
        listModel.clear();
        LocalDateTime agora = LocalDateTime.now();

        for (Agenda item : listaItens) {
            if (filtro.equals("Hoje") && item.inicio.toLocalDate().equals(agora.toLocalDate())) {
                listModel.addElement(item);
            } else if (filtro.equals("Semana") && item.inicio.isBefore(agora.plusDays(7))) {
                listModel.addElement(item);
            } else if (filtro.equals("Atrasadas")) {
                if (item instanceof tarefa && "Atrasado".equals(((tarefa) item).estado())) listModel.addElement(item);
            } else if (filtro.equals("Concluidas")) {
                if (item instanceof tarefa && "realizado".equals(((tarefa) item).estado())) listModel.addElement(item);
            }
        }
    }
    
    
    
    
    

    
    private void filtrarPorPrioridade(Agenda.Prioridade prioridadeAlvo) {
        listModel.clear();
        for (Agenda item : listaItens) {
            if (item.getprioridade() == prioridadeAlvo) {
                listModel.addElement(item);
            }
        }
    }

    private void atualizar() {
        listModel.clear();
        for (Agenda a : listaItens) {
            listModel.addElement(a);
        }
    }

    private void initVerificadorPrazos() {
        Timer timer = new Timer(5000, (ActionEvent e) -> {
            LocalDateTime agora = LocalDateTime.now();
            for (Agenda item : listaItens) {
                if (agora.isAfter(item.inicio.minusMinutes(5)) && agora.isBefore(item.inicio)) {
                    if (lblNotificacao.getBackground() == Color.DARK_GRAY) {
                        lblNotificacao.setBackground(Color.RED);
                        lblNotificacao.setText("  Lembrete: A '" + item.Name() + "' está prestes a iniciar!");
                    } else {
                        lblNotificacao.setBackground(Color.DARK_GRAY);
                    }
                    return; 
                }
            }
          
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Interface().setVisible(true);
        });
    }
}
