package com.game.spaceshooter.application.port;

@FunctionalInterface
public interface FrameUpdater {
    void update(double deltaTime);
}
