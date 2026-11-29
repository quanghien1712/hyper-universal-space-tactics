package com.game.spaceshooter.presentation.ui;

import com.game.spaceshooter.infrastructure.config.GameConfig;
import com.game.spaceshooter.presentation.input.KeyBoardInputs;
import com.game.spaceshooter.presentation.input.MouseInputs;
import com.game.spaceshooter.presentation.state.StateManager;

import java.awt.*;
import java.util.Objects;
import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private final KeyBoardInputs keyboardInputs;
    private final StateManager stateManager;

    public GamePanel(StateManager stateManager, KeyBoardInputs keyboardInputs, MouseInputs mouseInputs) {
        this.stateManager = Objects.requireNonNull(stateManager, "stateManager is required");
        this.keyboardInputs = Objects.requireNonNull(keyboardInputs, "keyboardInputs is required");
        Objects.requireNonNull(mouseInputs, "mouseInputs is required");
        setDefaultPanel();
        addKeyListener(keyboardInputs);
        addMouseListener(mouseInputs);
        addMouseMotionListener(mouseInputs);
    }

    public void initWindow() {
        requestFocus();
    }

    private void setDefaultPanel() {
        setPreferredSize(new Dimension(GameConfig.PANEL_WIDTH, GameConfig.PANEL_HEIGHT));
        setDoubleBuffered(true);
    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2D = (Graphics2D) g;
        super.paintComponent(g2D);
        stateManager.render(g2D);
    }

    public void windowFocusLost() {
        keyboardInputs.clearKeyPressed();
    }
}
