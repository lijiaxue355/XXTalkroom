package com.example.talkroom;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    EditText et;
    EditText dk;
    EditText ip;
    Boolean booleans = false;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button connect = (Button) findViewById(R.id.bt_connect);
        Button back = (Button) findViewById(R.id.bt_back);
        et = (EditText)findViewById(R.id.et_name);
        ip = (EditText)findViewById(R.id.et_ip);
        dk = (EditText)findViewById(R.id.et_dk);
        connect.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view.getId()==R.id.bt_connect){
            String ips = ip.getText().toString();
            String dks = dk.getText().toString();
            if(ips.equals("")){
                Toast.makeText(MainActivity.this,"IP地址不能为空！",Toast.LENGTH_SHORT).show();
                booleans = true;
            }
            else if(!ips.matches("[0-9.]+")){
                Toast.makeText(MainActivity.this,"不能输入非法字符",Toast.LENGTH_SHORT).show();
                booleans = true;
            }
            if(dks.equals("")){
                Toast.makeText(MainActivity.this,"端口号不能为空！",Toast.LENGTH_SHORT).show();
                booleans = true;
            }
            else if(!dks.matches("[0-9]+")){
                Toast.makeText(MainActivity.this,"不能输入非法字符",Toast.LENGTH_SHORT).show();
                booleans = true;
            }
            if(ips.equals("172.20.10.3") && dks.equals("6666")){
                 Toast.makeText(MainActivity.this,"登录成功",Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this,chatroom.class);
                intent.putExtra("namesss", et.getText().toString());
                intent.putExtra("ip", ips);
                intent.putExtra("dk", dks);
                startActivity(intent);
            }
            else if(!booleans){
                Toast.makeText(MainActivity.this,"登录失败,请修改您的信息",Toast.LENGTH_SHORT).show();
            }
        }else if(view.getId()==R.id.bt_back){
            finish();
        }
    }
}