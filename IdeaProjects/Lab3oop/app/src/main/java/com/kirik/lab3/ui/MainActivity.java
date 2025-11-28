package com.kirik.lab3.ui;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.gridlayout.widget.GridLayout;

import com.kirik.lab3.R;
import com.kirik.lab3.databinding.ActivityMainBinding;
import com.kirik.lab3.game.BattleshipGame;
import com.kirik.lab3.game.CellState;
import com.kirik.lab3.game.ShotResult;
import com.kirik.lab3.i18n.LanguageManager;
import com.kirik.lab3.logging.GameLogger;

import java.util.Locale;
import java.util.logging.Logger;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private BattleshipGame game;
    private AppCompatButton[][] playerButtons;
    private AppCompatButton[][] computerButtons;

    private final Logger logger = GameLogger.getLogger(MainActivity.class);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        game = new BattleshipGame();
        setupLanguageSpinner();
        setupBoards();
        setupListeners();
        refreshBoards();
        binding.statusText.setText(getString(R.string.status_player_turn));
    }

    private void setupLanguageSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.language_names,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.languageSpinner.setAdapter(adapter);

        String currentTag = LanguageManager.getCurrentLanguageTag(this);
        String[] languageValues = getResources().getStringArray(R.array.language_values);
        int selection = 0;
        for (int i = 0; i < languageValues.length; i++) {
            if (languageValues[i].equalsIgnoreCase(currentTag)) {
                selection = i;
                break;
            }
        }
        binding.languageSpinner.setSelection(selection, false);

        binding.languageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            boolean firstSelection = true;

            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (firstSelection) {
                    firstSelection = false;
                    return;
                }
                String languageTag = languageValues[position];
                LanguageManager.changeLanguage(MainActivity.this, languageTag);
                recreate();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No-op
            }
        });
    }

    private void setupBoards() {
        int size = BattleshipGame.BOARD_SIZE;
        playerButtons = new AppCompatButton[size][size];
        computerButtons = new AppCompatButton[size][size];

        binding.playerGrid.setRowCount(size);
        binding.playerGrid.setColumnCount(size);
        binding.computerGrid.setRowCount(size);
        binding.computerGrid.setColumnCount(size);

        createButtons(binding.playerGrid, playerButtons, false);
        createButtons(binding.computerGrid, computerButtons, true);
    }

    private void createButtons(GridLayout gridLayout, AppCompatButton[][] storage, boolean clickable) {
        gridLayout.removeAllViews();
        int size = BattleshipGame.BOARD_SIZE;
        int cellHeight = getResources().getDimensionPixelSize(R.dimen.cell_size);
        int cellMargin = getResources().getDimensionPixelOffset(R.dimen.cell_margin);
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                AppCompatButton button = new AppCompatButton(this);
                GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                        GridLayout.spec(row, 1f),
                        GridLayout.spec(column, 1f)
                );
                params.width = 0;
                params.height = cellHeight;
                params.setMargins(cellMargin, cellMargin, cellMargin, cellMargin);
                button.setLayoutParams(params);
                button.setMinHeight(0);
                button.setMinimumHeight(0);
                button.setAllCaps(false);
                button.setTag(row + "," + column);
                button.setBackgroundResource(R.drawable.cell_default);
                button.setText("");
                button.setTextSize(18f);
                button.setEnabled(clickable);
                if (clickable) {
                    button.setOnClickListener(v -> handleComputerCellClick(button));
                } else {
                    button.setClickable(false);
                }
                storage[row][column] = button;
                gridLayout.addView(button);
            }
        }
    }

    private void setupListeners() {
        binding.resetButton.setOnClickListener(v -> {
            game.resetGame();
            refreshBoards();
            binding.statusText.setText(getString(R.string.status_player_turn));
            logger.info("Player requested a new game.");
        });
    }

    private void handleComputerCellClick(AppCompatButton button) {
        if (game.isGameOver()) {
            return;
        }
        int[] coordinates = parseTag(button);
        ShotResult playerShot = game.playerShoot(coordinates[0], coordinates[1]);
        logger.info(String.format(
                Locale.US,
                "Player tapped %d,%d resulting in %s",
                coordinates[0],
                coordinates[1],
                playerShot.getType()
        ));
        updateStatusForPlayerShot(playerShot);
        refreshBoards();

        if (game.isPlayerWinner()) {
            binding.statusText.setText(getString(R.string.status_player_win));
            setComputerGridEnabled(false);
            return;
        }

        if (playerShot.isDuplicate()) {
            return;
        }

        ShotResult computerShot = game.computerShoot();
        refreshBoards();
        updateStatusForComputerShot(computerShot);

        if (game.isComputerWinner()) {
            binding.statusText.setText(getString(R.string.status_computer_win));
            setComputerGridEnabled(false);
        }
    }

    private void updateStatusForPlayerShot(ShotResult result) {
        if (result.isDuplicate()) {
            binding.statusText.setText(getString(R.string.status_cell_used));
            return;
        }
        if (result.isHit()) {
            binding.statusText.setText(getString(
                    R.string.status_player_hit,
                    result.getRow() + 1,
                    result.getColumn() + 1
            ));
        } else if (result.isMiss()) {
            binding.statusText.setText(getString(
                    R.string.status_player_miss,
                    result.getRow() + 1,
                    result.getColumn() + 1
            ));
        }
    }

    private void updateStatusForComputerShot(ShotResult result) {
        if (result.isDuplicate()) {
            return;
        }
        if (result.isHit()) {
            binding.statusText.setText(getString(
                    R.string.status_computer_hit,
                    result.getRow() + 1,
                    result.getColumn() + 1
            ));
        } else if (result.isMiss()) {
            binding.statusText.setText(getString(
                    R.string.status_computer_miss,
                    result.getRow() + 1,
                    result.getColumn() + 1
            ));
        }
    }

    private void refreshBoards() {
        for (int row = 0; row < BattleshipGame.BOARD_SIZE; row++) {
            for (int column = 0; column < BattleshipGame.BOARD_SIZE; column++) {
                updateButtonAppearance(playerButtons[row][column], game.getPlayerCell(row, column), true);
                updateButtonAppearance(computerButtons[row][column], game.getComputerCell(row, column), false);
            }
        }
        setComputerGridEnabled(!game.isGameOver());
    }

    private void updateButtonAppearance(AppCompatButton button, CellState state, boolean showShips) {
        switch (state) {
            case HIT:
                button.setText(getString(R.string.cell_hit));
                button.setBackgroundResource(R.drawable.cell_hit);
                break;
            case MISS:
                button.setText(getString(R.string.cell_miss));
                button.setBackgroundResource(R.drawable.cell_miss);
                break;
            case SHIP:
                if (showShips) {
                    button.setText(getString(R.string.cell_ship));
                    button.setBackgroundResource(R.drawable.cell_ship);
                } else {
                    button.setText("");
                    button.setBackgroundResource(R.drawable.cell_default);
                }
                break;
            default:
                button.setText("");
                button.setBackgroundResource(R.drawable.cell_default);
                break;
        }
    }

    private void setComputerGridEnabled(boolean enabled) {
        for (int row = 0; row < BattleshipGame.BOARD_SIZE; row++) {
            for (int column = 0; column < BattleshipGame.BOARD_SIZE; column++) {
                computerButtons[row][column].setEnabled(enabled);
            }
        }
    }

    private int[] parseTag(AppCompatButton button) {
        String[] parts = String.valueOf(button.getTag()).split(",");
        int row = Integer.parseInt(parts[0]);
        int column = Integer.parseInt(parts[1]);
        return new int[]{row, column};
    }
}

