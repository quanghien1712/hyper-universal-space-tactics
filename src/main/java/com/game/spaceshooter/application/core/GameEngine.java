package com.game.spaceshooter.application.core;

import com.game.spaceshooter.application.port.FrameRenderer;
import com.game.spaceshooter.application.port.FrameUpdater;
import com.game.spaceshooter.infrastructure.config.GameConfig;

import java.util.Objects;

public class GameEngine implements Runnable{
    private volatile boolean running = true;
    private final FrameUpdater updater;
    private final FrameRenderer renderer;
    private final Thread gameThread;

    public GameEngine(FrameUpdater updater, FrameRenderer renderer) {
        this.updater = Objects.requireNonNull(updater, "updater is required");
        this.renderer = Objects.requireNonNull(renderer, "renderer is required");
        gameThread = new Thread(this, "shooting-game-loop");
    }

    public void start() {
        gameThread.start();
    }

    @Override
    public void run() {
        double timePerFrame = 1_000_000_000.0 / GameConfig.FPS;
        double timePerUpdate = 1_000_000_000.0 / GameConfig.UPS;
        long lastTime = System.nanoTime();
        double deltaF = 0;
        double deltaU = 0;
        try {
            while (running && !Thread.currentThread().isInterrupted()) {
                long currentTime = System.nanoTime();
                long elapsed = currentTime - lastTime;
                deltaF += elapsed / timePerFrame;
                deltaU += elapsed / timePerUpdate;
                lastTime = currentTime;
                if (deltaU >= 1) {
                    updater.update(timePerUpdate / 1_000_000_000.0);
                    deltaU--;
                }
                if (!running || Thread.currentThread().isInterrupted()) break;
                if (deltaF >= 1) {
                    renderer.requestRender();
                    deltaF--;
                }
                if (deltaF < 1 && deltaU < 1) {
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        } finally {
            running = false;
        }
    }

    public void stop() {
        running = false;
        gameThread.interrupt();
    }
}
