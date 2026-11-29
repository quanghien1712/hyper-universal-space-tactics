package com.game.spaceshooter.domain.port;

public interface Poolable {
    void onRelease();
    void setActive(boolean active);
    boolean isActive();
}
