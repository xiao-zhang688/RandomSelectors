package com.example.selectors;
import android.os.Handler;
import android.os.Message;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.net.URL;

public class HttpHelper {

    public static final int WHAT_LOGIN_SUCCESS = 0;
    public static final int WHAT_LOGIN_ERROR = 1;
    public static final int WHAT_REGISTER_SUCCESS = 2;
    public static final int WHAT_REGISTER_ERROR = 3;

    private final Handler mHandler;

    public HttpHelper(Handler handler) {
        this.mHandler = handler;
    }

    // 登录
    public void login(String username, String password) {
        new Thread(() -> {
            try {
                URL url = new URL("https://www.wanandroid.com/user/login");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setDoOutput(true);
                conn.setDoInput(true);

                String data = "username=" + URLEncoder.encode(username, "UTF-8")
                        + "&password=" + URLEncoder.encode(password, "UTF-8");

                OutputStream os = conn.getOutputStream();
                os.write(data.getBytes());
                os.flush();
                os.close();

                int code = conn.getResponseCode();
                String result;

                if (code == 200) {
                    result = streamToString(conn.getInputStream());
                } else {
                    result = streamToString(conn.getErrorStream());
                }

                sendMsg(WHAT_LOGIN_SUCCESS, result);

            } catch (Exception e) {
                sendMsg(WHAT_LOGIN_ERROR, "请求异常：" + e.getMessage());
            }
        }).start();
    }

    // 注册
    public void register(String username, String password) {
        new Thread(() -> {
            try {
                URL url = new URL("https://www.wanandroid.com/user/register");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setDoOutput(true);
                conn.setDoInput(true);

                String data = "username=" + URLEncoder.encode(username, "UTF-8")
                        + "&password=" + URLEncoder.encode(password, "UTF-8")
                        + "&repassword=" + URLEncoder.encode(password, "UTF-8");

                OutputStream os = conn.getOutputStream();
                os.write(data.getBytes());
                os.flush();
                os.close();

                int code = conn.getResponseCode();
                String result;

                if (code == 200) {
                    result = streamToString(conn.getInputStream());
                } else {
                    result = streamToString(conn.getErrorStream());
                }

                sendMsg(WHAT_REGISTER_SUCCESS, result);

            } catch (Exception e) {
                sendMsg(WHAT_REGISTER_ERROR, "请求异常：" + e.getMessage());
            }
        }).start();
    }

    private String streamToString(InputStream is) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line);
        }
        br.close();
        return sb.toString();
    }

    private void sendMsg(int what, Object obj) {
        Message msg = Message.obtain();
        msg.what = what;
        msg.obj = obj;
        mHandler.sendMessage(msg);
    }
}