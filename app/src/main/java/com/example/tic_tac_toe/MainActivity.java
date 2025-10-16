package com.example.tic_tac_toe;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private SharedPreferences settings;
    private SharedPreferences.Editor editor;
    private ImageButton switchButton;
    private TextView switchRobo;
    private TextView header;
    private String currentPlayer = "X";
    private String[][] board = new String[3][3];
    private boolean isGameFinished = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupButtons();
        setupThemeSwitch();

        settings = getSharedPreferences("SETTINGS", MODE_PRIVATE);
        getCurrentTheme();
    }

    private void setupButtons() {
        Button[][] buttons = new Button[3][3];

        buttons[0][0] = findViewById(R.id.A1);
        buttons[0][1] = findViewById(R.id.B1);
        buttons[0][2] = findViewById(R.id.C1);
        buttons[1][0] = findViewById(R.id.A2);
        buttons[1][1] = findViewById(R.id.B2);
        buttons[1][2] = findViewById(R.id.C2);
        buttons[2][0] = findViewById(R.id.A3);
        buttons[2][1] = findViewById(R.id.B3);
        buttons[2][2] = findViewById(R.id.C3);

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setOnClickListener(this);
                buttons[row][col].setTag(row + "," + col);
            }
        }
    }

    private void setupThemeSwitch() {
        switchButton = findViewById(R.id.switch_btn);
        switchRobo = findViewById(R.id.robot);
        header = findViewById(R.id.header);

        if (settings.getBoolean("MODE_NIGHT_ON", false)) {
            setDarkTheme();
        } else {
            setLightTheme();
        }

        switchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                toggleTheme();
            }
        });
    }

    private void getCurrentTheme() {
        if (settings.getBoolean("MODE_NIGHT_ON", false)) {
            setDarkTheme();
        } else {
            setLightTheme();
        }
    }

    private void setLightTheme() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        switchRobo.setTextColor(Color.DKGRAY);
        header.setTextColor(Color.DKGRAY);
        switchButton.setImageResource(R.drawable.n_icon);
    }

    private void setDarkTheme() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        switchRobo.setTextColor(Color.WHITE);
        header.setTextColor(Color.WHITE);
        switchButton.setImageResource(R.drawable.d_icon);
    }

    private void toggleTheme() {
        editor = settings.edit();
        boolean isNightModeOn = settings.getBoolean("MODE_NIGHT_ON", false);
        editor.putBoolean("MODE_NIGHT_ON", !isNightModeOn);
        editor.apply();

        Intent intent = getIntent();
        finish();
        startActivity(intent);
    }

    public void onClick(View v) {
        if (!isGameFinished) {
            Button button = (Button) v;
            if (button.getText().toString().isEmpty()) {
                String tag = button.getTag().toString();
                int row = Integer.parseInt(tag.split(",")[0]);
                int col = Integer.parseInt(tag.split(",")[1]);
                button.setText(currentPlayer);
                board[row][col] = currentPlayer;
                checkForWinner(row, col);
                currentPlayer = (currentPlayer.equals("X")) ? "O" : "X";
            }
        }
    }

    private void checkForWinner(int row, int col) {
        boolean isDraw = true;
        for (String[] rowArr : board) {
            for (String cell : rowArr) {
                if (cell.isEmpty()) {
                    isDraw = false;
                    break;
                }
            }
        }

        if (isDraw) {
            announceDraw();
        }
    }

    private void announceWinner(String winner) {
        isGameFinished = true;
        Toast.makeText(this, "Игрок " + winner + " выиграл!", Toast.LENGTH_SHORT).show();
    }

    private void announceDraw() {
        isGameFinished = true;
        Toast.makeText(this, "Ничья!", Toast.LENGTH_SHORT).show();
    }
}