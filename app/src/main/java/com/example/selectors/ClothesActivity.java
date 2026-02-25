
package com.example.selectors;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Random;

public class ClothesActivity extends AppCompatActivity {

    // 声明控件变量
    private EditText clothesInput;
    private Button addButton;
    private Button randomButton;
    private TextView clothesListDisplay;
    private TextView resultDisplay;

    // 存储衣服列表
    private ArrayList<String> clothesList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clothes);

        // 初始化衣服列表
        clothesList = new ArrayList<>();

        // 找到控件
        clothesInput = findViewById(R.id.clothesInput);
        addButton = findViewById(R.id.addButton);
        randomButton = findViewById(R.id.randomButton);
        clothesListDisplay = findViewById(R.id.clothesListDisplay);
        resultDisplay = findViewById(R.id.resultDisplay);

        // 设置添加按钮点击事件
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addClothes();
            }
        });

        // 设置随机选择按钮点击事件
        randomButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectRandomClothes();
            }
        });
    }

    // 添加衣服方法
    private void addClothes() {
        String clothes = clothesInput.getText().toString().trim();

        // 添加到列表
        clothesList.add(clothes);

        // 清空输入框
        clothesInput.setText("");

        // 更新显示
        updateClothesListDisplay();


    }

    // 随机选择衣服方法
    private void selectRandomClothes() {


        // 创建随机数生成器
        Random random = new Random();

        // 生成随机索引
        int randomIndex = random.nextInt(clothesList.size());

        // 获取随机衣服
        String selectedClothes = clothesList.get(randomIndex);

        // 显示结果
        resultDisplay.setText("今天穿: " + selectedClothes);
    }

    // 更新衣服列表显示
    private void updateClothesListDisplay() {
        if (clothesList.isEmpty()) {
            clothesListDisplay.setText("还没有添加衣服");
            return;
        }

        // 将列表转换为字符串显示
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < clothesList.size(); i++) {
            sb.append((i + 1) + ". " + clothesList.get(i) + "\n");
        }

        clothesListDisplay.setText(sb.toString());
    }
}