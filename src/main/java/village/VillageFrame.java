package village;

import buildings.Building;
import buildings.Cleanliness;
import buildings.types.*;
import characters.Humanoid;
import characters.Npc;
import characters.creatures.Snowman;
import characters.creatures.werewolves.Werewolf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

// Swing MVC view/controller for the Santa's Village simulation
/** Represents VillageFrame in the Santa's Village simulation. */
public class VillageFrame extends JFrame implements VillageObserver {
    private final Village village;
    private final Santa santa;
    private final int maxActionsPerTurn;
    private final Deque<SantaCommand> undoStack = new ArrayDeque<>();
    private AutoPlayStrategy autoStrategy = new SmartAutoStrategy();

    private int currentTurn = 1;
    private int remainingActions;

    private final JLabel turnLabel = new JLabel();
    private final JLabel actionsLabel = new JLabel();
    private final JLabel clockLabel = new JLabel("⏱ 00:00");
    private final JProgressBar magicBar = new JProgressBar();
    private final JLabel advisorLabel = new JLabel();
    private final JPanel buildingsGrid = new JPanel(new GridLayout(0, 4, 10, 10));
    private final JTextArea logArea = new JTextArea(10, 40);
    private final JButton undoButton = new JButton("Annuler");
    private final JButton autoActionButton = new JButton("Auto-Action");
    private final JButton autoPlayButton = new JButton("▶ Play");
    private final JButton speedButton = new JButton("x1");
    private final JButton restartButton = new JButton("↻ Rejouer");
    private final JButton nextTurnButton = new JButton("Tour suivant >>");
    private final Timer autoPlayTimer;
    private final VillageClockThread clockThread;
    private final Runnable onRestart;
    private int elapsedSeconds = 0;
    private int speedMultiplier = 1;

    /** Creates a new VillageFrame instance. */
    public VillageFrame(Village village, int maxActionsPerTurn) {
        this(village, maxActionsPerTurn, null);
    }

    /** Creates a new VillageFrame instance. */
    public VillageFrame(Village village, int maxActionsPerTurn, Runnable onRestart) {
        this.village = village;
        this.santa = village.getSanta();
        this.maxActionsPerTurn = maxActionsPerTurn;
        this.remainingActions = maxActionsPerTurn;
        this.onRestart = onRestart;
        this.village.addObserver(this);
        this.autoPlayTimer = new Timer(1100, e -> performAutoPlayTick());
        this.clockThread = new VillageClockThread(1000, () -> SwingUtilities.invokeLater(() -> {
            elapsedSeconds++;
            clockLabel.setText(String.format("⏱ %02d:%02d", elapsedSeconds / 60, elapsedSeconds % 60));
        }));
        this.clockThread.start();

        setTitle(village.getName() + " — Tableau de bord du Père Noël");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1340, 820);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout(8, 8));

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(createHeaderPanel(), BorderLayout.NORTH);
        topContainer.add(createAdvisorBanner(), BorderLayout.SOUTH);

        JSplitPane mainSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, createCenterPanel(), createLogPanel());
        mainSplit.setResizeWeight(0.72);
        mainSplit.setContinuousLayout(true);
        mainSplit.setOneTouchExpandable(true);
        mainSplit.setDividerSize(8);

        add(topContainer, BorderLayout.NORTH);
        add(mainSplit, BorderLayout.CENTER);

        log("Bienvenue ! Objectif : atteindre " + village.getVictoryThreshold()
                + " de magie en " + village.getMaxTurns() + " tours (défaite à " + village.getDefeatThreshold() + ").");
        refreshUI();
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout(12, 8));
        header.setBorder(new EmptyBorder(10, 12, 8, 12));
        header.setBackground(new Color(24, 48, 72));

        JPanel stats = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 4));
        stats.setOpaque(false);

        turnLabel.setForeground(Color.WHITE);
        turnLabel.setFont(turnLabel.getFont().deriveFont(Font.BOLD, 15f));

        actionsLabel.setForeground(new Color(255, 220, 120));
        actionsLabel.setFont(actionsLabel.getFont().deriveFont(Font.BOLD, 14f));

        clockLabel.setForeground(new Color(180, 225, 255));
        clockLabel.setFont(clockLabel.getFont().deriveFont(Font.BOLD, 13f));

        magicBar.setMinimum(0);
        magicBar.setMaximum(village.getVictoryThreshold());
        magicBar.setStringPainted(true);
        magicBar.setPreferredSize(new Dimension(250, 24));
        magicBar.setForeground(new Color(46, 160, 67));

        stats.add(turnLabel);
        stats.add(actionsLabel);
        stats.add(clockLabel);
        stats.add(magicBar);

        JPanel rightButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightButtons.setOpaque(false);

        undoButton.setFocusPainted(false);
        undoButton.addActionListener(e -> handleUndo());

        autoActionButton.setFocusPainted(false);
        autoActionButton.addActionListener(e -> handleAutoAction());

        autoPlayButton.setFocusPainted(false);
        autoPlayButton.setBackground(new Color(40, 115, 185));
        autoPlayButton.setForeground(Color.WHITE);
        autoPlayButton.addActionListener(e -> toggleAutoPlay());

        speedButton.setFocusPainted(false);
        speedButton.addActionListener(e -> toggleSpeed());

        JComboBox<String> strategyBox = new JComboBox<>(new String[]{"Auto: Optimale (IA)", "Auto: Prudent", "Auto: Rapide"});
        strategyBox.addActionListener(e -> {
            autoStrategy = switch (strategyBox.getSelectedIndex()) {
                case 0 -> new SmartAutoStrategy();
                case 1 -> new BalancedAutoStrategy();
                default -> new SpeedrunAutoStrategy();
            };
        });

        restartButton.setFocusPainted(false);
        restartButton.setEnabled(onRestart != null);
        restartButton.addActionListener(e -> restartGame());

        JButton helpButton = new JButton("? Règles");
        helpButton.setFocusPainted(false);
        helpButton.addActionListener(e -> showHelpDialog());

        nextTurnButton.setFont(nextTurnButton.getFont().deriveFont(Font.BOLD, 13f));
        nextTurnButton.setBackground(new Color(185, 45, 45));
        nextTurnButton.setForeground(Color.WHITE);
        nextTurnButton.setFocusPainted(false);
        nextTurnButton.addActionListener(e -> advanceTurn());

        rightButtons.add(undoButton);
        rightButtons.add(strategyBox);
        rightButtons.add(autoActionButton);
        rightButtons.add(autoPlayButton);
        rightButtons.add(speedButton);
        rightButtons.add(restartButton);
        rightButtons.add(helpButton);
        rightButtons.add(nextTurnButton);

        header.add(stats, BorderLayout.CENTER);
        header.add(rightButtons, BorderLayout.EAST);
        return header;
    }

    private JPanel createAdvisorBanner() {
        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(new Color(255, 248, 220));
        banner.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 200, 140)),
                new EmptyBorder(6, 12, 6, 12)
        ));
        advisorLabel.setFont(advisorLabel.getFont().deriveFont(Font.BOLD, 12f));
        advisorLabel.setForeground(new Color(90, 60, 10));
        banner.add(advisorLabel, BorderLayout.CENTER);
        return banner;
    }

    private JScrollPane createCenterPanel() {
        buildingsGrid.setBorder(new EmptyBorder(10, 12, 10, 12));
        buildingsGrid.setBackground(new Color(238, 242, 246));
        JScrollPane scroll = new JScrollPane(buildingsGrid);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    private JPanel createLogPanel() {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.setBorder(new EmptyBorder(0, 12, 10, 12));

        JLabel title = new JLabel("Journal du village :");
        title.setFont(title.getFont().deriveFont(Font.BOLD));

        logArea.setEditable(false);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(logArea);

        panel.setPreferredSize(new Dimension(100, 190));
        panel.setMinimumSize(new Dimension(100, 90));
        panel.add(title, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void refreshUI() {
        int magic = village.calculateTotalMagic();
        turnLabel.setText("Tour " + Math.min(currentTurn, village.getMaxTurns()) + " / " + village.getMaxTurns());
        actionsLabel.setText("Actions : " + remainingActions + " / " + maxActionsPerTurn);
        magicBar.setValue(Math.min(magic, village.getVictoryThreshold()));
        magicBar.setString("Magie : " + magic + " / " + village.getVictoryThreshold());
        advisorLabel.setText("Objectif : " + village.getVictoryThreshold()
                + " magie   |   Conseil : " + computeAdvice());

        buildingsGrid.removeAll();
        for (Building building : village.getBuildings()) {
            buildingsGrid.add(createBuildingCard(building));
        }
        buildingsGrid.revalidate();
        buildingsGrid.repaint();

        if (village.isGameOver() || currentTurn > village.getMaxTurns()) {
            nextTurnButton.setEnabled(false);
            autoActionButton.setEnabled(false);
        } else {
            autoActionButton.setEnabled(remainingActions > 0);
        }
        undoButton.setEnabled(!undoStack.isEmpty() && !village.isGameOver() && currentTurn <= village.getMaxTurns());
    }

    @Override
    /** Executes onVillageUpdated. */
    public void onVillageUpdated(Village updatedVillage) {
        SwingUtilities.invokeLater(this::refreshUI);
    }

    private String computeAdvice() {
        if (remainingActions <= 0) {
            return "Plus d'actions ce tour — cliquez sur « Tour suivant >> » !";
        }
        for (Building b : village.getBuildings()) {
            boolean hasWolf = false;
            boolean hasHumanoid = false;
            for (Npc p : b.getCharacters()) {
                if (p instanceof Werewolf) hasWolf = true;
                if (p instanceof Humanoid) hasHumanoid = true;
                if (p instanceof Snowman snowman && !b.isOpen() && snowman.getFreshness() <= 40) {
                    return p.getName() + " fond dans " + village.getBuildingName(b) + " ! Transférez-le vers AireDeJeux ou Enclos.";
                }
                if (p.getFatigue() >= 75) {
                    return p.getName() + " est épuisé(e) (" + p.getFatigue() + "%) -> envoyez-le au Chalet ou Enclos.";
                }
                if (p.getHunger() >= 75) {
                    return p.getName() + " a très faim (" + p.getHunger() + "%) -> envoyez-le à la Confiserie.";
                }
            }
            if (hasWolf && hasHumanoid) {
                return "DANGER dans " + village.getBuildingName(b) + " : séparez le Lycanthrope des humanoïdes !";
            }
            if (b.canBeMaintained()) {
                return village.getBuildingName(b) + " est sale et vide -> cliquez sur « Nettoyer ».";
            }
        }
        return "Tout va bien ! Envoyez vos personnages travailler/se divertir pour gagner de la magie, ou passez au tour suivant.";
    }

    private JPanel createBuildingCard(Building building) {
        Color borderColor = getCardHighlightColor(building);
        JPanel card = new JPanel(new BorderLayout(6, 6));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(borderColor, 2, true),
                new EmptyBorder(8, 8, 8, 8)
        ));

        String titleText = village.getBuildingName(building)
                + " (" + building.getCharacters().size() + "/" + building.getCapacity() + ")";
        JLabel title = new JLabel(titleText);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 13f));

        JLabel stateLabel = new JLabel(building.getCleanliness().name());
        stateLabel.setForeground(colorForCleanliness(building.getCleanliness()));
        stateLabel.setFont(stateLabel.getFont().deriveFont(Font.BOLD, 11f));

        JLabel roleLabel = new JLabel(getBuildingRole(building));
        roleLabel.setForeground(new Color(95, 105, 115));
        roleLabel.setFont(roleLabel.getFont().deriveFont(Font.ITALIC, 11f));

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.add(title, BorderLayout.WEST);
        topRow.add(stateLabel, BorderLayout.EAST);

        JPanel headerBox = new JPanel(new BorderLayout(0, 2));
        headerBox.setOpaque(false);
        headerBox.add(topRow, BorderLayout.NORTH);
        headerBox.add(roleLabel, BorderLayout.SOUTH);

        DefaultListModel<String> model = new DefaultListModel<>();
        if (building.getCharacters().isEmpty()) {
            model.addElement("(vide)");
        } else {
            for (Npc p : building.getCharacters()) {
                model.addElement(formatCharacterLine(p, building));
            }
        }
        JList<String> list = new JList<>(model);
        list.setVisibleRowCount(4);
        list.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 2));
        buttons.setOpaque(false);

        JButton inspectBtn = new JButton("Examiner");
        JButton cleanBtn = new JButton("Nettoyer");
        JButton moveBtn = new JButton("Transférer");

        boolean canAct = remainingActions > 0 && !village.isGameOver() && currentTurn <= village.getMaxTurns();
        inspectBtn.setEnabled(canAct);
        cleanBtn.setEnabled(canAct && building.canBeMaintained());
        moveBtn.setEnabled(canAct && !building.getCharacters().isEmpty());

        inspectBtn.addActionListener(e -> handleExamine(building));
        cleanBtn.addActionListener(e -> handleClean(building));
        moveBtn.addActionListener(e -> handleTransfer(building));

        buttons.add(inspectBtn);
        buttons.add(cleanBtn);
        buttons.add(moveBtn);

        card.add(headerBox, BorderLayout.NORTH);
        card.add(new JScrollPane(list), BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        return card;
    }

    private String formatCharacterLine(Npc p, Building building) {
        StringBuilder sb = new StringBuilder();
        sb.append(p.getName())
                .append(" (").append(p.getClass().getSimpleName()).append(") ")
                .append("Magie ").append(p.getMagic())
                .append(" | Faim ").append(p.getHunger()).append("%")
                .append(" | Fat ").append(p.getFatigue()).append("%");
        if (!p.isAlive()) sb.append(" [MORT]");
        if (p.getHunger() >= 75) sb.append(" [FAIM!]");
        if (p.getFatigue() >= 75) sb.append(" [EPUISE!]");
        if (p instanceof Snowman s && !building.isOpen() && s.getFreshness() <= 40) {
            sb.append(" [FOND!]");
        }
        return sb.toString();
    }

    private String getBuildingRole(Building building) {
        if (building instanceof Workshop) return "Travail Lutins/Fées (+magie, -énergie)";
        if (building instanceof PostOffice) return "Travail Elfes postiers (+magie, -énergie)";
        if (building instanceof CandyShop) return "Restauration (réduit la faim)";
        if (building instanceof Chalet) return "Repos Humanoïdes (non mixte)";
        if (building instanceof Enclosure) return "Repos Créatures (1 espèce, " + (building.isOpen() ? "ouvert" : "fermé") + ")";
        if (building instanceof Shop) return "Divertissement Humanoïdes (+magie)";
        if (building instanceof Playground) return "Divertissement & Extérieur ouvert (frais)";
        if (building instanceof MagicSchool) return "Êtres fantastiques (+magie)";
        if (building instanceof Storage) return "Stock de nourriture";
        if (building instanceof ClockTower) return "Tour de l'horloge (unique)";
        if (building instanceof SantaHouse) return "Maison du Père Noël (unique)";
        return "Bâtiment";
    }

    private Color getCardHighlightColor(Building building) {
        if (building.getCleanliness() == Cleanliness.BAD) {
            return new Color(207, 34, 46);
        }
        for (Npc p : building.getCharacters()) {
            if (p.getHunger() >= 75 || p.getFatigue() >= 75) {
                return new Color(210, 153, 34);
            }
        }
        return colorForCleanliness(building.getCleanliness());
    }

    private Color colorForCleanliness(Cleanliness cleanliness) {
        return switch (cleanliness) {
            case GOOD -> new Color(46, 160, 67);
            case FAIR -> new Color(210, 153, 34);
            case BAD -> new Color(207, 34, 46);
        };
    }

    private void showHelpDialog() {
        String rules = """
                COMMENT JOUER AU VILLAGE DU PÈRE NOËL :

                - Objectif : atteindre %d de magie totale en %d tours maximum.
                - Chaque tour, vous avez %d actions en tant que Père Noël :
                  1. Transférer : déplacer un personnage vers un autre bâtiment.
                  2. Nettoyer : entretenir un bâtiment SALE (MAUVAIS) et VIDE.
                  3. Examiner : voir les détails complets d'un bâtiment.

                RÔLES DES BÂTIMENTS :
                - Atelier / BureauPoste / EcoleMagie / Boutique : génèrent de la magie, mais fatiguent et donnent faim.
                - Confiserie : nourrit tous les personnages (baisse la faim).
                - Chalet : repose les humanoïdes (non mixte : hommes et femmes séparés).
                - Enclos : repose les créatures (1 seule espèce par enclos).
                - AireDeJeux : extérieur ouvert (garde les BonhommeDeNeige au frais).

                DANGERS À SURVEILLER :
                - À 100%% de faim ou de fatigue, un personnage meurt !
                - Ne laissez pas de Lycanthrope avec des humanoïdes !
                """.formatted(village.getVictoryThreshold(), village.getMaxTurns(), maxActionsPerTurn);

        JOptionPane.showMessageDialog(this, rules, "Règles du jeu", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleExamine(Building building) {
        if (remainingActions <= 0) return;
        String details = captureConsole(() -> santa.examineBuilding(building));
        remainingActions--;
        log("[Père Noël] Examen de " + village.getBuildingName(building));
        JOptionPane.showMessageDialog(this, details,
                village.getBuildingName(building), JOptionPane.INFORMATION_MESSAGE);
        refreshUI();
    }

    private void handleClean(Building building) {
        if (remainingActions <= 0) return;
        String name = village.getBuildingName(building);
        if (santa.requestMaintenance(building)) {
            remainingActions--;
            log("[Père Noël] " + name + " a été nettoyé !");
        } else {
            log("[Père Noël] Impossible de nettoyer " + name + " (doit être sale et vide).");
        }
        refreshUI();
    }

    private void handleTransfer(Building origin) {
        if (remainingActions <= 0 || origin.getCharacters().isEmpty()) return;

        List<Npc> occupants = origin.getCharacters();
        String[] charNames = occupants.stream()
                .map(p -> p.getName() + " (" + p.getClass().getSimpleName()
                        + " — Faim " + p.getHunger() + "%, Fat " + p.getFatigue() + "%)")
                .toArray(String[]::new);

        String chosenChar = (String) JOptionPane.showInputDialog(
                this, "Quel personnage déplacer ?", "Transférer",
                JOptionPane.QUESTION_MESSAGE, null, charNames, charNames[0]);
        if (chosenChar == null) return;

        int charIdx = List.of(charNames).indexOf(chosenChar);
        Npc character = occupants.get(charIdx);

        List<Building> targets = village.getBuildings().stream()
                .filter(b -> b != origin && b.getCapacity() > 0)
                .toList();
        if (targets.isEmpty()) {
            return;
        }
        String[] targetNames = targets.stream()
                .map(b -> village.getBuildingName(b) + " [" + getBuildingRole(b) + "] ("
                        + b.getCharacters().size() + "/" + b.getCapacity() + ")")
                .toArray(String[]::new);

        String chosenTarget = (String) JOptionPane.showInputDialog(
                this, "Vers quel bâtiment ?", "Destination",
                JOptionPane.QUESTION_MESSAGE, null, targetNames, targetNames[0]);
        if (chosenTarget == null) return;

        int targetIdx = List.of(targetNames).indexOf(chosenTarget);
        Building destination = targets.get(targetIdx);

        SantaCommand command = new TransferCommand(santa, village, character, origin, destination);
        if (command.execute()) {
            undoStack.push(command);
            remainingActions--;
            log("[Père Noël] " + command.getDescription());
        } else {
            JOptionPane.showMessageDialog(this,
                    "Transfert refusé par " + village.getBuildingName(destination) + " (règles d'admission ou capacité).",
                    "Transfert refusé", JOptionPane.WARNING_MESSAGE);
        }
        refreshUI();
    }

    private void handleUndo() {
        if (undoStack.isEmpty() || village.isGameOver() || currentTurn > village.getMaxTurns()) {
            return;
        }
        SantaCommand last = undoStack.pop();
        last.undo();
        remainingActions = Math.min(maxActionsPerTurn, remainingActions + 1);
        log("[Annuler] Action annulée : " + last.getDescription());
        refreshUI();
    }

    private void handleAutoAction() {
        if (remainingActions <= 0 || village.isGameOver() || currentTurn > village.getMaxTurns()) {
            return;
        }
        SantaCommand command = autoStrategy.chooseNextAction(village, santa);
        if (command == null) {
            log("[Auto - " + autoStrategy.getName() + "] Aucune action utile restante ce tour.");
            return;
        }
        if (command.execute()) {
            undoStack.push(command);
            remainingActions--;
            log("[Auto - " + autoStrategy.getName() + "] " + command.getDescription());
        } else {
            log("[Auto - " + autoStrategy.getName() + "] Action refusée : " + command.getDescription());
        }
        refreshUI();
    }

    private void toggleAutoPlay() {
        if (autoPlayTimer.isRunning()) {
            stopAutoPlay();
            log("[Mode Auto] Mis en pause par le joueur.");
        } else {
            if (village.isGameOver() || currentTurn > village.getMaxTurns()) {
                return;
            }
            autoPlayButton.setText("⏸ Pause");
            autoPlayButton.setBackground(new Color(200, 120, 30));
            log("[Mode Auto] Démarré (" + autoStrategy.getName() + ", x" + speedMultiplier + ").");
            autoPlayTimer.start();
        }
    }

    private void toggleSpeed() {
        speedMultiplier = (speedMultiplier == 1) ? 2 : 1;
        speedButton.setText("x" + speedMultiplier);
        autoPlayTimer.setDelay(speedMultiplier == 2 ? 550 : 1100);
        log("[Mode Auto] Vitesse réglée sur x" + speedMultiplier + ".");
    }

    private void stopAutoPlay() {
        if (autoPlayTimer.isRunning()) {
            autoPlayTimer.stop();
        }
        autoPlayButton.setText("▶ Play");
        autoPlayButton.setBackground(new Color(40, 115, 185));
    }

    private void performAutoPlayTick() {
        if (village.isGameOver() || currentTurn > village.getMaxTurns()) {
            stopAutoPlay();
            return;
        }
        if (remainingActions > 0) {
            SantaCommand command = autoStrategy.chooseNextAction(village, santa);
            if (command != null && command.execute()) {
                undoStack.push(command);
                remainingActions--;
                log("[Auto - " + autoStrategy.getName() + "] " + command.getDescription());
                refreshUI();
                return;
            }
            remainingActions = 0;
        }
        advanceTurn();
    }

    @Override
    /** Executes dispose. */
    public void dispose() {
        stopAutoPlay();
        clockThread.stopClock();
        super.dispose();
    }

    private void advanceTurn() {
        if (village.isGameOver() || currentTurn > village.getMaxTurns()) {
            return;
        }
        undoStack.clear();
        log("\n--- Fin du tour " + currentTurn + " ---");
        String output = captureConsole(() -> {
            village.updateWerewolfColony(currentTurn);
            village.runRandomEvents();
        });
        if (!output.isBlank()) {
            log(output.trim());
        }

        currentTurn++;
        remainingActions = maxActionsPerTurn;
        refreshUI();

        if (village.isVictory()) {
            stopAutoPlay();
            showEndGameDialog("Victoire",
                    "VICTOIRE ! Magie : " + village.calculateTotalMagic() + "\nLa tournée du Père Noël est lancée !",
                    JOptionPane.INFORMATION_MESSAGE);
        } else if (village.isDefeat()) {
            stopAutoPlay();
            showEndGameDialog("Défaite",
                    "DÉFAITE... La magie de Noël est tombée à " + village.calculateTotalMagic() + ".",
                    JOptionPane.ERROR_MESSAGE);
        } else if (currentTurn > village.getMaxTurns()) {
            stopAutoPlay();
            showEndGameDialog("Fin du temps",
                    "TEMPS ÉCOULÉ ! La nuit de Noël est arrivée avec " + village.calculateTotalMagic() + " de magie.",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void restartGame() {
        if (onRestart != null) {
            dispose();
            onRestart.run();
        }
    }

    private void showEndGameDialog(String title, String message, int messageType) {
        if (onRestart == null) {
            JOptionPane.showMessageDialog(this, message, title, messageType);
            return;
        }
        Object[] options = {"↻ Rejouer", "Fermer"};
        int choice = JOptionPane.showOptionDialog(
                this,
                message,
                title,
                JOptionPane.YES_NO_OPTION,
                messageType,
                null,
                options,
                options[0]
        );
        if (choice == JOptionPane.YES_OPTION) {
            restartGame();
        }
    }

    private String captureConsole(Runnable action) {
        PrintStream previous = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            action.run();
        } finally {
            System.setOut(previous);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
}
