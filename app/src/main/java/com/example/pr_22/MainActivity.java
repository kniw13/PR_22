package com.example.pr_22;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private GridView mGrid;
    private GridAdapter mAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 1. Инициализируем GridView
        mGrid = findViewById(R.id.field);
        mGrid.setNumColumns(6);
        mGrid.setEnabled(true);

        // 2. Создаём адаптер
        mAdapter = new GridAdapter(this, 6, 6);
        mGrid.setAdapter(mAdapter);

        // 3. Устанавливаем слушатель нажатий ПОСЛЕ того, как всё готово
        mGrid.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) {
                mAdapter.checkOpenCells();
                mAdapter.openCell(position);

                if (mAdapter.checkGameOver()) {
                    Toast.makeText(MainActivity.this, "Игра закончена", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Настройка отступов для EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}