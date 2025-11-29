/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projeto;

import com.lambdaworks.crypto.SCryptUtil;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.text.MaskFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.BorderFactory;
import javax.swing.JLabel;

/**
 *
 * @author diggs
 */
public class ParqueView extends javax.swing.JFrame {

    private int idCliente;
    private static List<Integer> listaEsperaSimulacao = new ArrayList<>();

    public class Feedback {

        private int idFeedback;
        private int idCliente1;
        private int idAtracao;
        private int rating;
        private String feedback;
        private String data;

        public Feedback(int idFeedback, int idCliente1, int idAtracao, int rating, String feedback, String data) {
            this.idFeedback = idFeedback;
            this.idCliente1 = idCliente1;
            this.idAtracao = idAtracao;
            this.rating = rating;
            this.feedback = feedback;
            this.data = data;
        }

        // Getters e Setters
        public int getIdFeedback() {
            return idFeedback;
        }

        public void setIdFeedback(int idFeedback) {
            this.idFeedback = idFeedback;
        }

        public int getIdCliente1() {
            return idCliente1;
        }

        public void setIdCliente1(int idCliente1) {
            this.idCliente1 = idCliente1;
        }

        public int getIdAtracao() {
            return idAtracao;
        }

        public void setIdAtracao(int idAtracao) {
            this.idAtracao = idAtracao;
        }

        public int getRating() {
            return rating;
        }

        public void setRating(int rating) {
            this.rating = rating;
        }

        public String getFeedback() {
            return feedback;
        }

        public void setFeedback(String feedback) {
            this.feedback = feedback;
        }

        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }

        @Override
        public String toString() {
            return "<html>ID Feedback: " + idFeedback + "<br>"
                    + "ID Cliente: " + idCliente1 + "<br>"
                    + "ID Atração: " + idAtracao + "<br>"
                    + "Rating: " + rating + "<br>"
                    + "Descrição: " + feedback + "<br>"
                    + "Data: " + data + "</html>";
        }
    }

    public class FilasAtracoes {

        private int idSenha;
        private int idCliente2;
        private int idAtracao;
        private String data;

        public FilasAtracoes(int idSenha, int idCliente2, int idAtracao, String data) {
            this.idSenha = idSenha;
            this.idCliente2 = idCliente2;
            this.idAtracao = idAtracao;
            this.data = data;
        }

        public int getIdSenha() {
            return idSenha;
        }

        public void setIdSenha(int idSenha) {
            this.idSenha = idSenha;
        }

        public int getIdCliente2() {
            return idCliente2;
        }

        public void setIdCliente2(int idCliente2) {
            this.idCliente2 = idCliente2;
        }

        public int getIdAtracao() {
            return idAtracao;
        }

        public void setIdAtracao(int idAtracao) {
            this.idAtracao = idAtracao;
        }

        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }
    }

    /**
     * Creates new form ParqueView
     */
    public ParqueView() {
        initComponents();

        jDialogLogin.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDialogLogin = new javax.swing.JDialog();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextFieldUsername = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jButtonLogin = new javax.swing.JButton();
        jDialogCriarConta = new javax.swing.JDialog();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jTextFieldUsernameCliente = new javax.swing.JTextField();
        jTextFieldNomeCliente = new javax.swing.JTextField();
        jPasswordFieldCliente = new javax.swing.JPasswordField();
        jTextFieldDataCliente = new javax.swing.JTextField();
        jTextFieldAlturaCliente = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jTextFieldNIFCliente = new javax.swing.JTextField();
        jLabelPreferencias = new javax.swing.JLabel();
        jCheckBoxPref1 = new javax.swing.JCheckBox();
        jCheckBoxPref2 = new javax.swing.JCheckBox();
        jCheckBoxPref3 = new javax.swing.JCheckBox();
        jCheckBoxPref4 = new javax.swing.JCheckBox();
        jButtonCriarConta = new javax.swing.JButton();
        jLabel32 = new javax.swing.JLabel();
        jRadioButtonMasculino = new javax.swing.JRadioButton();
        jRadioButtonFeminino = new javax.swing.JRadioButton();
        jDialogFuncionario = new javax.swing.JDialog();
        jLabel45 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuAtracao = new javax.swing.JMenu();
        jMenuItemCriar = new javax.swing.JMenuItem();
        jMenuItemEditar = new javax.swing.JMenuItem();
        jMenuFilas = new javax.swing.JMenu();
        jMenuItemConsultarReservas = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuFeedback = new javax.swing.JMenu();
        jMenuItemConsultar = new javax.swing.JMenuItem();
        jMenuAplicação = new javax.swing.JMenu();
        jMenuItemSair = new javax.swing.JMenuItem();
        jDialogRegistarFeedback = new javax.swing.JDialog();
        jPanel5 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jComboBoxFeedbackAtracao = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        jButtonRegistarFeedback = new javax.swing.JButton();
        jTextFieldFeedback = new javax.swing.JTextField();
        jTextFieldRating = new javax.swing.JTextField();
        jDialogRegistarAtracao = new javax.swing.JDialog();
        jPanel6 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jTextFieldNomeAtracao = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jRadioButtonMontanhaRussa = new javax.swing.JRadioButton();
        jRadioButtonCarrossel = new javax.swing.JRadioButton();
        jRadioButtonRodaGigante = new javax.swing.JRadioButton();
        jRadioButtonEspetaculo = new javax.swing.JRadioButton();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jFormattedTextFieldAbertura = new JFormattedTextField(createFormatter("##:##"));
        jTextFieldIdade = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jFormattedTextFieldEncerramento = new JFormattedTextField(createFormatter("##:##"));
        jLabel19 = new javax.swing.JLabel();
        jTextFieldLocalizacao = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jTextFieldTempoVolta = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jTextFieldDescricao = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jRadioButtonManutSim = new javax.swing.JRadioButton();
        jRadioButtonManutNao = new javax.swing.JRadioButton();
        jButtonCriarAtracao = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jTextFieldNumeroParticipantes = new javax.swing.JTextField();
        buttonGroupTipoAtracao = new javax.swing.ButtonGroup();
        buttonGroupManut = new javax.swing.ButtonGroup();
        jDialogEditarAtracao = new javax.swing.JDialog();
        jPanel7 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jTextFieldNomeAtracao1 = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jRadioButtonMontanhaRussa1 = new javax.swing.JRadioButton();
        jRadioButtonCarrossel1 = new javax.swing.JRadioButton();
        jRadioButtonRodaGigante1 = new javax.swing.JRadioButton();
        jRadioButtonEspetaculo1 = new javax.swing.JRadioButton();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jFormattedTextFieldAbertura1 = new JFormattedTextField(createFormatter("##:##"));
        jTextFieldIdade1 = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        jFormattedTextFieldEncerramento1 = new JFormattedTextField(createFormatter("##:##"));
        jLabel28 = new javax.swing.JLabel();
        jTextFieldLocalizacao1 = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        jTextFieldTempoVolta1 = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        jTextFieldDescricao1 = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        jRadioButtonManutSim1 = new javax.swing.JRadioButton();
        jRadioButtonManutNao1 = new javax.swing.JRadioButton();
        jButtonEditarAtracao = new javax.swing.JButton();
        jComboBoxEditarAtracao = new javax.swing.JComboBox<>();
        jLabel41 = new javax.swing.JLabel();
        jTextFieldNParticipantes1 = new javax.swing.JTextField();
        jButtonEliminarAtracao = new javax.swing.JButton();
        jDialogEditarPerfil = new javax.swing.JDialog();
        jPanel8 = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jTextFieldNomeCliente1 = new javax.swing.JTextField();
        jTextFieldDataCliente1 = new javax.swing.JTextField();
        jTextFieldAlturaCliente1 = new javax.swing.JTextField();
        jLabel39 = new javax.swing.JLabel();
        jTextFieldNIFCliente1 = new javax.swing.JTextField();
        jLabelPreferencias1 = new javax.swing.JLabel();
        jCheckBoxPref5 = new javax.swing.JCheckBox();
        jCheckBoxPref6 = new javax.swing.JCheckBox();
        jCheckBoxPref7 = new javax.swing.JCheckBox();
        jCheckBoxPref8 = new javax.swing.JCheckBox();
        jButtonEditarPerfil = new javax.swing.JButton();
        jLabel40 = new javax.swing.JLabel();
        jRadioButtonMasculino1 = new javax.swing.JRadioButton();
        jRadioButtonFeminino1 = new javax.swing.JRadioButton();
        jButtonEliminarPerfil = new javax.swing.JButton();
        buttonGroupSexo = new javax.swing.ButtonGroup();
        jDialogConsultarFeedback = new javax.swing.JDialog();
        jPanel4 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        jRadioButtonMostrarTodos = new javax.swing.JRadioButton();
        jRadioButtonAtracao = new javax.swing.JRadioButton();
        jRadioButtonCliente = new javax.swing.JRadioButton();
        jRadioButtonData = new javax.swing.JRadioButton();
        jComboBoxFiltrarFeedbackAtracao = new javax.swing.JComboBox<>();
        jComboBoxFiltrarFeedbackCliente = new javax.swing.JComboBox<>();
        jComboBoxFiltrarFeedbackData = new javax.swing.JComboBox<>();
        jButtonConsultarFeedback1 = new javax.swing.JButton();
        jDialogConsultarFilas = new javax.swing.JDialog();
        jPanel1 = new javax.swing.JPanel();
        jComboBoxConsultarFilas = new javax.swing.JComboBox<>();
        jButtonReservaAtracao = new javax.swing.JButton();
        buttonGroupFiltrarFeedback = new javax.swing.ButtonGroup();
        jDialogMostrarFeedback = new javax.swing.JDialog();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanelFeedback = new javax.swing.JPanel();
        jDialogConsultarReservas = new javax.swing.JDialog();
        jPanel9 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jRadioButtonReservasMostrarTodos = new javax.swing.JRadioButton();
        jRadioButtonReservasCliente = new javax.swing.JRadioButton();
        jRadioButtonReservasAtracao = new javax.swing.JRadioButton();
        jComboBoxReservasCliente = new javax.swing.JComboBox<>();
        jComboBoxReservasAtracao = new javax.swing.JComboBox<>();
        jButtonMostrarReservas = new javax.swing.JButton();
        buttonGroupReservas = new javax.swing.ButtonGroup();
        jDialogMostrarReservas = new javax.swing.JDialog();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanelReservas = new javax.swing.JPanel();
        jDialogGerirReservas = new javax.swing.JDialog();
        jPanel10 = new javax.swing.JPanel();
        jLabel42 = new javax.swing.JLabel();
        jComboBoxCancelarReserva = new javax.swing.JComboBox<>();
        jButtonCancelarReserva = new javax.swing.JButton();
        jDialogGestaoFilas = new javax.swing.JDialog();
        jPanel11 = new javax.swing.JPanel();
        jComboBoxFilasAtracoes = new javax.swing.JComboBox<>();
        jButtonIniciarFilas = new javax.swing.JButton();
        jLabel43 = new javax.swing.JLabel();
        jTextFieldClientesSimulados = new javax.swing.JTextField();
        jButtonSimularClientes = new javax.swing.JButton();
        jLabel44 = new javax.swing.JLabel();
        jMenuBarCliente = new javax.swing.JMenuBar();
        jMenuPerfil = new javax.swing.JMenu();
        jMenuItemEditarPerfil = new javax.swing.JMenuItem();
        jMenuFilasCliente = new javax.swing.JMenu();
        jMenuItemConsultarFilas = new javax.swing.JMenuItem();
        jMenuItemGerirFilas = new javax.swing.JMenuItem();
        jMenuFeedbackCliente = new javax.swing.JMenu();
        jMenuItemRegistarFeedback = new javax.swing.JMenuItem();
        jMenuApp = new javax.swing.JMenu();
        jMenuItemSair2 = new javax.swing.JMenuItem();

        jDialogLogin.setTitle("Login");
        jDialogLogin.setLocation(new java.awt.Point(400, 300));
        jDialogLogin.setSize(new java.awt.Dimension(400, 150));
        jDialogLogin.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                jDialogLoginWindowClosing(evt);
            }
        });

        jLabel1.setText("Login");

        jLabel2.setText("Username:");

        jLabel3.setText("Password:");

        jButtonLogin.setText("Login");
        jButtonLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLoginActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 77, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldUsername)
                            .addComponent(jPasswordField1, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(jButtonLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jButtonLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jDialogLoginLayout = new javax.swing.GroupLayout(jDialogLogin.getContentPane());
        jDialogLogin.getContentPane().setLayout(jDialogLoginLayout);
        jDialogLoginLayout.setHorizontalGroup(
            jDialogLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogLoginLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogLoginLayout.setVerticalGroup(
            jDialogLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jDialogLoginLayout.createSequentialGroup()
                .addGap(0, 8, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jDialogCriarConta.setModal(true);
        jDialogCriarConta.setSize(new java.awt.Dimension(400, 360));

        jLabel4.setText("Registar Cliente");

        jLabel5.setText("Username:");

        jLabel6.setText("Nome:");

        jLabel7.setText("Password:");

        jLabel8.setText("Data de Nascimento:");

        jLabel10.setText("Altura:");

        jLabel11.setText("NIF:");

        jTextFieldNIFCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldNIFClienteActionPerformed(evt);
            }
        });

        jLabelPreferencias.setText("Preferências:");

        jCheckBoxPref1.setText("Montanha-Russa");

        jCheckBoxPref2.setText("Espetáculos");

        jCheckBoxPref3.setText("Carrósseis");

        jCheckBoxPref4.setText("Rodas Gigantes");

        jButtonCriarConta.setText("Criar Conta");
        jButtonCriarConta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCriarContaActionPerformed(evt);
            }
        });

        jLabel32.setText("Sexo:");

        buttonGroupSexo.add(jRadioButtonMasculino);
        jRadioButtonMasculino.setText("Masculino");

        buttonGroupSexo.add(jRadioButtonFeminino);
        jRadioButtonFeminino.setText("Feminino");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel32)
                        .addGap(18, 18, 18)
                        .addComponent(jRadioButtonMasculino)
                        .addGap(18, 18, 18)
                        .addComponent(jRadioButtonFeminino)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jCheckBoxPref2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jCheckBoxPref4))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jCheckBoxPref1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jCheckBoxPref3)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                                .addComponent(jButtonCriarConta, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(20, 20, 20)
                                .addComponent(jTextFieldAlturaCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 319, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldDataCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldNIFCliente))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel6)
                                            .addComponent(jLabel7))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(jTextFieldNomeCliente)
                                            .addComponent(jTextFieldUsernameCliente)
                                            .addComponent(jPasswordFieldCliente, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 285, Short.MAX_VALUE)))
                                    .addComponent(jLabelPreferencias))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextFieldUsernameCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextFieldNomeCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jPasswordFieldCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jTextFieldDataCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(jTextFieldNIFCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel32)
                    .addComponent(jRadioButtonMasculino)
                    .addComponent(jRadioButtonFeminino))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jTextFieldAlturaCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(jLabelPreferencias)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jCheckBoxPref1)
                            .addComponent(jCheckBoxPref3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jCheckBoxPref2)
                            .addComponent(jCheckBoxPref4)))
                    .addComponent(jButtonCriarConta, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jDialogCriarContaLayout = new javax.swing.GroupLayout(jDialogCriarConta.getContentPane());
        jDialogCriarConta.getContentPane().setLayout(jDialogCriarContaLayout);
        jDialogCriarContaLayout.setHorizontalGroup(
            jDialogCriarContaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogCriarContaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogCriarContaLayout.setVerticalGroup(
            jDialogCriarContaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogCriarContaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogFuncionario.setTitle("App Funcionário");
        jDialogFuncionario.setSize(new java.awt.Dimension(400, 300));

        jLabel45.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/feira_marco.jpeg"))); // NOI18N

        jMenuAtracao.setText("Atração");

        jMenuItemCriar.setText("Registar");
        jMenuItemCriar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemCriarActionPerformed(evt);
            }
        });
        jMenuAtracao.add(jMenuItemCriar);

        jMenuItemEditar.setText("Editar");
        jMenuItemEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemEditarActionPerformed(evt);
            }
        });
        jMenuAtracao.add(jMenuItemEditar);

        jMenuBar1.add(jMenuAtracao);

        jMenuFilas.setText("Filas");

        jMenuItemConsultarReservas.setText("Consultar Reservas");
        jMenuItemConsultarReservas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemConsultarReservasActionPerformed(evt);
            }
        });
        jMenuFilas.add(jMenuItemConsultarReservas);

        jMenuItem1.setText("Gerir Filas");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenuFilas.add(jMenuItem1);

        jMenuBar1.add(jMenuFilas);

        jMenuFeedback.setText("Feedback");

        jMenuItemConsultar.setText("Consultar");
        jMenuItemConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemConsultarActionPerformed(evt);
            }
        });
        jMenuFeedback.add(jMenuItemConsultar);

        jMenuBar1.add(jMenuFeedback);

        jMenuAplicação.setText("Aplicação");

        jMenuItemSair.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.META_DOWN_MASK));
        jMenuItemSair.setText("Sair");
        jMenuItemSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemSairActionPerformed(evt);
            }
        });
        jMenuAplicação.add(jMenuItemSair);

        jMenuBar1.add(jMenuAplicação);

        jDialogFuncionario.setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout jDialogFuncionarioLayout = new javax.swing.GroupLayout(jDialogFuncionario.getContentPane());
        jDialogFuncionario.getContentPane().setLayout(jDialogFuncionarioLayout);
        jDialogFuncionarioLayout.setHorizontalGroup(
            jDialogFuncionarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jDialogFuncionarioLayout.setVerticalGroup(
            jDialogFuncionarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jDialogRegistarFeedback.setSize(new java.awt.Dimension(400, 300));

        jLabel9.setText(" Nome da Atração:");
        jLabel9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        jComboBoxFeedbackAtracao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxFeedbackAtracao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxFeedbackAtracaoActionPerformed(evt);
            }
        });

        jLabel13.setText("     Rating (0/10):");
        jLabel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        jButtonRegistarFeedback.setText("Registar Feedback");
        jButtonRegistarFeedback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRegistarFeedbackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldFeedback)
                    .addComponent(jButtonRegistarFeedback, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBoxFeedbackAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextFieldRating)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBoxFeedbackAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jTextFieldRating))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextFieldFeedback, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonRegistarFeedback, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout jDialogRegistarFeedbackLayout = new javax.swing.GroupLayout(jDialogRegistarFeedback.getContentPane());
        jDialogRegistarFeedback.getContentPane().setLayout(jDialogRegistarFeedbackLayout);
        jDialogRegistarFeedbackLayout.setHorizontalGroup(
            jDialogRegistarFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogRegistarFeedbackLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogRegistarFeedbackLayout.setVerticalGroup(
            jDialogRegistarFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogRegistarFeedbackLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogRegistarAtracao.setTitle("Registar Atração");
        jDialogRegistarAtracao.setSize(new java.awt.Dimension(412, 464));

        jPanel6.setPreferredSize(new java.awt.Dimension(400, 300));

        jLabel14.setText("Nome da Atração:");

        jLabel15.setText("Tipo de Atração:");

        buttonGroupTipoAtracao.add(jRadioButtonMontanhaRussa);
        jRadioButtonMontanhaRussa.setText("Montanha Russa");

        buttonGroupTipoAtracao.add(jRadioButtonCarrossel);
        jRadioButtonCarrossel.setText("Carrossel");

        buttonGroupTipoAtracao.add(jRadioButtonRodaGigante);
        jRadioButtonRodaGigante.setText("Roda Gigante");

        buttonGroupTipoAtracao.add(jRadioButtonEspetaculo);
        jRadioButtonEspetaculo.setText("Espetáculo");

        jLabel16.setText("Idade Minima:");

        jLabel17.setText("Horario Abertura:");

        jFormattedTextFieldAbertura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jFormattedTextFieldAberturaActionPerformed(evt);
            }
        });

        jLabel18.setText("Horario Encerramento:");

        jLabel19.setText("Localização:");

        jLabel20.setText("Tempo por volta (s):");

        jLabel21.setText("Descrição:");

        jLabel22.setText("Manutenção:");

        buttonGroupManut.add(jRadioButtonManutSim);
        jRadioButtonManutSim.setText("Sim");

        buttonGroupManut.add(jRadioButtonManutNao);
        jRadioButtonManutNao.setText("Não");

        jButtonCriarAtracao.setText("Criar Atração");
        jButtonCriarAtracao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCriarAtracaoActionPerformed(evt);
            }
        });

        jLabel12.setText("Numero de Participantes:");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel22)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jRadioButtonManutSim)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButtonManutNao)
                .addGap(0, 193, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextFieldDescricao))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jRadioButtonMontanhaRussa)
                    .addComponent(jRadioButtonCarrossel))
                .addGap(27, 27, 27)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jRadioButtonRodaGigante)
                    .addComponent(jRadioButtonEspetaculo))
                .addContainerGap(111, Short.MAX_VALUE))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jButtonCriarAtracao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15)
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(jLabel14)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextFieldNomeAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldIdade, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel19)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldLocalizacao, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel20)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldTempoVolta))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel17)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jFormattedTextFieldAbertura, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jFormattedTextFieldEncerramento, javax.swing.GroupLayout.DEFAULT_SIZE, 69, Short.MAX_VALUE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel21)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldNumeroParticipantes)))))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldNomeAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16)
                    .addComponent(jTextFieldIdade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonMontanhaRussa)
                    .addComponent(jRadioButtonRodaGigante))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonCarrossel)
                    .addComponent(jRadioButtonEspetaculo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jTextFieldNumeroParticipantes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(jFormattedTextFieldAbertura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18)
                    .addComponent(jFormattedTextFieldEncerramento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(jTextFieldLocalizacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20)
                    .addComponent(jTextFieldTempoVolta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(jRadioButtonManutSim)
                    .addComponent(jRadioButtonManutNao))
                .addGap(18, 18, 18)
                .addComponent(jButtonCriarAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jDialogRegistarAtracaoLayout = new javax.swing.GroupLayout(jDialogRegistarAtracao.getContentPane());
        jDialogRegistarAtracao.getContentPane().setLayout(jDialogRegistarAtracaoLayout);
        jDialogRegistarAtracaoLayout.setHorizontalGroup(
            jDialogRegistarAtracaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogRegistarAtracaoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogRegistarAtracaoLayout.setVerticalGroup(
            jDialogRegistarAtracaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogRegistarAtracaoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, 452, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogEditarAtracao.setSize(new java.awt.Dimension(407, 468));

        jPanel7.setPreferredSize(new java.awt.Dimension(400, 300));

        jLabel23.setText("Nome da Atração:");

        jLabel24.setText("Tipo de Atração:");

        buttonGroupTipoAtracao.add(jRadioButtonMontanhaRussa1);
        jRadioButtonMontanhaRussa1.setText("Montanha Russa");

        buttonGroupTipoAtracao.add(jRadioButtonCarrossel1);
        jRadioButtonCarrossel1.setText("Carrossel");

        buttonGroupTipoAtracao.add(jRadioButtonRodaGigante1);
        jRadioButtonRodaGigante1.setText("Roda Gigante");

        buttonGroupTipoAtracao.add(jRadioButtonEspetaculo1);
        jRadioButtonEspetaculo1.setText("Espetáculo");

        jLabel25.setText("Idade Minima:");

        jLabel26.setText("Horario Abertura:");

        jLabel27.setText("Horario Encerramento:");

        jLabel28.setText("Localização:");

        jLabel29.setText("Tempo por volta (s):");

        jLabel30.setText("Descrição:");

        jLabel31.setText("Manutenção:");

        buttonGroupManut.add(jRadioButtonManutSim1);
        jRadioButtonManutSim1.setText("Sim");

        buttonGroupManut.add(jRadioButtonManutNao1);
        jRadioButtonManutNao1.setText("Não");

        jButtonEditarAtracao.setText("Editar Atração");
        jButtonEditarAtracao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEditarAtracaoActionPerformed(evt);
            }
        });

        jComboBoxEditarAtracao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel41.setText("Numero de Participantes:");

        jButtonEliminarAtracao.setText("Eliminar Atração");
        jButtonEliminarAtracao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEliminarAtracaoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jComboBoxEditarAtracao, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldDescricao1)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addComponent(jLabel26)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jFormattedTextFieldAbertura1, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGap(20, 20, 20)
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jRadioButtonCarrossel1)
                                            .addComponent(jRadioButtonMontanhaRussa1))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addComponent(jLabel27)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jFormattedTextFieldEncerramento1))
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jRadioButtonRodaGigante1)
                                            .addComponent(jRadioButtonEspetaculo1))
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel23)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldNomeAtracao1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel25)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldIdade1, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel28)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldLocalizacao1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel29)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldTempoVolta1))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel24)
                                    .addComponent(jLabel30))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel41)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldNParticipantes1))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel31)
                                .addGap(18, 18, 18)
                                .addComponent(jRadioButtonManutSim1)
                                .addGap(24, 24, 24)
                                .addComponent(jRadioButtonManutNao1)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jButtonEditarAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButtonEliminarAtracao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBoxEditarAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextFieldNomeAtracao1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel25)
                        .addComponent(jTextFieldIdade1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel41)
                    .addComponent(jTextFieldNParticipantes1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonMontanhaRussa1)
                    .addComponent(jRadioButtonRodaGigante1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonCarrossel1)
                    .addComponent(jRadioButtonEspetaculo1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26)
                    .addComponent(jFormattedTextFieldAbertura1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel27)
                    .addComponent(jFormattedTextFieldEncerramento1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28)
                    .addComponent(jTextFieldLocalizacao1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29)
                    .addComponent(jTextFieldTempoVolta1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel30)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldDescricao1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31)
                    .addComponent(jRadioButtonManutSim1)
                    .addComponent(jRadioButtonManutNao1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButtonEliminarAtracao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonEditarAtracao, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jDialogEditarAtracaoLayout = new javax.swing.GroupLayout(jDialogEditarAtracao.getContentPane());
        jDialogEditarAtracao.getContentPane().setLayout(jDialogEditarAtracaoLayout);
        jDialogEditarAtracaoLayout.setHorizontalGroup(
            jDialogEditarAtracaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogEditarAtracaoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, 395, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogEditarAtracaoLayout.setVerticalGroup(
            jDialogEditarAtracaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogEditarAtracaoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, 456, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogEditarPerfil.setTitle("Editar Perfil de Cliente");
        jDialogEditarPerfil.setSize(new java.awt.Dimension(413, 352));

        jPanel8.setPreferredSize(new java.awt.Dimension(401, 340));

        jLabel33.setText("Editar Perfil de Cliente:");

        jLabel35.setText("Nome:");

        jLabel37.setText("Data de Nascimento:");

        jLabel38.setText("Altura:");

        jLabel39.setText("NIF:");

        jTextFieldNIFCliente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldNIFCliente1ActionPerformed(evt);
            }
        });

        jLabelPreferencias1.setText("Preferências:");

        jCheckBoxPref5.setText("Montanha-Russa");

        jCheckBoxPref6.setText("Espetáculos");

        jCheckBoxPref7.setText("Carrósseis");

        jCheckBoxPref8.setText("Rodas Gigantes");

        jButtonEditarPerfil.setText("Editar Perfil");
        jButtonEditarPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEditarPerfilActionPerformed(evt);
            }
        });

        jLabel40.setText("Sexo:");

        buttonGroupSexo.add(jRadioButtonMasculino1);
        jRadioButtonMasculino1.setText("Masculino");

        buttonGroupSexo.add(jRadioButtonFeminino1);
        jRadioButtonFeminino1.setText("Feminino");

        jButtonEliminarPerfil.setText("Eliminar Perfil");
        jButtonEliminarPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEliminarPerfilActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel37)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldDataCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel39)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                                .addComponent(jTextFieldNIFCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addGap(24, 24, 24)
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jCheckBoxPref5)
                                            .addComponent(jCheckBoxPref6))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jCheckBoxPref8)
                                            .addComponent(jCheckBoxPref7)))
                                    .addComponent(jLabel33))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel35)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldNomeCliente1)))
                        .addContainerGap())
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel40)
                                .addGap(18, 18, 18)
                                .addComponent(jRadioButtonMasculino1)
                                .addGap(18, 18, 18)
                                .addComponent(jRadioButtonFeminino1))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel38)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldAlturaCliente1)))
                        .addGap(8, 8, 8))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabelPreferencias1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jButtonEditarPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(14, 14, 14)
                        .addComponent(jButtonEliminarPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel33)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel35)
                    .addComponent(jTextFieldNomeCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel37)
                    .addComponent(jTextFieldDataCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel39)
                    .addComponent(jTextFieldNIFCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel40)
                    .addComponent(jRadioButtonMasculino1)
                    .addComponent(jRadioButtonFeminino1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel38)
                    .addComponent(jTextFieldAlturaCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelPreferencias1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBoxPref5)
                    .addComponent(jCheckBoxPref7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBoxPref6)
                    .addComponent(jCheckBoxPref8))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButtonEliminarPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
                    .addComponent(jButtonEditarPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jDialogEditarPerfilLayout = new javax.swing.GroupLayout(jDialogEditarPerfil.getContentPane());
        jDialogEditarPerfil.getContentPane().setLayout(jDialogEditarPerfilLayout);
        jDialogEditarPerfilLayout.setHorizontalGroup(
            jDialogEditarPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogEditarPerfilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogEditarPerfilLayout.setVerticalGroup(
            jDialogEditarPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogEditarPerfilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jDialogConsultarFeedback.setTitle("Consultar Feedback");
        jDialogConsultarFeedback.setSize(new java.awt.Dimension(300, 245));

        jLabel34.setText("Filtrar por:");

        buttonGroupFiltrarFeedback.add(jRadioButtonMostrarTodos);
        jRadioButtonMostrarTodos.setText("Mostrar todos");

        buttonGroupFiltrarFeedback.add(jRadioButtonAtracao);
        jRadioButtonAtracao.setText("Atração");

        buttonGroupFiltrarFeedback.add(jRadioButtonCliente);
        jRadioButtonCliente.setText("Cliente");

        buttonGroupFiltrarFeedback.add(jRadioButtonData);
        jRadioButtonData.setText("Data");

        jComboBoxFiltrarFeedbackAtracao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBoxFiltrarFeedbackCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBoxFiltrarFeedbackData.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButtonConsultarFeedback1.setText("Consultar Feedback");
        jButtonConsultarFeedback1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonConsultarFeedback1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jRadioButtonCliente)
                                    .addComponent(jRadioButtonAtracao)
                                    .addComponent(jRadioButtonData))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBoxFiltrarFeedbackAtracao, 0, 185, Short.MAX_VALUE)
                                    .addComponent(jComboBoxFiltrarFeedbackCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jComboBoxFiltrarFeedbackData, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jRadioButtonMostrarTodos)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel34)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jButtonConsultarFeedback1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel34)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jRadioButtonMostrarTodos)
                .addGap(11, 11, 11)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonAtracao)
                    .addComponent(jComboBoxFiltrarFeedbackAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonCliente)
                    .addComponent(jComboBoxFiltrarFeedbackCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonData)
                    .addComponent(jComboBoxFiltrarFeedbackData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonConsultarFeedback1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jDialogConsultarFeedbackLayout = new javax.swing.GroupLayout(jDialogConsultarFeedback.getContentPane());
        jDialogConsultarFeedback.getContentPane().setLayout(jDialogConsultarFeedbackLayout);
        jDialogConsultarFeedbackLayout.setHorizontalGroup(
            jDialogConsultarFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogConsultarFeedbackLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogConsultarFeedbackLayout.setVerticalGroup(
            jDialogConsultarFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogConsultarFeedbackLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogConsultarFilas.setTitle("Consultar Filas");
        jDialogConsultarFilas.setPreferredSize(new java.awt.Dimension(413, 109));
        jDialogConsultarFilas.setSize(new java.awt.Dimension(413, 120));

        jComboBoxConsultarFilas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButtonReservaAtracao.setText("Reservar Atração");
        jButtonReservaAtracao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonReservaAtracaoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBoxConsultarFilas, 0, 389, Short.MAX_VALUE)
                    .addComponent(jButtonReservaAtracao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBoxConsultarFilas, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonReservaAtracao, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jDialogConsultarFilasLayout = new javax.swing.GroupLayout(jDialogConsultarFilas.getContentPane());
        jDialogConsultarFilas.getContentPane().setLayout(jDialogConsultarFilasLayout);
        jDialogConsultarFilasLayout.setHorizontalGroup(
            jDialogConsultarFilasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogConsultarFilasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogConsultarFilasLayout.setVerticalGroup(
            jDialogConsultarFilasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogConsultarFilasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogMostrarFeedback.setTitle("Feedbacks");
        jDialogMostrarFeedback.setSize(new java.awt.Dimension(400, 800));

        javax.swing.GroupLayout jPanelFeedbackLayout = new javax.swing.GroupLayout(jPanelFeedback);
        jPanelFeedback.setLayout(jPanelFeedbackLayout);
        jPanelFeedbackLayout.setHorizontalGroup(
            jPanelFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 386, Short.MAX_VALUE)
        );
        jPanelFeedbackLayout.setVerticalGroup(
            jPanelFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 486, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(jPanelFeedback);

        javax.swing.GroupLayout jDialogMostrarFeedbackLayout = new javax.swing.GroupLayout(jDialogMostrarFeedback.getContentPane());
        jDialogMostrarFeedback.getContentPane().setLayout(jDialogMostrarFeedbackLayout);
        jDialogMostrarFeedbackLayout.setHorizontalGroup(
            jDialogMostrarFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogMostrarFeedbackLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jDialogMostrarFeedbackLayout.setVerticalGroup(
            jDialogMostrarFeedbackLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogMostrarFeedbackLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );

        jDialogConsultarReservas.setTitle("Consultar Reservas");
        jDialogConsultarReservas.setSize(new java.awt.Dimension(300, 220));

        jLabel36.setText("Selecione que filas deseja consultar:");

        buttonGroupReservas.add(jRadioButtonReservasMostrarTodos);
        jRadioButtonReservasMostrarTodos.setText("Mostrar Todos");

        buttonGroupReservas.add(jRadioButtonReservasCliente);
        jRadioButtonReservasCliente.setText("Por Cliente");

        buttonGroupReservas.add(jRadioButtonReservasAtracao);
        jRadioButtonReservasAtracao.setText("Por Atração");

        jComboBoxReservasCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBoxReservasAtracao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxReservasAtracao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxReservasAtracaoActionPerformed(evt);
            }
        });

        jButtonMostrarReservas.setText("Mostrar Reservas");
        jButtonMostrarReservas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonMostrarReservasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButtonMostrarReservas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel9Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel36)
                        .addGap(0, 162, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel9Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(jRadioButtonReservasMostrarTodos)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jRadioButtonReservasAtracao)
                                    .addComponent(jRadioButtonReservasCliente))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBoxReservasCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jComboBoxReservasAtracao, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel36)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButtonReservasMostrarTodos)
                .addGap(13, 13, 13)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButtonReservasCliente)
                    .addComponent(jComboBoxReservasCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxReservasAtracao, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jRadioButtonReservasAtracao))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonMostrarReservas, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jDialogConsultarReservasLayout = new javax.swing.GroupLayout(jDialogConsultarReservas.getContentPane());
        jDialogConsultarReservas.getContentPane().setLayout(jDialogConsultarReservasLayout);
        jDialogConsultarReservasLayout.setHorizontalGroup(
            jDialogConsultarReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogConsultarReservasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogConsultarReservasLayout.setVerticalGroup(
            jDialogConsultarReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogConsultarReservasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogMostrarReservas.setSize(new java.awt.Dimension(400, 500));

        javax.swing.GroupLayout jPanelReservasLayout = new javax.swing.GroupLayout(jPanelReservas);
        jPanelReservas.setLayout(jPanelReservasLayout);
        jPanelReservasLayout.setHorizontalGroup(
            jPanelReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 386, Short.MAX_VALUE)
        );
        jPanelReservasLayout.setVerticalGroup(
            jPanelReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 486, Short.MAX_VALUE)
        );

        jScrollPane2.setViewportView(jPanelReservas);

        javax.swing.GroupLayout jDialogMostrarReservasLayout = new javax.swing.GroupLayout(jDialogMostrarReservas.getContentPane());
        jDialogMostrarReservas.getContentPane().setLayout(jDialogMostrarReservasLayout);
        jDialogMostrarReservasLayout.setHorizontalGroup(
            jDialogMostrarReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogMostrarReservasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        jDialogMostrarReservasLayout.setVerticalGroup(
            jDialogMostrarReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogMostrarReservasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );

        jDialogGerirReservas.setTitle("Gerir Reservas");
        jDialogGerirReservas.setSize(new java.awt.Dimension(400, 180));

        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder("Escolher atrações para cancelar reserva:"));

        jLabel42.setText("Atração:");

        jComboBoxCancelarReserva.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxCancelarReserva.setPreferredSize(new java.awt.Dimension(400, 150));
        jComboBoxCancelarReserva.setSize(new java.awt.Dimension(400, 150));

        jButtonCancelarReserva.setText("Cancelar Reserva");
        jButtonCancelarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCancelarReservaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButtonCancelarReserva, javax.swing.GroupLayout.DEFAULT_SIZE, 316, Short.MAX_VALUE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel42)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBoxCancelarReserva, 0, 1, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxCancelarReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonCancelarReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jDialogGerirReservasLayout = new javax.swing.GroupLayout(jDialogGerirReservas.getContentPane());
        jDialogGerirReservas.getContentPane().setLayout(jDialogGerirReservasLayout);
        jDialogGerirReservasLayout.setHorizontalGroup(
            jDialogGerirReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogGerirReservasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogGerirReservasLayout.setVerticalGroup(
            jDialogGerirReservasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogGerirReservasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jDialogGestaoFilas.setSize(new java.awt.Dimension(430, 210));

        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder("Gestão das Filas das Atrações"));

        jComboBoxFilasAtracoes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButtonIniciarFilas.setText("Iniciar Filas (Tem de dar uma volta de segurança para testar)");
        jButtonIniciarFilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonIniciarFilasActionPerformed(evt);
            }
        });

        jLabel43.setText("Nº Clientes a Simular:");

        jTextFieldClientesSimulados.setSize(new java.awt.Dimension(412, 176));

        jButtonSimularClientes.setText("Simular Clientes");
        jButtonSimularClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSimularClientesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBoxFilasAtracoes, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonIniciarFilas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel43)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextFieldClientesSimulados)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonSimularClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBoxFilasAtracoes, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonIniciarFilas, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldClientesSimulados, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel43, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonSimularClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jDialogGestaoFilasLayout = new javax.swing.GroupLayout(jDialogGestaoFilas.getContentPane());
        jDialogGestaoFilas.getContentPane().setLayout(jDialogGestaoFilasLayout);
        jDialogGestaoFilasLayout.setHorizontalGroup(
            jDialogGestaoFilasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogGestaoFilasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jDialogGestaoFilasLayout.setVerticalGroup(
            jDialogGestaoFilasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialogGestaoFilasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aplicação Cliente");

        jLabel44.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/feira_marco.jpeg"))); // NOI18N

        jMenuPerfil.setText("Perfil de Cliente");

        jMenuItemEditarPerfil.setText("Editar");
        jMenuItemEditarPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemEditarPerfilActionPerformed(evt);
            }
        });
        jMenuPerfil.add(jMenuItemEditarPerfil);

        jMenuBarCliente.add(jMenuPerfil);

        jMenuFilasCliente.setText("Filas");

        jMenuItemConsultarFilas.setText("Consultar");
        jMenuItemConsultarFilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemConsultarFilasActionPerformed(evt);
            }
        });
        jMenuFilasCliente.add(jMenuItemConsultarFilas);

        jMenuItemGerirFilas.setText("Gerir");
        jMenuItemGerirFilas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemGerirFilasActionPerformed(evt);
            }
        });
        jMenuFilasCliente.add(jMenuItemGerirFilas);

        jMenuBarCliente.add(jMenuFilasCliente);

        jMenuFeedbackCliente.setText("Feedback");

        jMenuItemRegistarFeedback.setText("Registar");
        jMenuItemRegistarFeedback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemRegistarFeedbackActionPerformed(evt);
            }
        });
        jMenuFeedbackCliente.add(jMenuItemRegistarFeedback);

        jMenuBarCliente.add(jMenuFeedbackCliente);

        jMenuApp.setText("Aplicação");

        jMenuItemSair2.setText("Sair");
        jMenuItemSair2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemSair2ActionPerformed(evt);
            }
        });
        jMenuApp.add(jMenuItemSair2);

        jMenuBarCliente.add(jMenuApp);

        setJMenuBar(jMenuBarCliente);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel44, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel44, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldNIFClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNIFClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldNIFClienteActionPerformed

    private void jButtonLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLoginActionPerformed
        String username = jTextFieldUsername.getText();
        char[] passWord = jPasswordField1.getPassword();
        String pwd = String.copyValueOf(passWord);

        if (verificaUsername(username)) {
            idCliente = validaLogin(username, pwd);
            if (idCliente != -1) {
                JOptionPane.showMessageDialog(null, "O seu Login é correto", "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                jDialogLogin.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null, "Login incorreto!", "Login incorreto!",
                        JOptionPane.ERROR_MESSAGE);
                this.dispose();
            }
        } else {
            int resposta = JOptionPane.showConfirmDialog(this, "Cliente NÃO Existe. Deseja criar ?", "Criar Novo Cliente", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            switch (resposta) {
                case JOptionPane.NO_OPTION:
                    break;
                case JOptionPane.YES_OPTION:
                    jDialogCriarConta.setVisible(true);
                    break;
                case JOptionPane.CLOSED_OPTION:
                    break;
                default:
                    break;

            }
        }
    }//GEN-LAST:event_jButtonLoginActionPerformed

    private void jButtonCriarContaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCriarContaActionPerformed
        String nome = jTextFieldNomeCliente.getText();
        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no nome!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String username = jTextFieldUsernameCliente.getText();
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no username!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        char[] pass = jPasswordFieldCliente.getPassword();
        if (pass.length == 0) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na Password!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String data = jTextFieldDataCliente.getText();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na data de nascimento!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String nif = jTextFieldNIFCliente.getText();
        if (nif.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no NIF!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        jRadioButtonMasculino.setSelected(true);
        String masculino = "0";
        if (jRadioButtonMasculino.isSelected()) {
            masculino = "1";
        }
        String altura = jTextFieldAlturaCliente.getText();
        if (altura.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na altura!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        if (!altura.matches("\\d+(\\.\\d+)?")) {
            // A string contém apenas números ou números com ponto decimal
            JOptionPane.showMessageDialog(this,
                    "A altura deve ser composta apenas por números!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String montRussa = "0";
        if (jCheckBoxPref1.isSelected()) {
            montRussa = "1";
        }
        String espet = "0";
        if (jCheckBoxPref2.isSelected()) {
            espet = "1";
        }
        String carross = "0";
        if (jCheckBoxPref3.isSelected()) {
            carross = "1";
        }
        String roda = "0";
        if (jCheckBoxPref4.isSelected()) {
            roda = "1";
        }
        String func = "0";
        String eliminado = "0";
        String pwd = codifica(String.copyValueOf(pass));
        if (verificaUsername(username)) {
            JOptionPane.showMessageDialog(null, "Username já existe!", "Username já existe!",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            jDialogCriarConta.setVisible(false);
        } else {
            if (validaNIF(nif)) {
                gravarDadosCliente(nome, username, pwd, data, masculino, altura, nif, montRussa, espet, carross, roda, func, eliminado);
                jDialogCriarConta.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this,
                        "O NIF que introduziu está incorreto",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
                this.dispose();
            }
        }
    }//GEN-LAST:event_jButtonCriarContaActionPerformed

    private void jMenuItemCriarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCriarActionPerformed
        jDialogRegistarAtracao.setVisible(true);
    }//GEN-LAST:event_jMenuItemCriarActionPerformed

    private void jMenuItemEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEditarActionPerformed
        jDialogEditarAtracao.setVisible(true);
        this.lerBDComboAtracao();
    }//GEN-LAST:event_jMenuItemEditarActionPerformed

    private void jMenuItemSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemSairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jMenuItemSairActionPerformed

    private void jComboBoxFeedbackAtracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxFeedbackAtracaoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxFeedbackAtracaoActionPerformed

    private void jMenuItemEditarPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEditarPerfilActionPerformed
        jDialogEditarPerfil.setVisible(true);
    }//GEN-LAST:event_jMenuItemEditarPerfilActionPerformed

    private void jMenuItemSair2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemSair2ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jMenuItemSair2ActionPerformed

    private void jMenuItemRegistarFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemRegistarFeedbackActionPerformed
        jDialogRegistarFeedback.setVisible(true);
        this.lerBDComboAtracao();
    }//GEN-LAST:event_jMenuItemRegistarFeedbackActionPerformed

    private void jTextFieldNIFCliente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNIFCliente1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldNIFCliente1ActionPerformed

    private void jButtonEditarPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEditarPerfilActionPerformed
        String nome = jTextFieldNomeCliente1.getText();
        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no nome!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String data = jTextFieldDataCliente1.getText();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na data de nascimento!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String nif = jTextFieldNIFCliente1.getText();
        if (nif.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no NIF!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String masculino = "0";
        if (jRadioButtonMasculino1.isSelected()) {
            masculino = "1";
        }
        String altura = jTextFieldAlturaCliente1.getText();
        if (altura.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na altura!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        if (!altura.matches("\\d+(\\.\\d+)?")) {
            // A string contém apenas números ou números com ponto decimal
            JOptionPane.showMessageDialog(this,
                    "A altura deve ser composta apenas por números!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String montRussa = "0";
        if (jCheckBoxPref5.isSelected()) {
            montRussa = "1";
        }
        String espet = "0";
        if (jCheckBoxPref6.isSelected()) {
            espet = "1";
        }
        String carross = "0";
        if (jCheckBoxPref7.isSelected()) {
            carross = "1";
        }
        String roda = "0";
        if (jCheckBoxPref8.isSelected()) {
            roda = "1";
        }
        String func = "0";
        if (validaNIF(nif)) {
            editarDadosCliente(nome, data, masculino, altura, nif, montRussa, espet, carross, roda, func);
            jDialogEditarPerfil.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this,
                    "O NIF que introduziu está incorreto",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
        }
    }//GEN-LAST:event_jButtonEditarPerfilActionPerformed

    private void jFormattedTextFieldAberturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jFormattedTextFieldAberturaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jFormattedTextFieldAberturaActionPerformed

    private void jButtonCriarAtracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCriarAtracaoActionPerformed
        String nome = jTextFieldNomeAtracao.getText();
        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no nome!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String idade = jTextFieldIdade.getText();
        if (idade.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na idade!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String participantes = jTextFieldNumeroParticipantes.getText();
        if (participantes.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no numero de participantes!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        if (!participantes.matches("\\d+")) {
            JOptionPane.showMessageDialog(this,
                    "O numero de participantes deve ser composto apenas por números inteiros!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String montanha = "0";
        String carrossel = "0";
        String espetaculo = "0";
        String roda = "0";
        if (jRadioButtonMontanhaRussa.isSelected()) {
            montanha = "1";
        }
        if (jRadioButtonCarrossel.isSelected()) {
            carrossel = "1";
        }
        if (jRadioButtonEspetaculo.isSelected()) {
            espetaculo = "1";
        }
        if (jRadioButtonRodaGigante.isSelected()) {
            roda = "1";
        }
        String abertura = jFormattedTextFieldAbertura.getText();
        if (abertura.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no horario de abertura!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String encerramento = jFormattedTextFieldEncerramento.getText();
        if (encerramento.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no horario de encerramento!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String localizacao = jTextFieldLocalizacao.getText();
        if (localizacao.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na localização!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String tempoVolta = jTextFieldTempoVolta.getText();
        if (tempoVolta.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no tempo por volta!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String descricao = jTextFieldDescricao.getText();
        if (descricao.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na descrição!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String manut = "0";
        if (jRadioButtonManutSim.isSelected()) {
            manut = "1";
        }
        String eliminado = "0";
        if (verificaAtracao(nome)) {
            JOptionPane.showMessageDialog(null, "Atração já existente!", "Atração já existente!", JOptionPane.ERROR_MESSAGE);
            this.dispose(); // Termina a aplicação
        } else {
            gravarDadosAtracao(nome, idade, montanha, carrossel, roda, espetaculo, participantes, abertura, encerramento, localizacao, tempoVolta, descricao, manut, eliminado);
            jDialogRegistarAtracao.setVisible(false);
        }
    }//GEN-LAST:event_jButtonCriarAtracaoActionPerformed

    private void jButtonRegistarFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRegistarFeedbackActionPerformed
        String id = String.valueOf(idCliente);
        String selectedItem = (String) jComboBoxFeedbackAtracao.getSelectedItem();
        String idAtracao = String.valueOf(pesquisaBDComboAtracao(selectedItem));
        String rating = jTextFieldRating.getText();
        if (rating.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no rating!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String feedback = jTextFieldFeedback.getText();
        if (feedback.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no feedback!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        LocalDate data = LocalDate.now();

        gravarFeedback(id, idAtracao, rating, feedback, data);
        jDialogRegistarFeedback.setVisible(false);
    }//GEN-LAST:event_jButtonRegistarFeedbackActionPerformed

    private void jButtonEditarAtracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEditarAtracaoActionPerformed
        String selectedItem = (String) jComboBoxEditarAtracao.getSelectedItem();
        String idAtracao = String.valueOf(pesquisaBDComboAtracao(selectedItem));
        String nome = jTextFieldNomeAtracao1.getText();
        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no nome!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String idade = jTextFieldIdade1.getText();
        if (idade.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na idade minima!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String participantes = jTextFieldNParticipantes1.getText();
        if (participantes.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no número de participantes!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        if (!participantes.matches("\\d+")) {
            JOptionPane.showMessageDialog(this,
                    "O numero de participantes deve ser composto apenas por números inteiros!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String montanha = "0";
        String carrossel = "0";
        String espetaculo = "0";
        String roda = "0";
        if (jRadioButtonMontanhaRussa1.isSelected()) {
            montanha = "1";
        }
        if (jRadioButtonCarrossel1.isSelected()) {
            carrossel = "1";
        }
        if (jRadioButtonEspetaculo1.isSelected()) {
            espetaculo = "1";
        }
        if (jRadioButtonRodaGigante1.isSelected()) {
            roda = "1";
        }
        String abertura = jFormattedTextFieldAbertura1.getText();
        if (abertura.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no horario de abertura!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String encerramento = jFormattedTextFieldEncerramento1.getText();
        if (encerramento.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no horario de encerramento!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String localizacao = jTextFieldLocalizacao1.getText();
        if (localizacao.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na localização!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String tempoVolta = jTextFieldTempoVolta1.getText();
        if (tempoVolta.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada no tempo por volta!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        if (!tempoVolta.matches("\\d+")) {
            JOptionPane.showMessageDialog(this,
                    "O tempo por volta deve ser composto apenas por números inteiros!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String descricao = jTextFieldDescricao1.getText();
        if (descricao.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Não introduziu nada na descrição!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
            return;
        }
        String manut = "0";
        if (jRadioButtonManutSim1.isSelected()) {
            manut = "1";
        }
        if (verificaAtracao(nome)) {
            JOptionPane.showMessageDialog(null, "Atração já existente!", "Atração já existente!", JOptionPane.ERROR_MESSAGE);
            this.dispose();
        } else {
            editarDadosAtracao(idAtracao, nome, idade, montanha, carrossel, roda, espetaculo, participantes, abertura, encerramento, localizacao, tempoVolta, descricao, manut);
            jDialogEditarAtracao.setVisible(false);
        }
    }//GEN-LAST:event_jButtonEditarAtracaoActionPerformed

    private void jMenuItemConsultarFilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemConsultarFilasActionPerformed
        jDialogConsultarFilas.setVisible(true);
        this.lerBDComboAtracao();
    }//GEN-LAST:event_jMenuItemConsultarFilasActionPerformed

    private void jButtonReservaAtracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonReservaAtracaoActionPerformed
        LocalDate data = LocalDate.now();
        String selectedItem = (String) jComboBoxConsultarFilas.getSelectedItem();
        String idAtracao = String.valueOf(pesquisaBDComboAtracao(selectedItem));
        String atendido = "0";
        gravarReserva(data, idAtracao, atendido);
    }//GEN-LAST:event_jButtonReservaAtracaoActionPerformed

    private void jMenuItemConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemConsultarActionPerformed
        jDialogConsultarFeedback.setVisible(true);
        this.lerBDComboAtracao();
        this.lerBDComboCliente();
        this.lerBDComboData();
    }//GEN-LAST:event_jMenuItemConsultarActionPerformed

    private void jDialogLoginWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_jDialogLoginWindowClosing
        int resposta = JOptionPane.showConfirmDialog(this, "Tem a certeza que deseja sair ?", "Sair", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        switch (resposta) {
            case JOptionPane.NO_OPTION:
                jDialogLogin.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

                break;
            case JOptionPane.YES_OPTION:
                System.exit(0);
                break;
            case JOptionPane.CLOSED_OPTION:
                jDialogLogin.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
                break;
            default:
                break;
        }
    }//GEN-LAST:event_jDialogLoginWindowClosing

    private void jButtonConsultarFeedback1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonConsultarFeedback1ActionPerformed
        if (jRadioButtonMostrarTodos.isSelected()) {
            criarLabelsFeedback2();
        } else {
            if (jRadioButtonAtracao.isSelected()) {
                String selectedItem = (String) jComboBoxFiltrarFeedbackAtracao.getSelectedItem();
                String idAtracao = String.valueOf(pesquisaBDComboAtracao(selectedItem));
                criarLabelsFeedback("idAtracao", String.valueOf(idAtracao));
            } else if (jRadioButtonCliente.isSelected()) {
                String selectedItem2 = (String) jComboBoxFiltrarFeedbackCliente.getSelectedItem();
                String idCliente2 = String.valueOf(pesquisaBDComboCliente(selectedItem2));
                criarLabelsFeedback("idCliente", String.valueOf(idCliente2));
            } else if (jRadioButtonData.isSelected()) {
                String data = (String) jComboBoxFiltrarFeedbackData.getSelectedItem();
                criarLabelsFeedback("Data", data);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Por favor selecione uma opção!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
                this.dispose();
            }
        }
    }//GEN-LAST:event_jButtonConsultarFeedback1ActionPerformed

    private void jButtonEliminarPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEliminarPerfilActionPerformed
        String id = String.valueOf(idCliente);
        eliminarCliente(id);
        jDialogEditarPerfil.setVisible(false);
    }//GEN-LAST:event_jButtonEliminarPerfilActionPerformed

    private void jButtonEliminarAtracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEliminarAtracaoActionPerformed
        String selectedItem = (String) jComboBoxEditarAtracao.getSelectedItem();
        String idAtracao = String.valueOf(pesquisaBDComboAtracao(selectedItem));
        eliminarAtracao(idAtracao);
        jDialogEditarAtracao.setVisible(false);
    }//GEN-LAST:event_jButtonEliminarAtracaoActionPerformed

    private void jMenuItemConsultarReservasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemConsultarReservasActionPerformed
        jDialogConsultarReservas.setVisible(true);
        lerBDComboAtracao();
        lerBDComboCliente();
    }//GEN-LAST:event_jMenuItemConsultarReservasActionPerformed

    private void jComboBoxReservasAtracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxReservasAtracaoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxReservasAtracaoActionPerformed

    private void jButtonMostrarReservasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMostrarReservasActionPerformed
        if (jRadioButtonReservasMostrarTodos.isSelected()) {
            criarLabelsReservas2();
        } else {
            if (jRadioButtonReservasAtracao.isSelected()) {
                String selectedItem = (String) jComboBoxReservasAtracao.getSelectedItem();
                String idAtracao = String.valueOf(pesquisaBDComboAtracao(selectedItem));
                criarLabelsFilasAtracoes("idAtracao", String.valueOf(idAtracao));
            } else if (jRadioButtonReservasCliente.isSelected()) {
                String selectedItem2 = (String) jComboBoxReservasCliente.getSelectedItem();
                String idCliente2 = String.valueOf(pesquisaBDComboCliente(selectedItem2));
                criarLabelsFilasAtracoes("idCliente", String.valueOf(idCliente2));
            } else {
                JOptionPane.showMessageDialog(this,
                        "Por favor selecione uma opção!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
                this.dispose();
            }
        }
    }//GEN-LAST:event_jButtonMostrarReservasActionPerformed

    private void jMenuItemGerirFilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemGerirFilasActionPerformed
        jDialogGerirReservas.setVisible(true);
        lerBDComboReservas();
    }//GEN-LAST:event_jMenuItemGerirFilasActionPerformed

    private void jButtonCancelarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCancelarReservaActionPerformed
        int idAtracao = lerBDComboReservas();
        cancelarReserva(idAtracao, idCliente);
        jDialogGerirReservas.setVisible(false);
    }//GEN-LAST:event_jButtonCancelarReservaActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        lerBDComboAtracao();
        jDialogGestaoFilas.setVisible(true);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jButtonIniciarFilasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonIniciarFilasActionPerformed
        String selectedItem = (String) jComboBoxFilasAtracoes.getSelectedItem();
        int idAtracao = pesquisaBDComboAtracao(selectedItem);
        iniciarGestaoFilas(idAtracao);
    }//GEN-LAST:event_jButtonIniciarFilasActionPerformed

    private void jButtonSimularClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSimularClientesActionPerformed
        String clientesString = jTextFieldClientesSimulados.getText();
        if (!clientesString.matches("\\d+")) {
            JOptionPane.showMessageDialog(this,
                    "O número de clientes a serem simulados deve ser composto apenas por números inteiros!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            this.dispose();
        }

        int clientes = Integer.parseInt(clientesString);
        simulaClientes(clientes);
    }//GEN-LAST:event_jButtonSimularClientesActionPerformed

    private void gravarDadosCliente(String nome, String username, String pass, String data, String masculino, String altura, String nif, String montRussa, String espet, String carross, String roda, String func, String eliminado) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("insert into PerfilUtilizadores(Nome,Username,Password,DataNascimento,Masculino,Altura,NIF,MontanhaRussa,Espetaculo,Carrossel,RodaGigante,Funcionario,Eliminado) "
                    + "select * from (select ?,?,?,?,?,?,?,?,?,?,?,?,?) as tmp "
                    + "where not exists ("
                    + "select username from PerfilUtilizadores where username =?) "
                    + "limit 1");
            pst.setString(1, nome);
            pst.setString(2, username);
            pst.setString(3, pass);
            pst.setString(4, data);
            pst.setString(5, masculino);
            pst.setString(6, altura);
            pst.setString(7, nif);
            pst.setString(8, montRussa);
            pst.setString(9, espet);
            pst.setString(10, carross);
            pst.setString(11, roda);
            pst.setString(12, func);
            pst.setString(13, eliminado);
            int result = pst.executeUpdate();
            if (result == 0) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao registar o perfil do cliente!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            }
            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    private void gravarDadosAtracao(String Nome, String IdadeMinima, String MontanhaRussa, String Carrossel, String RodaGigante, String Espetaculo, String participantes, String HorarioAbertura, String HorarioEncerramento, String Localizacao, String TempoVolta, String Descricao, String Manutencao, String Eliminado) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("insert into Atracoes(Nome,IdadeMinima,MontanhaRussa,Carrossel,RodaGigante,Espetaculo,NParticipantes,HorarioAbertura,HorarioEncerramento,Localizacao,TempoVolta,Descricao,Manutencao,Eliminado) "
                    + "select * from (select ?,?,?,?,?,?,?,?,?,?,?,?,?,?) as tmp "
                    + "where not exists ("
                    + "select Nome from Atracoes where Nome =?) "
                    + "limit 1");
            pst.setString(1, Nome);
            pst.setString(2, IdadeMinima);
            pst.setString(3, MontanhaRussa);
            pst.setString(4, Carrossel);
            pst.setString(5, RodaGigante);
            pst.setString(6, Espetaculo);
            pst.setString(7, participantes);
            pst.setString(8, HorarioAbertura);
            pst.setString(9, HorarioEncerramento);
            pst.setString(10, Localizacao);
            pst.setString(11, TempoVolta);
            pst.setString(12, Descricao);
            pst.setString(13, Manutencao);
            pst.setString(14, Eliminado);
            int result = pst.executeUpdate();
            if (result == 0) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao registar a atração!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            }
            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    private void gravarFeedback(String id, String idAtracao, String Rating, String Feedback, LocalDate Data) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("INSERT INTO Feedback (idCliente, idAtracao, Feedback, Rating, Data) VALUES (?, ?, ?, ?, ?)");
            pst.setString(1, id);
            pst.setString(2, idAtracao);
            pst.setString(3, Feedback);
            pst.setString(4, Rating);
            String dataString = Data.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            pst.setString(5, dataString);
            int result = pst.executeUpdate();
            if (result == 0) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao registar o feedback!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            }
            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    private void gravarReserva(LocalDate data, String idAtracao, String atendido) {
        try {
            String id = String.valueOf(idCliente);;

            Class.forName("org.sqlite.JDBC");
            try (Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db")) {
                PreparedStatement pstCheck = con.prepareStatement("SELECT COUNT(*) AS count FROM FilasAtracoes WHERE idCliente = ? AND idAtracao = ? AND Atendido = 0");
                pstCheck.setString(1, id);
                pstCheck.setString(2, idAtracao);
                ResultSet rs = pstCheck.executeQuery();
                if (rs.next()) {
                    int count = rs.getInt("count");
                    if (count > 0) {
                        JOptionPane.showMessageDialog(this,
                                "Já existe uma reserva ativa para este cliente nesta atração!",
                                "Reserva Ativa",
                                JOptionPane.WARNING_MESSAGE);
                        return; // Retorna para evitar inserir uma nova reserva
                    }
                }

                // Se não existir reserva ativa, insere
                PreparedStatement pstInsert = con.prepareStatement("INSERT INTO FilasAtracoes(idCliente, idAtracao, Data, Atendido) VALUES (?, ?, ?, ?)");
                pstInsert.setString(1, id);
                pstInsert.setString(2, idAtracao);
                String dataString = data.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                pstInsert.setString(3, dataString);
                pstInsert.setString(4, atendido);

                int result = pstInsert.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(this,
                            "Reserva efetuada com sucesso!",
                            "Sucesso",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Erro ao registrar a reserva!",
                            "Mensagem de erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (ClassNotFoundException | SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro ao registrar a reserva!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarDadosCliente(String nome, String data, String masculino, String altura, String nif, String montRussa, String espet, String carross, String roda, String func) {
        try {
            String stringIDCliente = String.valueOf(idCliente);
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("UPDATE PerfilUtilizadores SET Nome = ?, DataNascimento = ?, Masculino = ?, Altura = ?, NIF = ?, MontanhaRussa = ?, Espetaculo = ?, Carrossel = ?, RodaGigante = ?, Funcionario = ? WHERE ID = ?");
            pst.setString(1, nome);
            pst.setString(2, data);
            pst.setString(3, masculino);
            pst.setString(4, altura);
            pst.setString(5, nif);
            pst.setString(6, montRussa);
            pst.setString(7, espet);
            pst.setString(8, carross);
            pst.setString(9, roda);
            pst.setString(10, func);
            pst.setString(11, stringIDCliente);
            int result = pst.executeUpdate();
            if (result == 0) {
                JOptionPane.showMessageDialog(this,
                        "Erro a editar o perfil!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            }
            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    private void editarDadosAtracao(String idAtracao, String Nome, String IdadeMinima, String MontanhaRussa, String Carrossel, String RodaGigante, String Espetaculo, String participantes, String HorarioAbertura, String HorarioEncerramento, String Localizacao, String TempoVolta, String Descricao, String Manutencao) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("UPDATE Atracoes SET Nome = ?, IdadeMinima = ?, MontanhaRussa = ?, Carrossel = ?, RodaGigante = ?, Espetaculo = ?, NParticipantes = ?, HorarioAbertura = ?, HorarioEncerramento = ?, Localizacao = ?, TempoVolta = ?, Descricao = ?, Manutencao = ? WHERE ID = ?");
            pst.setString(1, Nome);
            pst.setString(2, IdadeMinima);
            pst.setString(3, MontanhaRussa);
            pst.setString(4, Carrossel);
            pst.setString(5, RodaGigante);
            pst.setString(6, Espetaculo);
            pst.setString(7, participantes);
            pst.setString(8, HorarioAbertura);
            pst.setString(9, HorarioEncerramento);
            pst.setString(10, Localizacao);
            pst.setString(11, TempoVolta);
            pst.setString(12, Descricao);
            pst.setString(13, Manutencao);
            pst.setString(14, idAtracao);
            int result = pst.executeUpdate();
            if (result == 0) {
                JOptionPane.showMessageDialog(this,
                        "Erro a editar a atração!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            }
            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    private void eliminarCliente(String id) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            PreparedStatement pst = con.prepareStatement("UPDATE PerfilUtilizadores SET Eliminado = 1 WHERE ID = ? AND Eliminado = 0");
            pst.setString(1, id);

            int result = pst.executeUpdate();
            if (result == 0) {
                JOptionPane.showMessageDialog(this,
                        "Nenhum registro encontrado ou o estado já está definido como eliminado.",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Estado eliminado alterado com sucesso ",
                        "Mensagem de aviso",
                        JOptionPane.WARNING_MESSAGE);
            }

            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    private void eliminarAtracao(String id) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            PreparedStatement pst = con.prepareStatement("UPDATE Atracoes SET Eliminado = 1 WHERE ID = ? AND Eliminado = 0");
            pst.setString(1, id);

            int result = pst.executeUpdate();
            if (result == 0) {
                JOptionPane.showMessageDialog(this,
                        "Nenhum registro encontrado ou o estado já está definido como eliminado.",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Estado eliminado alterado com sucesso.",
                        "Mensagem de aviso",
                        JOptionPane.WARNING_MESSAGE);
            }

            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    public static Connection conectar() {
        Connection conexao = null;
        try {
            Class.forName("org.sqlite.JDBC");
            String url = "jdbc:sqlite:DBParque.db";
            conexao = DriverManager.getConnection(url);
            System.out.println("Conexão com o SQLite estabelecida.");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Erro ao conectar ao SQLite: " + e.getMessage());
        }
        return conexao;
    }

    private boolean verificaUsername(String username) {
        boolean existe = false;
        try {
            int id = -1;
            String passGuardada = null;
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            Statement stat = con.createStatement();
            ResultSet rs;
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("select ID,Password from PerfilUtilizadores where Username = ?");
            pst.setString(1, username);
            rs = (ResultSet) pst.executeQuery();
            if (rs.next()) {
                id = rs.getInt("ID");
                passGuardada = rs.getString("Password");
                existe = true;
            }
            pst.close();
            con.close();

        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        return existe;
    }

    private boolean verificaAtracao(String nome) {
        boolean existe = false;
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            ResultSet rs;
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("select Nome from Atracoes where Nome = ?");
            pst.setString(1, nome);
            rs = (ResultSet) pst.executeQuery();
            if (rs.next()) {
                existe = true;
            }
            rs.close();
            pst.close();
            con.close();
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        return existe;
    }

    private int validaLogin(String username, String pwd) {
        try {
            int clienteID = -1;
            String passGuardada = " ";
            String funcionario = "0";
            String eliminado = "0";
            Class.forName("org.sqlite.JDBC");
            Connection con
                    = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            Statement stat = con.createStatement();
            ResultSet rs;
            PreparedStatement pst;
            pst = (PreparedStatement) con.prepareStatement("select ID,Password,Funcionario,Eliminado from PerfilUtilizadores where Username = ?");
            pst.setString(1, username);
            rs = (ResultSet) pst.executeQuery();
            if (rs.next()) {
                clienteID = rs.getInt("ID");
                passGuardada = rs.getString("Password");
                funcionario = rs.getString("Funcionario");
                eliminado = rs.getString("Eliminado");
            }
            pst.close();
            con.close();
            boolean matched;
            if ("0".equals(funcionario)) {//Ser cliente
                matched = SCryptUtil.check(pwd, passGuardada);
            } else {
                matched = pwd.equals(passGuardada);
            }
            if (!matched) {
                JOptionPane.showMessageDialog(this,
                        "A palavra-passe que inseriu está incorreta",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(0);
            }
            if ("1".equals(funcionario)) {
                jDialogFuncionario.setVisible(true);

            } else {
                this.setVisible(true);
                return clienteID;
            }
            if ("1".equals(eliminado)) {
                JOptionPane.showMessageDialog(this,
                        "O Cliente que está a tentar logar foi eliminado",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(0);
            }
            return clienteID;
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        return -1;
    }

    public static boolean validaNIF(String number) {
        final int max = 9;
        //check if is numeric and has 9 numbers
        if (!number.matches("[0-9]+") || number.length() != max) {
            return false;
        }
        int checkSum = 0;
        //calculate checkSum
        for (int i = 0; i < max - 1; i++) {
            checkSum += (number.charAt(i) - '0') * (max - i);
        }
        int checkDigit = 11 - (checkSum % 11);
        //if checkDigit is higher than 9 set it to zero
        if (checkDigit > 9) {
            checkDigit = 0;
        }
        //compare checkDigit with the last number of NIF
        return checkDigit == number.charAt(max - 1) - '0';
    }

    public static String codifica(String originalPassword) {
        String generatedSecuredPasswordHash = SCryptUtil.scrypt(originalPassword, 16, 16, 16);
        return generatedSecuredPasswordHash;
    }

    private void lerBDComboAtracao() {
        Connection con;
        Statement stmt;

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (java.lang.ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Atracoes WHERE Eliminado = 0");
            jComboBoxEditarAtracao.removeAllItems();
            jComboBoxFeedbackAtracao.removeAllItems();
            jComboBoxConsultarFilas.removeAllItems();
            jComboBoxFiltrarFeedbackAtracao.removeAllItems();
            jComboBoxReservasAtracao.removeAllItems();
            jComboBoxFilasAtracoes.removeAllItems();
            jComboBoxEditarAtracao.addItem("-- Escolha Atração --");
            jComboBoxFeedbackAtracao.addItem("-- Escolha Atração --");
            jComboBoxConsultarFilas.addItem("-- Escolha Atração --");
            jComboBoxFiltrarFeedbackAtracao.addItem("-- Escolha Atração --");
            jComboBoxReservasAtracao.addItem("-- Escolha Atração --");
            jComboBoxFilasAtracoes.addItem("-- Escolha Atração --");
            while (rs.next()) {
                String nome = rs.getString("Nome");
                jComboBoxEditarAtracao.addItem(nome);
                jComboBoxFeedbackAtracao.addItem(nome);
                jComboBoxConsultarFilas.addItem(nome);
                jComboBoxFiltrarFeedbackAtracao.addItem(nome);
                jComboBoxReservasAtracao.addItem(nome);
                jComboBoxFilasAtracoes.addItem(nome);
            }
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
    }

    private void lerBDComboCliente() {
        Connection con;
        Statement stmt;

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (java.lang.ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from PerfilUtilizadores where Funcionario = '0' and Eliminado = '0'");
            jComboBoxFiltrarFeedbackCliente.removeAllItems();
            jComboBoxReservasCliente.removeAllItems();
            jComboBoxFiltrarFeedbackCliente.addItem("-- Escolha Cliente --");
            jComboBoxReservasCliente.addItem("-- Escolha Cliente --");
            while (rs.next()) {
                String nome = rs.getString("Nome");
                jComboBoxFiltrarFeedbackCliente.addItem(nome);
                jComboBoxReservasCliente.addItem(nome);
            }
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
    }

    private void lerBDComboData() {
        Connection con;
        Statement stmt;

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (java.lang.ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT DISTINCT Data FROM Feedback");
            jComboBoxFiltrarFeedbackData.removeAllItems();
            jComboBoxFiltrarFeedbackData.addItem("-- Escolha Data --");
            while (rs.next()) {
                String nome = rs.getString("Data");
                jComboBoxFiltrarFeedbackData.addItem(nome);
            }
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
    }

    private int lerBDComboReservas() {
        Connection con;
        Statement stmt;
        int idAtracaoInt = -1;

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (java.lang.ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from FilasAtracoes where Atendido = '0'");
            jComboBoxCancelarReserva.removeAllItems();
            jComboBoxCancelarReserva.addItem("-- Escolha Atração --");

            while (rs.next()) {
                String idAtracao = rs.getString("idAtracao");
                idAtracaoInt = Integer.parseInt(idAtracao);

                Statement stmt2 = con.createStatement();
                ResultSet rs2 = stmt2.executeQuery("SELECT Nome FROM Atracoes WHERE ID = '" + idAtracao + "' AND Eliminado = 0");
                if (rs2.next()) {
                    String nomeAtracao = rs2.getString("Nome");
                    jComboBoxCancelarReserva.addItem(nomeAtracao);
                }
                rs2.close();
                stmt2.close();
            }
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
        return idAtracaoInt;
    }

    private int pesquisaBDComboAtracao(String escolha) {
        int idAtracao = -1;
        Connection con;
        Statement stmt;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (java.lang.ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT ID FROM Atracoes WHERE Nome = '" + escolha + "' and Eliminado = '0'");
            while (rs.next()) {
                idAtracao = rs.getInt("ID");
            }
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
        return idAtracao;
    }

    private int pesquisaBDComboCliente(String escolha) {
        int idCliente2 = -1;
        Connection con;
        Statement stmt;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (java.lang.ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT ID FROM PerfilUtilizadores WHERE Nome = '" + escolha + "' and Eliminado = '0'");
            while (rs.next()) {
                idCliente2 = rs.getInt("ID");
            }
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
        return idCliente2;
    }

    private ArrayList<Feedback> buscarFeedbacks(String filtro, String valor) {
        ArrayList<Feedback> feedbacks = new ArrayList<>();
        Connection con;
        Statement stmt;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();
            // Consulta SQL com filtros para busca otimizada
            ResultSet rs = stmt.executeQuery("SELECT * FROM Feedback WHERE " + filtro + " = '" + valor + "'");
            while (rs.next()) {
                int idFeedback = rs.getInt("IDFeedback");
                int idCliente1 = rs.getInt("IDCliente");
                int idAtracao = rs.getInt("IDAtracao");
                int rating = rs.getInt("Rating");
                String feedback = rs.getString("Feedback");
                String data = rs.getString("Data");

                feedbacks.add(new Feedback(idFeedback, idCliente1, idAtracao, rating, feedback, data));
            }
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
        return feedbacks;
    }

    private void criarLabelsFeedback(String filtro, String valor) {
        jDialogMostrarFeedback.setVisible(true);
        ArrayList<Feedback> feedbacks = buscarFeedbacks(filtro, valor);
        int posInicialX = 5, posInicialY = 5, tamanhoX = 600, tamanhoY = 150;
        int posX = posInicialX, posY = posInicialY, espaco = 10;

        jPanelFeedback.removeAll();

        for (Feedback feedback : feedbacks) {
            JLabel label = new JLabel();
            label.setText("<html>IDFeedback: " + feedback.getIdFeedback() + "<br>"
                    + "IDCliente: " + feedback.getIdCliente1() + "<br>"
                    + "IDAtracao: " + feedback.getIdAtracao() + "<br>"
                    + "Rating: " + feedback.getRating() + "<br>"
                    + "Feedback: " + feedback.getFeedback() + "<br>"
                    + "Data: " + feedback.getData() + "</html>");
            label.setBorder(javax.swing.BorderFactory.createEtchedBorder());
            label.setOpaque(true);
            label.setBounds(posX, posY, tamanhoX, tamanhoY);

            posY += tamanhoY + espaco;

            jPanelFeedback.add(label);
        }

        jPanelFeedback.revalidate();
        jPanelFeedback.repaint();
    }

    private ArrayList<Feedback> buscarFeedbacks2() {
        ArrayList<Feedback> feedbacks = new ArrayList<>();
        Connection con;
        Statement stmt;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }
        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();

            // Consulta SQL sem filtro para buscar todos os registros
            ResultSet rs = stmt.executeQuery("SELECT * FROM Feedback");
            while (rs.next()) {
                int idFeedback = rs.getInt("IDFeedback");
                int idCliente1 = rs.getInt("IDCliente");
                int idAtracao = rs.getInt("IDAtracao");
                int rating = rs.getInt("Rating");
                String feedback = rs.getString("Feedback");
                String data = rs.getString("Data");

                feedbacks.add(new Feedback(idFeedback, idCliente1, idAtracao, rating, feedback, data));
            }
            rs.close();
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }
        return feedbacks;
    }

    private void criarLabelsFeedback2() {
        jDialogMostrarFeedback.setVisible(true);
        ArrayList<Feedback> feedbacks = buscarFeedbacks2();
        int posInicialX = 5, posInicialY = 5, tamanhoX = 600, tamanhoY = 150;
        int posX = posInicialX, posY = posInicialY, espaco = 10;

        jPanelFeedback.removeAll();

        for (Feedback feedback : feedbacks) {
            JLabel label = new JLabel();
            label.setText("<html>IDFeedback: " + feedback.getIdFeedback() + "<br>"
                    + "IDCliente: " + feedback.getIdCliente1() + "<br>"
                    + "IDAtracao: " + feedback.getIdAtracao() + "<br>"
                    + "Rating: " + feedback.getRating() + "<br>"
                    + "Feedback: " + feedback.getFeedback() + "<br>"
                    + "Data: " + feedback.getData() + "</html>");
            label.setBorder(javax.swing.BorderFactory.createEtchedBorder());
            label.setOpaque(true);
            label.setBounds(posX, posY, tamanhoX, tamanhoY);

            posY += tamanhoY + espaco;

            jPanelFeedback.add(label);
        }

        jPanelFeedback.revalidate();
        jPanelFeedback.repaint();
    }

    public ArrayList<FilasAtracoes> buscarReservas(String filtro, String valor) {
        ArrayList<FilasAtracoes> filasAtracoes = new ArrayList<>();
        Connection con;
        Statement stmt;

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }

        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT idSenha, idCliente, idAtracao, data FROM FilasAtracoes WHERE " + filtro + " = '" + valor + "' AND Atendido = '0'");

            while (rs.next()) {
                int idSenha = rs.getInt("idSenha");
                int idCliente2 = rs.getInt("idCliente");
                int idAtracao = rs.getInt("idAtracao");
                String data = rs.getString("data");

                filasAtracoes.add(new FilasAtracoes(idSenha, idCliente2, idAtracao, data));
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }

        return filasAtracoes;
    }

    public void cancelarReserva(int idAtracao, int idCliente) {
        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }

        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            pstmt = con.prepareStatement("UPDATE FilasAtracoes SET Atendido = '1' WHERE idAtracao = ? AND idCliente = ? AND Atendido = '0'");
            pstmt.setInt(1, idAtracao);
            pstmt.setInt(2, idCliente);

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this,
                        "Reserva cancelada com sucesso! ",
                        "Mensagem de aviso",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Reserva não encontrada ou já atendida!",
                        "Mensagem de erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.err.println("SQLException ao fechar recursos: " + ex.getMessage());
            }
        }
    }

    private void criarLabelsFilasAtracoes(String filtro, String valor) {
        jDialogMostrarReservas.setVisible(true);

        ArrayList<FilasAtracoes> filasAtracoes = buscarReservas(filtro, valor);
        int posInicialX = 5, posInicialY = 5, tamanhoX = 600, tamanhoY = 75;
        int posX = posInicialX, posY = posInicialY, espaco = 10;

        jPanelReservas.removeAll();
        jPanelReservas.setLayout(null);

        for (FilasAtracoes fila : filasAtracoes) {
            JLabel label = new JLabel();
            label.setText("<html>IDSenha: " + fila.getIdSenha() + "<br>"
                    + "IDCliente: " + fila.getIdCliente2() + "<br>"
                    + "IDAtracao: " + fila.getIdAtracao() + "<br>"
                    + "Data: " + fila.getData() + "</html>");
            label.setBorder(BorderFactory.createEtchedBorder());
            label.setOpaque(true);
            label.setBounds(posX, posY, tamanhoX, tamanhoY);

            posY += tamanhoY + espaco;

            jPanelReservas.add(label);
        }

        jPanelReservas.revalidate();
        jPanelReservas.repaint();
    }

    public ArrayList<FilasAtracoes> buscarReservas2() {
        ArrayList<FilasAtracoes> filasAtracoes = new ArrayList<>();
        Connection con;
        Statement stmt;

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.print("ClassNotFoundException: ");
            System.err.println(e.getMessage());
        }

        try {
            con = DriverManager.getConnection("jdbc:sqlite:DBParque.db");
            stmt = con.createStatement();

            //Query SQL que seleciona linhas onde atendido = "0" / reservas efetuadas não atendidas
            String query = "SELECT idSenha, idCliente, idAtracao, data FROM FilasAtracoes WHERE atendido = 0";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                int idSenha = rs.getInt("idSenha");
                int idCliente2 = rs.getInt("idCliente");
                int idAtracao = rs.getInt("idAtracao");
                String data = rs.getString("data");

                filasAtracoes.add(new FilasAtracoes(idSenha, idCliente2, idAtracao, data));
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (SQLException ex) {
            System.err.println("SQLException: " + ex.getMessage());
        }

        return filasAtracoes;
    }

    private void criarLabelsReservas2() {
        jDialogMostrarReservas.setVisible(true);

        ArrayList<FilasAtracoes> filasAtracoes = buscarReservas2();
        int posInicialX = 5, posInicialY = 5, tamanhoX = 600, tamanhoY = 75;
        int posX = posInicialX, posY = posInicialY, espaco = 10;

        jPanelReservas.removeAll();
        jPanelReservas.setLayout(null);

        for (FilasAtracoes fila : filasAtracoes) {
            JLabel label = new JLabel();
            label.setText("<html>IDSenha: " + fila.getIdSenha() + "<br>"
                    + "IDCliente: " + fila.getIdCliente2() + "<br>"
                    + "IDAtracao: " + fila.getIdAtracao() + "<br>"
                    + "Data: " + fila.getData() + "</html>");
            label.setBorder(BorderFactory.createEtchedBorder());
            label.setOpaque(true);
            label.setBounds(posX, posY, tamanhoX, tamanhoY);

            posY += tamanhoY + espaco;

            jPanelReservas.add(label);
        }

        jPanelReservas.revalidate();
        jPanelReservas.repaint();
    }

    private int obterNParticipantes(String idAtracao) {

        try (Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db"); PreparedStatement pstmt = con.prepareStatement("SELECT NParticipantes FROM Atracoes WHERE ID = ?")) {

            pstmt.setString(1, idAtracao);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("NParticipantes");
                }
            }
        } catch (SQLException e) {
            System.err.println("SQLException: " + e.getMessage());
        }
        return -1;
    }

    private int obterTempoVolta(String idAtracao) {

        try (Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db"); PreparedStatement pstmt = con.prepareStatement("SELECT TempoVolta FROM Atracoes WHERE ID = ?")) {

            pstmt.setString(1, idAtracao);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("TempoVolta");
            }
        } catch (SQLException e) {
            System.err.println("SQLException: " + e.getMessage());
        }
        return -1;
    }

    public void iniciarGestaoFilas(int idAtracao) {
        // Cria os arrays
        String idAtracao2 = String.valueOf(idAtracao);
        int numParticipantes = obterNParticipantes(idAtracao2);
        int tempoPorVolta = obterTempoVolta(idAtracao2);

        if (numParticipantes == -1 || tempoPorVolta == -1) {
            JOptionPane.showMessageDialog(this,
                    "Erro a obter dados da Base de Dados!",
                    "Mensagem de erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int[] primeiroArray = new int[numParticipantes];
        int[] segundoArray = new int[numParticipantes];

        gestaoFilas(primeiroArray, segundoArray, idAtracao);

        // Inicia o timer para processar as filas de x em x tempo (x = tempoPorVolta)
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                gestaoFilas(primeiroArray, segundoArray, idAtracao);
            }
        }, 0, tempoPorVolta * 1000);
    }

    private void gestaoFilas(int[] primeiroArray, int[] segundoArray, int idAtracao) {
        try (Connection con = DriverManager.getConnection("jdbc:sqlite:DBParque.db"); Statement stmt = con.createStatement()) {
            // Atualiza o estado de atendimento dos clientes no primeiro array
            for (int idCliente2 : primeiroArray) {
                if (idCliente2 != 0) {
                    stmt.executeUpdate("UPDATE FilasAtracoes SET Atendido = 1 WHERE idCliente = " + idCliente2 + " AND idAtracao = " + idAtracao);
                    if (idCliente2 == idCliente) {
                        JOptionPane.showMessageDialog(this,
                                "É a sua vez!",
                                "Notificação",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }

            // Envia notificações para os clientes no segundo array
            for (int idCliente2 : segundoArray) {
                if (idCliente2 != 0) {
                    if (idCliente2 == idCliente) {
                        JOptionPane.showMessageDialog(this,
                                "A sua vez é a seguir!",
                                "Notificação",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }

            // Move os clientes do segundo array para o primeiro array
            System.arraycopy(segundoArray, 0, primeiroArray, 0, segundoArray.length);

            // Repopula o segundo array com novos dados da base de dados
            int count = 0;
            ResultSet rs = stmt.executeQuery("SELECT idCliente FROM FilasAtracoes WHERE Atendido = 0 AND idAtracao = " + idAtracao + " LIMIT " + segundoArray.length);
            while (rs.next() && count < segundoArray.length) {
                segundoArray[count] = rs.getInt("idCliente");
                count++;
            }

            // Preenche o restante do segundo array com clientes falsos
            while (count < segundoArray.length && !listaEsperaSimulacao.isEmpty()) {
                segundoArray[count] = listaEsperaSimulacao.remove(0);
                count++;
            }

            // Se o segundo array não estiver completamente preenchido, exibe uma mensagem de aviso
            if (count < segundoArray.length) {
                JOptionPane.showMessageDialog(this,
                        "A aguardar mais clientes para começar a atração!",
                        "Mensagem de aviso",
                        JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException e) {
            System.err.println("SQLException: " + e.getMessage());
        }
    }

    public void simulaClientes(int NSimulados) {
        Random random = new Random();
        for (int i = 0; i < NSimulados; i++) {
            int id = 10000 + random.nextInt(90000);
            listaEsperaSimulacao.add(id);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ParqueView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ParqueView().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroupFiltrarFeedback;
    private javax.swing.ButtonGroup buttonGroupManut;
    private javax.swing.ButtonGroup buttonGroupReservas;
    private javax.swing.ButtonGroup buttonGroupSexo;
    private javax.swing.ButtonGroup buttonGroupTipoAtracao;
    private javax.swing.JButton jButtonCancelarReserva;
    private javax.swing.JButton jButtonConsultarFeedback1;
    private javax.swing.JButton jButtonCriarAtracao;
    private javax.swing.JButton jButtonCriarConta;
    private javax.swing.JButton jButtonEditarAtracao;
    private javax.swing.JButton jButtonEditarPerfil;
    private javax.swing.JButton jButtonEliminarAtracao;
    private javax.swing.JButton jButtonEliminarPerfil;
    private javax.swing.JButton jButtonIniciarFilas;
    private javax.swing.JButton jButtonLogin;
    private javax.swing.JButton jButtonMostrarReservas;
    private javax.swing.JButton jButtonRegistarFeedback;
    private javax.swing.JButton jButtonReservaAtracao;
    private javax.swing.JButton jButtonSimularClientes;
    private javax.swing.JCheckBox jCheckBoxPref1;
    private javax.swing.JCheckBox jCheckBoxPref2;
    private javax.swing.JCheckBox jCheckBoxPref3;
    private javax.swing.JCheckBox jCheckBoxPref4;
    private javax.swing.JCheckBox jCheckBoxPref5;
    private javax.swing.JCheckBox jCheckBoxPref6;
    private javax.swing.JCheckBox jCheckBoxPref7;
    private javax.swing.JCheckBox jCheckBoxPref8;
    private javax.swing.JComboBox<String> jComboBoxCancelarReserva;
    private javax.swing.JComboBox<String> jComboBoxConsultarFilas;
    private javax.swing.JComboBox<String> jComboBoxEditarAtracao;
    private javax.swing.JComboBox<String> jComboBoxFeedbackAtracao;
    private javax.swing.JComboBox<String> jComboBoxFilasAtracoes;
    private javax.swing.JComboBox<String> jComboBoxFiltrarFeedbackAtracao;
    private javax.swing.JComboBox<String> jComboBoxFiltrarFeedbackCliente;
    private javax.swing.JComboBox<String> jComboBoxFiltrarFeedbackData;
    private javax.swing.JComboBox<String> jComboBoxReservasAtracao;
    private javax.swing.JComboBox<String> jComboBoxReservasCliente;
    private javax.swing.JDialog jDialogConsultarFeedback;
    private javax.swing.JDialog jDialogConsultarFilas;
    private javax.swing.JDialog jDialogConsultarReservas;
    private javax.swing.JDialog jDialogCriarConta;
    private javax.swing.JDialog jDialogEditarAtracao;
    private javax.swing.JDialog jDialogEditarPerfil;
    private javax.swing.JDialog jDialogFuncionario;
    private javax.swing.JDialog jDialogGerirReservas;
    private javax.swing.JDialog jDialogGestaoFilas;
    private javax.swing.JDialog jDialogLogin;
    private javax.swing.JDialog jDialogMostrarFeedback;
    private javax.swing.JDialog jDialogMostrarReservas;
    private javax.swing.JDialog jDialogRegistarAtracao;
    private javax.swing.JDialog jDialogRegistarFeedback;
    private javax.swing.JFormattedTextField jFormattedTextFieldAbertura;
    private javax.swing.JFormattedTextField jFormattedTextFieldAbertura1;
    private javax.swing.JFormattedTextField jFormattedTextFieldEncerramento;
    private javax.swing.JFormattedTextField jFormattedTextFieldEncerramento1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelPreferencias;
    private javax.swing.JLabel jLabelPreferencias1;
    private javax.swing.JMenu jMenuAplicação;
    private javax.swing.JMenu jMenuApp;
    private javax.swing.JMenu jMenuAtracao;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuBar jMenuBarCliente;
    private javax.swing.JMenu jMenuFeedback;
    private javax.swing.JMenu jMenuFeedbackCliente;
    private javax.swing.JMenu jMenuFilas;
    private javax.swing.JMenu jMenuFilasCliente;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItemConsultar;
    private javax.swing.JMenuItem jMenuItemConsultarFilas;
    private javax.swing.JMenuItem jMenuItemConsultarReservas;
    private javax.swing.JMenuItem jMenuItemCriar;
    private javax.swing.JMenuItem jMenuItemEditar;
    private javax.swing.JMenuItem jMenuItemEditarPerfil;
    private javax.swing.JMenuItem jMenuItemGerirFilas;
    private javax.swing.JMenuItem jMenuItemRegistarFeedback;
    private javax.swing.JMenuItem jMenuItemSair;
    private javax.swing.JMenuItem jMenuItemSair2;
    private javax.swing.JMenu jMenuPerfil;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel jPanelFeedback;
    private javax.swing.JPanel jPanelReservas;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordFieldCliente;
    private javax.swing.JRadioButton jRadioButtonAtracao;
    private javax.swing.JRadioButton jRadioButtonCarrossel;
    private javax.swing.JRadioButton jRadioButtonCarrossel1;
    private javax.swing.JRadioButton jRadioButtonCliente;
    private javax.swing.JRadioButton jRadioButtonData;
    private javax.swing.JRadioButton jRadioButtonEspetaculo;
    private javax.swing.JRadioButton jRadioButtonEspetaculo1;
    private javax.swing.JRadioButton jRadioButtonFeminino;
    private javax.swing.JRadioButton jRadioButtonFeminino1;
    private javax.swing.JRadioButton jRadioButtonManutNao;
    private javax.swing.JRadioButton jRadioButtonManutNao1;
    private javax.swing.JRadioButton jRadioButtonManutSim;
    private javax.swing.JRadioButton jRadioButtonManutSim1;
    private javax.swing.JRadioButton jRadioButtonMasculino;
    private javax.swing.JRadioButton jRadioButtonMasculino1;
    private javax.swing.JRadioButton jRadioButtonMontanhaRussa;
    private javax.swing.JRadioButton jRadioButtonMontanhaRussa1;
    private javax.swing.JRadioButton jRadioButtonMostrarTodos;
    private javax.swing.JRadioButton jRadioButtonReservasAtracao;
    private javax.swing.JRadioButton jRadioButtonReservasCliente;
    private javax.swing.JRadioButton jRadioButtonReservasMostrarTodos;
    private javax.swing.JRadioButton jRadioButtonRodaGigante;
    private javax.swing.JRadioButton jRadioButtonRodaGigante1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextFieldAlturaCliente;
    private javax.swing.JTextField jTextFieldAlturaCliente1;
    private javax.swing.JTextField jTextFieldClientesSimulados;
    private javax.swing.JTextField jTextFieldDataCliente;
    private javax.swing.JTextField jTextFieldDataCliente1;
    private javax.swing.JTextField jTextFieldDescricao;
    private javax.swing.JTextField jTextFieldDescricao1;
    private javax.swing.JTextField jTextFieldFeedback;
    private javax.swing.JTextField jTextFieldIdade;
    private javax.swing.JTextField jTextFieldIdade1;
    private javax.swing.JTextField jTextFieldLocalizacao;
    private javax.swing.JTextField jTextFieldLocalizacao1;
    private javax.swing.JTextField jTextFieldNIFCliente;
    private javax.swing.JTextField jTextFieldNIFCliente1;
    private javax.swing.JTextField jTextFieldNParticipantes1;
    private javax.swing.JTextField jTextFieldNomeAtracao;
    private javax.swing.JTextField jTextFieldNomeAtracao1;
    private javax.swing.JTextField jTextFieldNomeCliente;
    private javax.swing.JTextField jTextFieldNomeCliente1;
    private javax.swing.JTextField jTextFieldNumeroParticipantes;
    private javax.swing.JTextField jTextFieldRating;
    private javax.swing.JTextField jTextFieldTempoVolta;
    private javax.swing.JTextField jTextFieldTempoVolta1;
    private javax.swing.JTextField jTextFieldUsername;
    private javax.swing.JTextField jTextFieldUsernameCliente;
    // End of variables declaration//GEN-END:variables

    protected MaskFormatter createFormatter(String s) {
        MaskFormatter formatter = null;
        try {
            formatter = new MaskFormatter(s);
        } catch (java.text.ParseException exc) {
            System.err.println("formatter is bad: " + exc.getMessage());
            System.exit(-1);
        }
        return formatter;
    }

}
