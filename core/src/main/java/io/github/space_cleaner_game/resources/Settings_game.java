package io.github.space_cleaner_game.resources;

public class Settings_game {

    //физические параметры
    public static final float STEP_TIME = 1f / 60;
    public static final int VELOCITY_ITERATIONS = 6;
    public static final int POSITION_ITERATIONS = 6;
    public static final float SCALE = 0.05f;
    //НАСТРОЙКИ ЭКРАНА
    public static final int SCR_WIDTH = 720;
    public static final int SCR_HEIGHT = 1280;
    //настройки корабля
    public static final int SHIP_HEIGHT = 150;
    public static final int SHIP_WIDTH = 150;
    public static final int SHIP_FORCE_RATIO = 10;
    //настройки мусора
    public static final int TRASH_VELOCITY = 30;
    public static final float  STARTING_TRASH_APPEARANCE_COOL_DOWN = 2000f;
    public static final int TRASH_WIDTH = 140;
    public static final int TRASH_HEIGHT = 100;
    //настройки пули
    public static final int BULLET_VELOCITY = 200;
    public static final int SHOOTING_COOL_DOWN = 1000;
    public static final int BULLET_WIDTH = 15;
    public static final int BULLET_HEIGHT = 45;
    // коллизия
    public static final short TRASH_BIT = 1;
    public static final short SHIP_BIT = 2;
    public static final short BULLET_BIT = 4;

}
