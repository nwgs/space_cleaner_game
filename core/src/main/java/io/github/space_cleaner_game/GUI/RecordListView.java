package io.github.space_cleaner_game.GUI;

import com.badlogic.gdx.graphics.g2d.BitmapFont;

import java.util.List;

import io.github.space_cleaner_game.resources.Settings_game;

public class RecordListView extends TextView {
    public RecordListView(BitmapFont font, float y) {
        super(font, 0, y, "");
    }

    public void setRecords(List<Integer> records) {
        StringBuilder rows = new StringBuilder();
        for (int i = 0; i < Math.min(records.size(), 5); i++) {
            if (i > 0) rows.append('\n');
            rows.append(i + 1).append(". - ").append(records.get(i));
        }
        setText(rows.toString());
        x = (Settings_game.SCR_WIDTH - width) / 2;
    }
}
