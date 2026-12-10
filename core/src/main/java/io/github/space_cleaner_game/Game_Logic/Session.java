package io.github.space_cleaner_game.Game_Logic;

import com.badlogic.gdx.utils.TimeUtils;

import java.util.ArrayList;

import io.github.space_cleaner_game.managers.MemoryManager;
import io.github.space_cleaner_game.resources.Settings_game;

public class Session {

   public GameState state;
    long nextTrashSpawnTime;
    long sessionStartTime;
    long pauseStartTime;
    private int score;
    int desNum;

    public void startGame(){
        state = GameState.PLAYING;
        score = 0;
        desNum = 0;
        sessionStartTime = TimeUtils.millis();
        nextTrashSpawnTime = sessionStartTime + (long) (Settings_game.STARTING_TRASH_APPEARANCE_COOL_DOWN * getTrashPeriodCoolDown());
    }

    public void pauseGame(){
        state = GameState.PAUSED;
        pauseStartTime = TimeUtils.millis();
    }

    public void resumeGame(){
        state = GameState.PLAYING;
        long pauseDuration = TimeUtils.millis() - pauseStartTime;
        sessionStartTime += pauseDuration;
        nextTrashSpawnTime += pauseDuration;
    }

    public void endGame() {
        updateScore();
        state = GameState.ENDED;
        ArrayList<Integer> recordsTable = MemoryManager.loadRecordsTable();
        int foundIdx = 0;
        for (; foundIdx < recordsTable.size(); foundIdx++) {
            if (recordsTable.get(foundIdx) < getScore()) break;
        }
        recordsTable.add(foundIdx, getScore());
        MemoryManager.saveTableOfRecords(recordsTable);
    }

    public boolean shouldSpawnTrash(){
        long now = TimeUtils.millis();
        if (nextTrashSpawnTime <= now){
            nextTrashSpawnTime = now + (long) (Settings_game.STARTING_TRASH_APPEARANCE_COOL_DOWN * getTrashPeriodCoolDown());
            return true;
        }
        return false;
    }

    private float getTrashPeriodCoolDown(){
        return (float) Math.exp(-0.001 * (TimeUtils.millis() - sessionStartTime) / 1000);
    }

    public void destructionRegistration(){
        desNum += 1;
    }

    public void updateScore(){
        score = (int) (TimeUtils.millis() - sessionStartTime) / 400  + desNum;
    }

    public int getScore(){
        return score;
    }



}
