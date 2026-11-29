package com.game.spaceshooter;

import com.game.spaceshooter.application.core.GameEngine;
import com.game.spaceshooter.infrastructure.sound.SoundManager;
import com.game.spaceshooter.presentation.input.KeyBoardInputs;
import com.game.spaceshooter.presentation.input.MouseInputs;
import com.game.spaceshooter.presentation.state.DefaultStateFactory;
import com.game.spaceshooter.presentation.state.StateManager;
import com.game.spaceshooter.presentation.ui.GamePanel;
import com.game.spaceshooter.presentation.ui.GameWindow;


public class Main {
    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1");
        System.setProperty("sun.java2d.opengl", "true");
        startGame();
    }

    private static void startGame() {
        KeyBoardInputs keyboard = new KeyBoardInputs();
        MouseInputs mouse = new MouseInputs();
        StateManager states = new StateManager(new DefaultStateFactory(keyboard, mouse, SoundManager.getInstance()));
        GamePanel panel = new GamePanel(states, keyboard, mouse);
        GameEngine engine = new GameEngine(states::update, panel::repaint);
        new GameWindow(panel, engine::stop);
        panel.initWindow();
        engine.start();
    }
}
