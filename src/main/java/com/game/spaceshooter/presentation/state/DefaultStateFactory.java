package com.game.spaceshooter.presentation.state;

import com.game.spaceshooter.application.port.AudioService;
import com.game.spaceshooter.presentation.controller.GameFlowController;
import com.game.spaceshooter.presentation.input.KeyBoardInputs;
import com.game.spaceshooter.presentation.input.MouseInputs;

import java.util.Objects;

public class DefaultStateFactory implements StateFactory {
    private final KeyBoardInputs keyboard;
    private final MouseInputs mouse;
    private final AudioService audio;
    private GameFlowController actions;

    public DefaultStateFactory(KeyBoardInputs keyboard, MouseInputs mouse, AudioService audio) {
        this.keyboard = Objects.requireNonNull(keyboard, "keyboard is required");
        this.mouse = Objects.requireNonNull(mouse, "mouse is required");
        this.audio = Objects.requireNonNull(audio, "audio is required");
    }

    @Override
    public State create(GameState gameState, StateManager stateManager) {
        if (actions == null) actions = new GameFlowController(stateManager, audio);
        return switch (gameState) {
            case PLAYING -> new Playing(keyboard, mouse, stateManager, actions, audio);
            case MENU -> new Menu(mouse, actions);
            case PAUSED -> new PausedOverlay(mouse, actions);
            case GAME_OVER -> new GameOver(mouse, actions, stateManager);
        };
    }
}
