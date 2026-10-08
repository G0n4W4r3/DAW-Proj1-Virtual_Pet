import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.net.URL;
import code.PetGame;

public class main {
    public static final String APP_TITLE = "Virtual Pets";
    public static final String MSG_APP_DESC = "<html><center>Adopta la teva mascota virtual, cuida-la i intenta mantenir les seves estadístiques equilibrades per evitar que mori!</center></html>";
    public static final String MSG_SELECT_TYPE = "Tipus de mascota:";
    public static final String MSG_ENTER_NAME = "Nom de la mascota (màx 20):";
    public static final String MSG_CREATE = "Crear Mascota";
    public static final String MSG_WELCOME = "BENVINGUT!";

    public static final String LBL_ENERGY = "Energia:";
    public static final String LBL_HYGIENE = "Higiene:";
    public static final String LBL_MOOD = "Ànim:";
    public static final String LBL_WEIGHT = "Pes:";

    public static final String BTN_SLEEP = "1. Dormir";
    public static final String BTN_PLAY = "2. Jugar";
    public static final String BTN_EAT = "3. Menjar";
    public static final String BTN_CLEAN = "4. Netejar";
    public static final String BTN_ATTACK = "5. Atacar";

    public static final String LBL_ATTACK_COUNT = "Atacs:";
    public static final String BTN_CONFIRM_ATTACK = "Atacar";
    public static final String BTN_CANCEL = "Cancel·lar";
    public static final String BTN_READOPT = "Adoptar una altra mascota";
    public static final String BTN_EXIT = "Sortir del joc";

    public static final String MSG_LOG_SLEEP = "%s ha dormit i ha recuperat energia!";
    public static final String MSG_LOG_PLAY = "%s s'ho ha passat molt bé jugant!";
    public static final String MSG_LOG_EAT = "%s ha menjat i està ple de forces!";
    public static final String MSG_LOG_CLEAN = "%s està ben net i polit!";
    public static final String MSG_LOG_ATTACK_WIN = "%s ha guanyat la baralla! Atributs augmentats.";
    public static final String MSG_LOG_ATTACK_LOSE = "%s ha perdut la baralla :(";
    public static final String MSG_RIP_TEMPLATE = "<html><center>D.E.P.<br>%s<br>-<br>%s</center></html>";
    
    public static final String APP_ICON_PATH = "source/collar.png";
    public static final String TOMBSTONE_PATH = "source/tombstone.png";

    private static final Color BG_DARK = new Color(50, 50, 50);
    private static final Color BG_MEDIUM = new Color(90, 90, 90);
    private static final Color BG_LIGHT = new Color(236, 236, 236);

    public enum PetOption {
        DOG("Gos", "DOG"), CAT("Gat", "CAT");

        private final String label, typeId;
        PetOption(String label, String typeId) { this.label = label; this.typeId = typeId; }
        public String getTypeId() { return typeId; }
        @Override public String toString() { return label; }
    }

    private static PetGame game;
    private static JFrame frame;
    private static Timer gameTimer;

    private static CardLayout rootCardLayout = new CardLayout();
    private static CardLayout gameActionsCardLayout = new CardLayout();
    private static JPanel rootContainer = new JPanel(rootCardLayout);
    private static JPanel gameActionsContainer = new JPanel(gameActionsCardLayout);

    private static JLabel gameNameLabel = createLabel("", 14, Font.BOLD, Color.BLACK);
    private static JLabel deathNameLabel = createLabel("", 18, Font.BOLD, Color.BLACK);
    private static JLabel logLabel = createLabel(MSG_WELCOME, 11, Font.ITALIC, new Color(60, 60, 60));
    private static JLabel ripLabel = createLabel("", 11, Font.BOLD, new Color(70, 70, 70));
    
    private static JLabel gameImageLabel = new JLabel();
    private static JLabel tombstoneLabel = new JLabel();

    private static JProgressBar energyBar = createColorBar(new Color(230, 126, 34));
    private static JProgressBar hygieneBar = createColorBar(new Color(46, 204, 113));
    private static JProgressBar moodBar = createColorBar(new Color(231, 76, 60));
    private static JProgressBar weightBar = createColorBar(new Color(52, 152, 219));

    public static void main(String[] args) {
        SwingUtilities.invokeLater(main::initApp);
    }

    private static void initApp() {
        frame = new JFrame(APP_TITLE);
        frame.setSize(300, 440);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        String iconPath = APP_ICON_PATH.startsWith("/") ? APP_ICON_PATH : "/" + APP_ICON_PATH;
        URL iconURL = main.class.getResource(iconPath);
        if (iconURL != null) {
            frame.setIconImage(new ImageIcon(iconURL).getImage());
        }

        rootContainer.add(createCreationPanel(), "CREATION");
        rootContainer.add(createGamePanel(), "GAME");
        rootContainer.add(createGameOverPanel(), "GAMEOVER");

        frame.add(rootContainer);
        showCreationScreen();
        frame.setVisible(true);
    }

    private static void stopTimer() {
        if (gameTimer != null) {
            gameTimer.stop();
            gameTimer = null;
        }
    }

    private static void showCreationScreen() {
        stopTimer();
        rootCardLayout.show(rootContainer, "CREATION");
    }

    private static JPanel createPanel(LayoutManager layout, int borderPadding) {
        JPanel p = new JPanel(layout);
        p.setBackground(BG_LIGHT);
        if (borderPadding > 0) p.setBorder(BorderFactory.createEmptyBorder(borderPadding, 12, borderPadding, 12));
        return p;
    }

    private static JLabel createLabel(String text, int size, int style, Color color) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", style, size));
        lbl.setForeground(color);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        return lbl;
    }

    private static JProgressBar createColorBar(Color color) {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setPreferredSize(new Dimension(130, 12));
        bar.setStringPainted(true);
        bar.setFont(new Font("SansSerif", Font.BOLD, 9));
        bar.setForeground(color);
        bar.setBackground(new Color(215, 215, 215));
        return bar;
    }

    private static JButton createGrayscaleButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(0, 22));
        btn.setFont(new Font("SansSerif", Font.PLAIN, 10));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        return btn;
    }

    private static JPanel createCreationPanel() {
        JPanel mainPanel = createPanel(new BorderLayout(5, 5), 10);
        JPanel topPanel = createPanel(null, 0);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel logoLabel = new JLabel();
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        updateLabelImage(logoLabel, APP_ICON_PATH, 110);

        JLabel descLabel = createLabel(MSG_APP_DESC, 10, Font.PLAIN, new Color(80, 80, 80));

        topPanel.add(logoLabel);
        topPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        topPanel.add(descLabel);
        topPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel formPanel = createPanel(null, 0);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        JComboBox<PetOption> typeCombo = new JComboBox<>(PetOption.values());
        typeCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));

        JTextField nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        applyMaxTextLength(nameField, 20);

        formPanel.add(createLabel(MSG_SELECT_TYPE, 11, Font.BOLD, Color.BLACK));
        formPanel.add(Box.createRigidArea(new Dimension(0, 3)));
        formPanel.add(typeCombo);
        formPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        formPanel.add(createLabel(MSG_ENTER_NAME, 11, Font.BOLD, Color.BLACK));
        formPanel.add(Box.createRigidArea(new Dimension(0, 3)));
        formPanel.add(nameField);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        JButton createBtn = createGrayscaleButton(MSG_CREATE, BG_DARK);
        createBtn.setPreferredSize(new Dimension(0, 26));
        createBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) return;

            stopTimer();
            PetOption selected = (PetOption) typeCombo.getSelectedItem();
            game = new PetGame(selected.getTypeId(), name);

            nameField.setText("");
            logLabel.setText(MSG_WELCOME);
            logLabel.setForeground(new Color(60, 60, 60));
            
            updateLabelImage(gameImageLabel, game.getImagePath(), 80);
            gameActionsCardLayout.show(gameActionsContainer, "MENU");

            refresh();
            rootCardLayout.show(rootContainer, "GAME");
            startGameLoop();
        });

        mainPanel.add(createBtn, BorderLayout.SOUTH);
        return mainPanel;
    }

    private static JPanel createGamePanel() {
        JPanel mainPanel = createPanel(new BorderLayout(5, 5), 8);
        mainPanel.add(gameNameLabel, BorderLayout.NORTH);

        JPanel centerPanel = createPanel(null, 0);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        JPanel statsPanel = createPanel(new GridLayout(4, 2, 4, 3), 0);
        statsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        addColoredBar(statsPanel, LBL_ENERGY, energyBar, new Color(180, 80, 0));
        addColoredBar(statsPanel, LBL_HYGIENE, hygieneBar, new Color(20, 130, 60));
        addColoredBar(statsPanel, LBL_MOOD, moodBar, new Color(180, 30, 30));
        addColoredBar(statsPanel, LBL_WEIGHT, weightBar, new Color(20, 100, 160));

        centerPanel.add(statsPanel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 6)));

        gameImageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(gameImageLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        centerPanel.add(logLabel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        gameActionsContainer.setBackground(BG_LIGHT);
        gameActionsContainer.add(createMainMenuPanel(), "MENU");
        gameActionsContainer.add(createAttackMenuPanel(), "ATTACK");

        mainPanel.add(gameActionsContainer, BorderLayout.SOUTH);
        return mainPanel;
    }

    private static JPanel createGameOverPanel() {
        JPanel mainPanel = createPanel(new BorderLayout(5, 5), 8);
        mainPanel.add(deathNameLabel, BorderLayout.NORTH);

        JPanel centerPanel = createPanel(null, 0);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        tombstoneLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        updateLabelImage(tombstoneLabel, TOMBSTONE_PATH, 110);
        centerPanel.add(tombstoneLabel);

        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(ripLabel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel actionsPanel = createPanel(new GridLayout(2, 1, 3, 3), 0);
        JButton readoptBtn = createGrayscaleButton(BTN_READOPT, BG_DARK);
        JButton exitBtn = createGrayscaleButton(BTN_EXIT, BG_MEDIUM);

        readoptBtn.addActionListener(e -> showCreationScreen());
        exitBtn.addActionListener(e -> System.exit(0));

        actionsPanel.add(readoptBtn);
        actionsPanel.add(exitBtn);

        mainPanel.add(actionsPanel, BorderLayout.SOUTH);
        return mainPanel;
    }

    private static JPanel createMainMenuPanel() {
        JPanel actionsPanel = createPanel(new GridLayout(5, 1, 3, 3), 0);

        addActionButton(actionsPanel, BTN_SLEEP, () -> { game.sleep(); updateLog(String.format(MSG_LOG_SLEEP, game.getName())); });
        addActionButton(actionsPanel, BTN_PLAY, () -> { game.play(); updateLog(String.format(MSG_LOG_PLAY, game.getName())); });
        addActionButton(actionsPanel, BTN_EAT, () -> { game.eat(); updateLog(String.format(MSG_LOG_EAT, game.getName())); });
        addActionButton(actionsPanel, BTN_CLEAN, () -> { game.clean(); updateLog(String.format(MSG_LOG_CLEAN, game.getName())); });

        JButton attackBtn = createGrayscaleButton(BTN_ATTACK, BG_MEDIUM);
        attackBtn.addActionListener(e -> gameActionsCardLayout.show(gameActionsContainer, "ATTACK"));
        actionsPanel.add(attackBtn);

        return actionsPanel;
    }

    private static JPanel createAttackMenuPanel() {
        JPanel panel = createPanel(new GridLayout(3, 1, 3, 3), 0);

        JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, null, 1));
        JFormattedTextField textField = ((JSpinner.DefaultEditor) spinner.getEditor()).getTextField();
        textField.setFont(new Font("SansSerif", Font.PLAIN, 10));
        ((NumberFormatter) textField.getFormatter()).setAllowsInvalid(false);

        JPanel btns = createPanel(new GridLayout(1, 2, 3, 3), 0);
        JButton confirmBtn = createGrayscaleButton(BTN_CONFIRM_ATTACK, BG_DARK);
        JButton cancelBtn = createGrayscaleButton(BTN_CANCEL, BG_MEDIUM);

        confirmBtn.addActionListener(e -> {
            try { spinner.commitEdit(); } catch (Exception ignored) {}
            int count = (int) spinner.getValue();
            boolean won = game.attack(count);
            updateLog(won ? String.format(MSG_LOG_ATTACK_WIN, game.getName()) : String.format(MSG_LOG_ATTACK_LOSE, game.getName()));
            gameActionsCardLayout.show(gameActionsContainer, "MENU");
        });

        cancelBtn.addActionListener(e -> gameActionsCardLayout.show(gameActionsContainer, "MENU"));

        btns.add(confirmBtn);
        btns.add(cancelBtn);

        panel.add(createLabel(LBL_ATTACK_COUNT, 10, Font.PLAIN, Color.BLACK));
        panel.add(spinner);
        panel.add(btns);

        return panel;
    }

    private static void applyMaxTextLength(JTextField field, int max) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override public void insertString(FilterBypass fb, int o, String s, AttributeSet a) throws BadLocationException {
                if (s != null && (fb.getDocument().getLength() + s.length()) <= max) super.insertString(fb, o, s, a);
            }
            @Override public void replace(FilterBypass fb, int o, int l, String s, AttributeSet a) throws BadLocationException {
                if (s != null && (fb.getDocument().getLength() - l + s.length()) <= max) super.replace(fb, o, l, s, a);
            }
        });
    }

    private static void updateLabelImage(JLabel label, String path, int size) {
        if (path == null || path.isEmpty()) {
            label.setIcon(null);
            return;
        }

        String resourcePath = path.startsWith("/") ? path : "/" + path;
        URL imgURL = main.class.getResource(resourcePath);

        if (imgURL != null) {
            ImageIcon originalIcon = new ImageIcon(imgURL);
            Image scaledImage = originalIcon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(scaledImage));
        } else {
            label.setIcon(null);
            System.err.println("Recurso de imagen no encontrado: " + resourcePath);
        }
    }

    private static void startGameLoop() {
        stopTimer();
        gameTimer = new Timer(2500, e -> {
            if (game != null) {
                game.applyPassiveDecay();
                refresh();
                checkStatus();
            }
        });
        gameTimer.start();
    }

    private static void addColoredBar(JPanel panel, String label, JProgressBar bar, Color textColor) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 10));
        lbl.setForeground(textColor);
        panel.add(lbl);
        panel.add(bar);
    }

    private static void addActionButton(JPanel panel, String text, Runnable action) {
        JButton btn = createGrayscaleButton(text, BG_MEDIUM);
        btn.addActionListener(e -> {
            action.run();
            refresh();
            checkStatus();
        });
        panel.add(btn);
    }

    private static void updateLog(String msg) {
        logLabel.setText(msg);
        refresh();
        checkStatus();
    }

    private static void checkStatus() {
        if (game != null && !game.isAlive()) {
            stopTimer();
            deathNameLabel.setText(game.getName());
            ripLabel.setText(game.getRipMessage(MSG_RIP_TEMPLATE));

            rootCardLayout.show(rootContainer, "GAMEOVER");
            rootContainer.revalidate();
            rootContainer.repaint();
        }
    }

    private static void refresh() {
        if (game != null) {
            gameNameLabel.setText(game.getName());
            energyBar.setValue(game.getEnergy());
            hygieneBar.setValue(game.getHygiene());
            moodBar.setValue(game.getMood());
            weightBar.setValue(game.getWeight());
        }
    }
}