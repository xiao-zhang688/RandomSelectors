package com.example.selectors;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class MainActivity extends AppCompatActivity {

    private EditText et_main_username;
    private EditText et_main_password;
    private Button btn_main_login;
    private Button btn_register;

    private static final int REGISTER_SUCCESS = 100;
    private static final int REGISTER_FAILED = 101;
    private static final int LOGIN_SUCCESS = 200;
    private static final int LOGIN_FAILED = 201;
    private static final int NETWORK_ERROR = 300;

    private Handler mHandler = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case REGISTER_SUCCESS:
                    showMyToast("注册成功！请登录");
                    break;
                case REGISTER_FAILED:
                    // 这里不再乱提示“账号已存在”
                    showMyToast("注册失败，请重试");
                    break;
                case LOGIN_SUCCESS:
                    showMyToast("登录成功");
                    String username = et_main_username.getText().toString().trim();
                    Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                    intent.putExtra("username", username);
                    startActivity(intent);
                    finish();
                    break;
                case LOGIN_FAILED:
                    showMyToast("账号或密码错误，请重新输入");
                    break;
                case NETWORK_ERROR:
                    showMyToast("网络异常");
                    break;
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et_main_username = findViewById(R.id.et_main_username);
        et_main_password = findViewById(R.id.et_main_password);
        btn_main_login = findViewById(R.id.btn_main_login);
        btn_register = findViewById(R.id.btn_main_register);

        // 注册
        btn_register.setOnClickListener(v -> {
            String username = et_main_username.getText().toString().trim();
            String password = et_main_password.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                showMyToast("账号或密码不能为空");
                return;
            }
            if (username.length() < 3) {
                showMyToast("用户名长度不能小于3位");
                return;
            }
            if (password.length() < 6) {
                showMyToast("密码长度不能小于6位");
                return;
            }

            new Thread(() -> {
                try {
                    URL url = new URL("https://www.wanandroid.com/user/register");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("POST");
                    conn.setDoOutput(true);

                    String params = "username=" + URLEncoder.encode(username, "UTF-8")
                            + "&password=" + URLEncoder.encode(password, "UTF-8")
                            + "&repassword=" + URLEncoder.encode(password, "UTF-8");

                    conn.getOutputStream().write(params.getBytes());
                    int code = conn.getResponseCode();

                    if (code == 200) {
                        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        String line;
                        while ((line = br.readLine()) != null) sb.append(line);
                        br.close();
                        String result = sb.toString();

                        if (result.contains("\"errorCode\":0")) {
                            mHandler.sendEmptyMessage(REGISTER_SUCCESS);
                        } else {
                            mHandler.sendEmptyMessage(REGISTER_FAILED);
                        }
                    } else {
                        mHandler.sendEmptyMessage(REGISTER_FAILED);
                    }
                    conn.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                    mHandler.sendEmptyMessage(NETWORK_ERROR);
                }
            }).start();
        });

        // 登录
        btn_main_login.setOnClickListener(v -> {
            String username = et_main_username.getText().toString().trim();
            String password = et_main_password.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                showMyToast("账号或密码不能为空");
                return;
            }
            if (username.length() < 3) {
                showMyToast("用户名长度不能小于3位");
                return;
            }
            if (password.length() < 6) {
                showMyToast("密码长度不能小于6位");
                return;
            }

            new Thread(() -> {
                try {
                    URL url = new URL("https://www.wanandroid.com/user/login");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("POST");
                    conn.setDoOutput(true);

                    String params = "username=" + URLEncoder.encode(username, "UTF-8")
                            + "&password=" + URLEncoder.encode(password, "UTF-8");

                    conn.getOutputStream().write(params.getBytes());
                    int code = conn.getResponseCode();

                    if (code == 200) {
                        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        String line;
                        while ((line = br.readLine()) != null) sb.append(line);
                        br.close();
                        String result = sb.toString();

                        if (result.contains("\"errorCode\":0")) {
                            mHandler.sendEmptyMessage(LOGIN_SUCCESS);
                        } else {
                            mHandler.sendEmptyMessage(LOGIN_FAILED);
                        }
                    } else {
                        mHandler.sendEmptyMessage(LOGIN_FAILED);
                    }
                    conn.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                    mHandler.sendEmptyMessage(NETWORK_ERROR);
                }
            }).start();
        });
    }

    // 自定义无图标 Toast
    private void showMyToast(String text) {
        Toast toast = new Toast(this);
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setPadding(30, 16, 30, 16);
        tv.setBackgroundColor(0xFF444444);
        tv.setTextColor(0xFFFFFFFF);
        tv.setTextSize(14);
        toast.setView(tv);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.show();
    }
}