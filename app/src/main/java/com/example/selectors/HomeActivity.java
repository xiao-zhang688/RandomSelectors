package com.example.selectors;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    private CardView cardFood;
    private CardView cardClothes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        initView();
        initEvent();
    }

    private void initView() {
        cardFood = findViewById(R.id.card_food);
        cardClothes = findViewById(R.id.card_clothes);
    }

    private void initEvent() {
        // 跳食物
        cardFood.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, FoodActivity.class);
            intent.putExtra("username", getIntent().getStringExtra("username"));
            startActivity(intent);
        });

        // 跳衣服
        cardClothes.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ClothesActivity.class);
            startActivity(intent);
        });
    }

    public static void startActivity(Context context, String username, String password) {
        Intent intent = new Intent(context, HomeActivity.class);
        intent.putExtra("username", username);
        intent.putExtra("密码", password);
        context.startActivity(intent);
    }
}