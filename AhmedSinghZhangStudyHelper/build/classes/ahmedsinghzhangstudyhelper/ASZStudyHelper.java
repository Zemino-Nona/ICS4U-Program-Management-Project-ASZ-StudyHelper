package ahmedsinghzhangstudyhelper;

import javax.swing.JLayeredPane;

public class ASZStudyHelper extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ASZStudyHelper.class.getName());

    public ASZStudyHelper() {
        initComponents();
        changePanel(0);//initialize display panel as main panel
    }

    public void changePanel(int currentPanel) {
        //set all panel visibility as false
        panelMain.setVisible(false);
        panelQuiz.setVisible(false);
        panelNote.setVisible(false);
        panelSection.setVisible(false);
        panelSummary.setVisible(false);
        
        //then display based on which parameter is inputted
        switch (currentPanel) {
            case 0://main menu
                panelMain.setVisible(true);
                break;
            case 1://Quiz menu
                panelQuiz.setVisible(true);
                break;
            case 2://Notes menu
                panelNote.setVisible(true);
                break;
            case 3://Section menu
                panelSection.setVisible(true);
                break;
            case 4://Summary menu
                panelSummary.setVisible(true);
                break;
            default:
                break;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMain = new javax.swing.JPanel();
        btnNotes = new javax.swing.JButton();
        btnQuiz = new javax.swing.JButton();
        lbTitle = new javax.swing.JLabel();
        panelQuiz = new javax.swing.JPanel();
        panelQuizText = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel3 = new javax.swing.JPanel();
        btnQuizBack = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        panelQuizAns = new javax.swing.JPanel();
        btnA = new javax.swing.JButton();
        btnC = new javax.swing.JButton();
        btnB = new javax.swing.JButton();
        btnD = new javax.swing.JButton();
        panelNote = new javax.swing.JPanel();
        panelNoteTopBar = new javax.swing.JPanel();
        btnNotesBack = new javax.swing.JButton();
        panelNotesTitle = new javax.swing.JPanel();
        lbNotesTitle = new javax.swing.JLabel();
        scrollPanelNotes = new javax.swing.JScrollPane();
        panelNotes = new javax.swing.JPanel();
        panelNotesLeft = new javax.swing.JPanel();
        lbSectionTitle1 = new javax.swing.JLabel();
        lbSectionTitle2 = new javax.swing.JLabel();
        lbSectionTitle3 = new javax.swing.JLabel();
        lbSectionTitle4 = new javax.swing.JLabel();
        lbSectionTitle5 = new javax.swing.JLabel();
        lbSectionTitle6 = new javax.swing.JLabel();
        lbSectionTitle7 = new javax.swing.JLabel();
        panelNotesRight = new javax.swing.JPanel();
        btnSection1 = new javax.swing.JButton();
        btnSection2 = new javax.swing.JButton();
        btnSection3 = new javax.swing.JButton();
        btnSection4 = new javax.swing.JButton();
        btnSection5 = new javax.swing.JButton();
        btnSection6 = new javax.swing.JButton();
        btnSection7 = new javax.swing.JButton();
        panelSection = new javax.swing.JPanel();
        panelNotesSectionBar = new javax.swing.JPanel();
        btnSectionBack = new javax.swing.JButton();
        panelNotesSection = new javax.swing.JPanel();
        lbSection = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtSection = new javax.swing.JTextArea();
        panelSummary = new javax.swing.JPanel();
        panelEndWords = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtSummary = new javax.swing.JTextArea();
        panelSummaryLeft = new javax.swing.JPanel();
        lbYourScore = new javax.swing.JLabel();
        panelSummaryScore = new javax.swing.JPanel();
        lbSummaryScore = new javax.swing.JLabel();
        btnSummaryMenu = new javax.swing.JButton();
        btnQuizAgian = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelMain.setPreferredSize(new java.awt.Dimension(2752, 559));

        btnNotes.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        btnNotes.setText("Notes");
        btnNotes.addActionListener(this::btnNotesActionPerformed);

        btnQuiz.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        btnQuiz.setText("Quiz");
        btnQuiz.addActionListener(this::btnQuizActionPerformed);

        lbTitle.setFont(new java.awt.Font("SimSun-ExtB", 1, 100)); // NOI18N
        lbTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitle.setText("[ASZ]Study Helper");

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnQuiz, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(88, 88, 88)
                .addComponent(btnNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(91, 91, 91))
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(lbTitle)
                .addContainerGap(39, Short.MAX_VALUE))
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMainLayout.createSequentialGroup()
                .addContainerGap(98, Short.MAX_VALUE)
                .addComponent(lbTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuiz, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(57, 57, 57))
        );

        getContentPane().add(panelMain, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 980, 540));

        panelQuiz.setFocusable(false);

        panelQuizText.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jTextArea1.setEditable(false);
        jTextArea1.setBackground(new java.awt.Color(255, 255, 255));
        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextArea1.setRows(5);
        jTextArea1.setText("Test\nThis is a text");
        jScrollPane1.setViewportView(jTextArea1);

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(null));

        btnQuizBack.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        btnQuizBack.setText("BACK");
        btnQuizBack.addActionListener(this::btnQuizBackActionPerformed);

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText(">>");
        jButton2.setToolTipText("");
        jButton2.setEnabled(false);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnQuizBack, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnQuizBack, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout panelQuizTextLayout = new javax.swing.GroupLayout(panelQuizText);
        panelQuizText.setLayout(panelQuizTextLayout);
        panelQuizTextLayout.setHorizontalGroup(
            panelQuizTextLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelQuizTextLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelQuizTextLayout.setVerticalGroup(
            panelQuizTextLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelQuizTextLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelQuizTextLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 316, Short.MAX_VALUE))
                .addContainerGap())
        );

        btnA.setFont(new java.awt.Font("Sylfaen", 1, 24)); // NOI18N
        btnA.setText("A: ");

        btnC.setFont(new java.awt.Font("Sylfaen", 1, 24)); // NOI18N
        btnC.setText("C: ");

        btnB.setFont(new java.awt.Font("Sylfaen", 1, 24)); // NOI18N
        btnB.setText("B: ");

        btnD.setFont(new java.awt.Font("Sylfaen", 1, 24)); // NOI18N
        btnD.setText("D: ");

        javax.swing.GroupLayout panelQuizAnsLayout = new javax.swing.GroupLayout(panelQuizAns);
        panelQuizAns.setLayout(panelQuizAnsLayout);
        panelQuizAnsLayout.setHorizontalGroup(
            panelQuizAnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelQuizAnsLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(panelQuizAnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnC, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnA, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelQuizAnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnD, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnB, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        panelQuizAnsLayout.setVerticalGroup(
            panelQuizAnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelQuizAnsLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelQuizAnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnB, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnA, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelQuizAnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnD, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnC, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelQuizLayout = new javax.swing.GroupLayout(panelQuiz);
        panelQuiz.setLayout(panelQuizLayout);
        panelQuizLayout.setHorizontalGroup(
            panelQuizLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelQuizLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelQuizLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelQuizAns, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelQuizText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelQuizLayout.setVerticalGroup(
            panelQuizLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelQuizLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelQuizText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelQuizAns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(panelQuiz, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 980, 540));

        panelNote.setBackground(new java.awt.Color(255, 255, 255));
        panelNote.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelNoteTopBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panelNoteTopBar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnNotesBack.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        btnNotesBack.setText("BACK");
        btnNotesBack.addActionListener(this::btnNotesBackActionPerformed);
        panelNoteTopBar.add(btnNotesBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 10, 90, 80));

        panelNotesTitle.setBackground(new java.awt.Color(255, 255, 255));
        panelNotesTitle.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panelNotesTitle.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbNotesTitle.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        lbNotesTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbNotesTitle.setText("NOTES : SECTION MENU");
        panelNotesTitle.add(lbNotesTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 430, 60));

        panelNoteTopBar.add(panelNotesTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 460, 80));

        panelNote.add(panelNoteTopBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 970, 100));

        scrollPanelNotes.setBackground(new java.awt.Color(255, 255, 255));

        panelNotes.setBackground(new java.awt.Color(255, 255, 255));
        panelNotes.setPreferredSize(new java.awt.Dimension(958, 600));
        panelNotes.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelNotesLeft.setBackground(new java.awt.Color(51, 51, 51));
        panelNotesLeft.setToolTipText("");
        panelNotesLeft.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbSectionTitle1.setFont(new java.awt.Font("Perpetua Titling MT", 1, 18)); // NOI18N
        lbSectionTitle1.setForeground(new java.awt.Color(255, 255, 255));
        lbSectionTitle1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSectionTitle1.setText("Chapter 1");
        panelNotesLeft.add(lbSectionTitle1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 160, 60));

        lbSectionTitle2.setFont(new java.awt.Font("Perpetua Titling MT", 1, 18)); // NOI18N
        lbSectionTitle2.setForeground(new java.awt.Color(255, 255, 255));
        lbSectionTitle2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSectionTitle2.setText("Chapter 1");
        panelNotesLeft.add(lbSectionTitle2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 160, 60));

        lbSectionTitle3.setFont(new java.awt.Font("Perpetua Titling MT", 1, 18)); // NOI18N
        lbSectionTitle3.setForeground(new java.awt.Color(255, 255, 255));
        lbSectionTitle3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSectionTitle3.setText("Chapter 1");
        panelNotesLeft.add(lbSectionTitle3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 160, 60));

        lbSectionTitle4.setFont(new java.awt.Font("Perpetua Titling MT", 1, 18)); // NOI18N
        lbSectionTitle4.setForeground(new java.awt.Color(255, 255, 255));
        lbSectionTitle4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSectionTitle4.setText("Chapter 1");
        panelNotesLeft.add(lbSectionTitle4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 160, 60));

        lbSectionTitle5.setFont(new java.awt.Font("Perpetua Titling MT", 1, 18)); // NOI18N
        lbSectionTitle5.setForeground(new java.awt.Color(255, 255, 255));
        lbSectionTitle5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSectionTitle5.setText("Chapter 1");
        panelNotesLeft.add(lbSectionTitle5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, 160, 60));

        lbSectionTitle6.setFont(new java.awt.Font("Perpetua Titling MT", 1, 18)); // NOI18N
        lbSectionTitle6.setForeground(new java.awt.Color(255, 255, 255));
        lbSectionTitle6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSectionTitle6.setText("Chapter 1");
        panelNotesLeft.add(lbSectionTitle6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 160, 60));

        lbSectionTitle7.setFont(new java.awt.Font("Perpetua Titling MT", 1, 18)); // NOI18N
        lbSectionTitle7.setForeground(new java.awt.Color(255, 255, 255));
        lbSectionTitle7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSectionTitle7.setText("Chapter 1");
        panelNotesLeft.add(lbSectionTitle7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 500, 160, 60));

        panelNotes.add(panelNotesLeft, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 160, 590));

        panelNotesRight.setToolTipText("");
        panelNotesRight.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnSection1.setFont(new java.awt.Font("Century", 1, 24)); // NOI18N
        btnSection1.setText("btnSection");
        btnSection1.addActionListener(this::btnSection1ActionPerformed);
        panelNotesRight.add(btnSection1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 500, 690, 60));

        btnSection2.setFont(new java.awt.Font("Century", 1, 24)); // NOI18N
        btnSection2.setText("btnSection");
        btnSection2.addActionListener(this::btnSection2ActionPerformed);
        panelNotesRight.add(btnSection2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 690, 60));

        btnSection3.setFont(new java.awt.Font("Century", 1, 24)); // NOI18N
        btnSection3.setText("btnSection");
        btnSection3.addActionListener(this::btnSection3ActionPerformed);
        panelNotesRight.add(btnSection3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 690, 60));

        btnSection4.setFont(new java.awt.Font("Century", 1, 24)); // NOI18N
        btnSection4.setText("btnSection");
        btnSection4.addActionListener(this::btnSection4ActionPerformed);
        panelNotesRight.add(btnSection4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 690, 60));

        btnSection5.setFont(new java.awt.Font("Century", 1, 24)); // NOI18N
        btnSection5.setText("btnSection");
        btnSection5.addActionListener(this::btnSection5ActionPerformed);
        panelNotesRight.add(btnSection5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 690, 60));

        btnSection6.setFont(new java.awt.Font("Century", 1, 24)); // NOI18N
        btnSection6.setText("btnSection");
        btnSection6.addActionListener(this::btnSection6ActionPerformed);
        panelNotesRight.add(btnSection6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 690, 60));

        btnSection7.setFont(new java.awt.Font("Century", 1, 24)); // NOI18N
        btnSection7.setText("btnSection");
        btnSection7.addActionListener(this::btnSection7ActionPerformed);
        panelNotesRight.add(btnSection7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, 690, 60));

        panelNotes.add(panelNotesRight, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, 740, 590));

        scrollPanelNotes.setViewportView(panelNotes);

        panelNote.add(scrollPanelNotes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 970, 430));

        getContentPane().add(panelNote, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 540));

        panelSection.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelNotesSectionBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panelNotesSectionBar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnSectionBack.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        btnSectionBack.setText("BACK");
        btnSectionBack.addActionListener(this::btnSectionBackActionPerformed);
        panelNotesSectionBar.add(btnSectionBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 10, 90, 80));

        panelNotesSection.setBackground(new java.awt.Color(255, 255, 255));
        panelNotesSection.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panelNotesSection.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbSection.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        lbSection.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbSection.setText("NOTES : ");
        panelNotesSection.add(lbSection, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 430, 60));

        panelNotesSectionBar.add(panelNotesSection, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 460, 80));

        panelSection.add(panelNotesSectionBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 970, 100));

        txtSection.setColumns(20);
        txtSection.setRows(5);
        jScrollPane2.setViewportView(txtSection);

        panelSection.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 970, 430));

        getContentPane().add(panelSection, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 540));

        panelSummary.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelEndWords.setBackground(new java.awt.Color(255, 255, 255));

        txtSummary.setColumns(20);
        txtSummary.setFont(new java.awt.Font("Century", 0, 18)); // NOI18N
        txtSummary.setRows(5);
        txtSummary.setText("You should work harder...");
        jScrollPane3.setViewportView(txtSummary);

        javax.swing.GroupLayout panelEndWordsLayout = new javax.swing.GroupLayout(panelEndWords);
        panelEndWords.setLayout(panelEndWordsLayout);
        panelEndWordsLayout.setHorizontalGroup(
            panelEndWordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEndWordsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelEndWordsLayout.setVerticalGroup(
            panelEndWordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEndWordsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 502, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelSummary.add(panelEndWords, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 10, 430, 520));

        panelSummaryLeft.setBackground(new java.awt.Color(255, 255, 255));
        panelSummaryLeft.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbYourScore.setFont(new java.awt.Font("Century", 0, 36)); // NOI18N
        lbYourScore.setText("Your Score:");
        panelSummaryLeft.add(lbYourScore, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 130, -1, 85));

        lbSummaryScore.setFont(new java.awt.Font("Century", 3, 48)); // NOI18N
        lbSummaryScore.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbSummaryScore.setText("0 / 10");

        javax.swing.GroupLayout panelSummaryScoreLayout = new javax.swing.GroupLayout(panelSummaryScore);
        panelSummaryScore.setLayout(panelSummaryScoreLayout);
        panelSummaryScoreLayout.setHorizontalGroup(
            panelSummaryScoreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSummaryScoreLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbSummaryScore, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelSummaryScoreLayout.setVerticalGroup(
            panelSummaryScoreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelSummaryScoreLayout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addComponent(lbSummaryScore, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelSummaryLeft.add(panelSummaryScore, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 230, -1, -1));

        btnSummaryMenu.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        btnSummaryMenu.setText("Back To Menu");
        panelSummaryLeft.add(btnSummaryMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 350, 160, 100));

        btnQuizAgian.setFont(new java.awt.Font("Century", 1, 18)); // NOI18N
        btnQuizAgian.setText("Quiz Agian!");
        panelSummaryLeft.add(btnQuizAgian, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 350, 160, 100));

        panelSummary.add(panelSummaryLeft, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 510, 520));

        getContentPane().add(panelSummary, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuizBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuizBackActionPerformed
        changePanel(0);
    }//GEN-LAST:event_btnQuizBackActionPerformed

    private void btnSectionBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSectionBackActionPerformed
        changePanel(2);
    }//GEN-LAST:event_btnSectionBackActionPerformed

    private void btnNotesBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNotesBackActionPerformed
        changePanel(0);
    }//GEN-LAST:event_btnNotesBackActionPerformed

    private void btnSection2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSection2ActionPerformed
        changePanel(3);
    }//GEN-LAST:event_btnSection2ActionPerformed

    private void btnSection3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSection3ActionPerformed
        changePanel(3);
    }//GEN-LAST:event_btnSection3ActionPerformed

    private void btnSection4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSection4ActionPerformed
        changePanel(3);
    }//GEN-LAST:event_btnSection4ActionPerformed

    private void btnSection5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSection5ActionPerformed
        changePanel(3);
    }//GEN-LAST:event_btnSection5ActionPerformed

    private void btnSection6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSection6ActionPerformed
        changePanel(3);
    }//GEN-LAST:event_btnSection6ActionPerformed

    private void btnSection7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSection7ActionPerformed
        changePanel(3);
    }//GEN-LAST:event_btnSection7ActionPerformed

    private void btnSection1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSection1ActionPerformed
        changePanel(3);
    }//GEN-LAST:event_btnSection1ActionPerformed

    private void btnQuizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuizActionPerformed
        changePanel(1);
    }//GEN-LAST:event_btnQuizActionPerformed

    private void btnNotesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNotesActionPerformed
        changePanel(2);
    }//GEN-LAST:event_btnNotesActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ASZStudyHelper().setVisible(true));

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnA;
    private javax.swing.JButton btnB;
    private javax.swing.JButton btnC;
    private javax.swing.JButton btnD;
    private javax.swing.JButton btnNotes;
    private javax.swing.JButton btnNotesBack;
    private javax.swing.JButton btnQuiz;
    private javax.swing.JButton btnQuizAgian;
    private javax.swing.JButton btnQuizBack;
    private javax.swing.JButton btnSection1;
    private javax.swing.JButton btnSection2;
    private javax.swing.JButton btnSection3;
    private javax.swing.JButton btnSection4;
    private javax.swing.JButton btnSection5;
    private javax.swing.JButton btnSection6;
    private javax.swing.JButton btnSection7;
    private javax.swing.JButton btnSectionBack;
    private javax.swing.JButton btnSummaryMenu;
    private javax.swing.JButton jButton2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lbNotesTitle;
    private javax.swing.JLabel lbSection;
    private javax.swing.JLabel lbSectionTitle1;
    private javax.swing.JLabel lbSectionTitle2;
    private javax.swing.JLabel lbSectionTitle3;
    private javax.swing.JLabel lbSectionTitle4;
    private javax.swing.JLabel lbSectionTitle5;
    private javax.swing.JLabel lbSectionTitle6;
    private javax.swing.JLabel lbSectionTitle7;
    private javax.swing.JLabel lbSummaryScore;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JLabel lbYourScore;
    private javax.swing.JPanel panelEndWords;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelNote;
    private javax.swing.JPanel panelNoteTopBar;
    private javax.swing.JPanel panelNotes;
    private javax.swing.JPanel panelNotesLeft;
    private javax.swing.JPanel panelNotesRight;
    private javax.swing.JPanel panelNotesSection;
    private javax.swing.JPanel panelNotesSectionBar;
    private javax.swing.JPanel panelNotesTitle;
    private javax.swing.JPanel panelQuiz;
    private javax.swing.JPanel panelQuizAns;
    private javax.swing.JPanel panelQuizText;
    private javax.swing.JPanel panelSection;
    private javax.swing.JPanel panelSummary;
    private javax.swing.JPanel panelSummaryLeft;
    private javax.swing.JPanel panelSummaryScore;
    private javax.swing.JScrollPane scrollPanelNotes;
    private javax.swing.JTextArea txtSection;
    private javax.swing.JTextArea txtSummary;
    // End of variables declaration//GEN-END:variables
}
