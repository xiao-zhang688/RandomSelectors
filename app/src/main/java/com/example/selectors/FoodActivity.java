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

public class FoodActivity extends AppCompatActivity {

    // 声明控件变量
    private EditText foodInput;
    private Button addButton;
    private Button randomButton;
    private TextView foodListDisplay;
    private TextView resultDisplay;

    // 存储食物列表
    private ArrayList<String> foodList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food);

        // 初始化食物列表
        foodList = new ArrayList<>();

        // 找到控件
        foodInput = findViewById(R.id.foodInput);
        addButton = findViewById(R.id.addButton);
        randomButton = findViewById(R.id.randomButton);
        foodListDisplay = findViewById(R.id.foodListDisplay);
        resultDisplay = findViewById(R.id.resultDisplay);

        // 设置添加按钮点击事件
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addFood();
            }
        });

        // 设置随机选择按钮点击事件
        randomButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectRandomFood();
            }
        });
    }

    // 添加食物方法
    private void addFood() {
        String food = foodInput.getText().toString().trim();

        // 检查输入是否为空
        if (food.isEmpty()) {
            Toast.makeText(this, "请输入食物名称！", Toast.LENGTH_SHORT).show();
            return;
        }

        // 添加到列表
        foodList.add(food);

        // 清空输入框
        foodInput.setText("");

        // 更新显示
        updateFoodListDisplay();

        // 提示成功
        Toast.makeText(this, "已添加: " + food, Toast.LENGTH_SHORT).show();
    }

    // 随机选择食物方法
    private void selectRandomFood() {
        // 检查列表是否为空
        if (foodList.isEmpty()) {
            Toast.makeText(this, "请先添加食物！", Toast.LENGTH_SHORT).show();
            return;
        }

        // 创建随机数生成器
        Random random = new Random();

        // 生成随机索引 (0 到 列表大小-1)
        int randomIndex = random.nextInt(foodList.size());

        // 获取随机食物
        String selectedFood = foodList.get(randomIndex);

        // 显示结果
        resultDisplay.setText("今天吃: " + selectedFood);
    }

    // 更新食物列表显示
    private void updateFoodListDisplay() {
        if (foodList.isEmpty()) {
            foodListDisplay.setText("还没有添加食物");
            return;
        }

        // 将列表转换为字符串显示
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < foodList.size(); i++) {
            sb.append((i + 1) + ". " + foodList.get(i) + "\n");
        }

        foodListDisplay.setText(sb.toString());
    }
}
